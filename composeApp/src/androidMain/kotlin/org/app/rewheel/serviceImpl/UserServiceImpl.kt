package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.User
import org.app.rewheel.service.UserService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

class UserServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage,
) : UserService {

    override suspend fun getUserByUUID(uuid: String): User {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/users/$uuid") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, User.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun allUsers(): List<User> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/users/all") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, User.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateUser(user: User): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.put("${ApiConfig.BASE_URL}/users/${user.uuid}") {
                header("Authorization", "Bearer $token")
                contentType(ContentType.Application.Json)
                setBody(user)
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun deleteUser(uuid: String): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.delete("${ApiConfig.BASE_URL}/users/$uuid") {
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

    override suspend fun pointsUpdate(uuid: String, points: BigInteger): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.put("${ApiConfig.BASE_URL}/users/$uuid/points") {
                header("Authorization", "Bearer $token")
                parameter("points", points)
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getUserByEmail(email: String): User {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/users/email") {
                header("Authorization", "Bearer $token")
                parameter("email", email)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, User.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getUserForSearch(): List<User> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/users/allForSearch") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, User.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
}