package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.GlobalException
import org.app.rewheel.errors.NetworkException
import org.app.rewheel.models.Reward
import org.app.rewheel.service.RewardService
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.errors.*
import org.app.rewheel.models.Event
import org.app.rewheel.models.PageResponse
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

class RewardServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
): RewardService {

    override suspend fun getAllRewards(): List<Reward> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/all") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            val pageResponse = response.body<PageResponse<Reward>>()
            val content = pageResponse.content

            handleResponseUtil(response)
            return content
//            parseListResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun filterTransactionsByUser(uuid: String): List<Reward> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/user/${uuid}") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllRewardsByStatus(status: Boolean): List<Reward> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/status") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllRewardsByPoints(points: BigInteger): List<Reward> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/points?points=$points") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getRewardByUUID(uuid: String): Reward {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllMyRewards(uuid: String): Reward {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/rewards/user/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Reward.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
    override suspend fun createReward(reward: Reward): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/rewards") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(reward)
            }
            handleResponseUtil(response)
//            parseObjectResponseUtil(response, Reward.serializer())
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateReward(uuid: String, reward: Reward): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.put("${ApiConfig.BASE_URL}/rewards/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization" ,"Bearer $token")
                setBody(reward)
            }
            handleResponseUtil(response)
//            parseObjectResponseUtil(response, Reward.serializer())
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun deleteReward(uuid: String): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.delete("${ApiConfig.BASE_URL}/rewards/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
//            parseObjectResponseUtil(response, Reward.serializer())
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
}