package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.http.headers
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.Route
import org.app.rewheel.service.RouteService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.contentType

class RouteServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
): RouteService {

    override suspend fun getAllRoutes(): List<Route> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/routes/all") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Route.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getRouteByUUID(uuid: String): Route? {
    return try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/$uuid") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
         parseObjectResponseUtil(response, Route.serializer())
    } catch (e: GlobalException) {
        throw e
    } catch (e: Exception) {
        throw NetworkException("Network error: ${e.message}")
    }
    }

    override suspend fun getRoutesByUser(uuid_user: String): List<Route> {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
        return parseListResponseUtil(response, Route.serializer())
    }

    override suspend fun getRouteByUserPoints(uuid_user: String, points: BigInteger): Route? {
        return  try {


        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user/points?points=$points") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
        parseObjectResponseUtil(response, Route.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getRouteByUserCreatedAt(uuid_user: String): Route? {
        return try{
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user/createdAt") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
        parseObjectResponseUtil(response, Route.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getRouteByUserDistance(uuid_user: String): Route? {
        return  try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user/distance") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
         parseObjectResponseUtil(response, Route.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getRouteByUserDuration(uuid_user: String): Route? {
    return try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user/duration") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
        parseObjectResponseUtil(response, Route.serializer())
    } catch (e: GlobalException) {
        throw e
    } catch (e: Exception) {
        throw NetworkException("Network error: ${e.message}")
    }
    }

    override suspend fun getRouteByUserName(uuid_user: String): Route? {
    return try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.get("${ApiConfig.BASE_URL}/routes/user/$uuid_user/name") {
            header("Authorization", "Bearer $token")
        }
        handleResponseUtil(response)
         parseObjectResponseUtil(response, Route.serializer())
    } catch (e: GlobalException) {
        throw e
    } catch (e: Exception) {
        throw NetworkException("Network error: ${e.message}")
    }
    }

    override suspend fun createRoute(uuid_user: String, route: Route): Boolean {
        return try{
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.post("${ApiConfig.BASE_URL}/routes/user/$uuid_user") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer $token")
            setBody(route)
        }
            print(response)
        handleResponseUtil(response)
         true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateRoute(uuid_user: String): Boolean {
        return try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.put("${ApiConfig.BASE_URL}/routes/user/$uuid_user") {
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

    override suspend fun deleteRoute(uuid_user: String): Boolean {
        return try {
        val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
        val response = client.delete("${ApiConfig.BASE_URL}/routes/user/$uuid_user") {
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