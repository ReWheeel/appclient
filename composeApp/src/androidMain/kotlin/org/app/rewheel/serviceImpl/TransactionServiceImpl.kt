package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.Transaction
import org.app.rewheel.service.TransactionService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

class TransactionServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage,
) : TransactionService {

    override suspend fun getTransactionByUUID(uuid: String): Transaction {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/transactions/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Transaction.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
    override suspend fun getTransactionByUserUUID(userUuid: String): List<Transaction> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/transactions/user/$userUuid") {
                contentType( ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
//            parseObjectResponseUtil(response, Transaction.serializer())
            parseListResponseUtil(response, Transaction.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }


    }

    override suspend fun getTransactionByRewardUUID(uuid: String): Transaction {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/reward/$uuid") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Transaction.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun allTransactions(): List<Transaction> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/transactions/all") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Transaction.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getTransactionsByPoints(points: BigInteger): List<Transaction> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/transactions/points?points=$points") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Transaction.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun createTransaction(transaction: Transaction): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.post("${ApiConfig.BASE_URL}/transactions/${transaction.user.uuid}/${transaction.reward.uuid}") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(transaction)
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateTransaction(transaction: Transaction): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.put("${ApiConfig.BASE_URL}/transactions/${transaction.uuid}") {
                header("Authorization", "Bearer $token")
                setBody(transaction)
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun deleteTransaction(uuid: String): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.delete("${ApiConfig.BASE_URL}/transactions/$uuid") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
}