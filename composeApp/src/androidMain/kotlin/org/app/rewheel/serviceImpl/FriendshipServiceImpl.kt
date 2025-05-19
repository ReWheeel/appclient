package org.app.rewheel.serviceImpl

import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import kotlinx.serialization.builtins.serializer
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.Friendship
import org.app.rewheel.models.User
import org.app.rewheel.service.FriendshipService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

class FriendshipServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
): FriendshipService {
    override suspend fun getAllFriendships(): List<Friendship> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/friendships/getAllFriendships") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllMyFriendships(uuid: String): List<Friendship> {
       return try {
           val token = tokenStorage.getToken()
           if (token == null) {
               throw UnauthorizedException("Token not found. User is not logged in.")
           }
            val response = client.get("${ApiConfig.BASE_URL}/friendships/getAllMyFriendships/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getMyPendingFriendships(uuid: String): List<Friendship> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/friendships/getAllMyPendingFriendships/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun friendshipRequest(
        uuid: String,
        friendUUID: String,
        status: String
    ): Friendship {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/friendships/addFriendship/$uuid/$friendUUID?status=$status") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun sendFriendshipRequest(
        uuid: String,
        friendUUID: String
    ): Friendship {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/friendships/sendFriendshipRequest/$uuid/$friendUUID") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun acceptFriendshipRequest(
        uuid: String,
        friendUUID: String
    ): Friendship {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/friendships/acceptFriendshipRequest/$uuid/$friendUUID") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun rejectFriendshipRequest(
        uuid: String,
        friendUUID: String
    ): Boolean {
    return  try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/friendships/rejectFriendshipRequest/$uuid/$friendUUID") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
//            parseObjectResponseUtil(response, Friendship.serializer())
        return true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }


    override suspend fun deleteFriendship(
        uuid: String,
        friendUUID: String
    ): Boolean {
        return  try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.delete("${ApiConfig.BASE_URL}/friendships/deleteFriendshipRequest/$uuid/$friendUUID") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            return true
//            parseObjectResponseUtil(response, Friendship.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun leaderboardFriendship(uuid: String): List<User> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/friendships/leaderBoard/$uuid") {
                contentType(ContentType.Application.Json)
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
    override suspend fun getUnknownUsers(uuid: String): List<User> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/friendships/getAllUserUnknown/$uuid") {
                contentType(ContentType.Application.Json)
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