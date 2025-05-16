package org.app.rewheel.serviceI

import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.GlobalException
import org.app.rewheel.errors.NetworkException
import org.app.rewheel.errors.UnauthorizedException
import org.app.rewheel.models.EventWithUsers
import org.app.rewheel.models.UserEvent
import org.app.rewheel.service.UserEventService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.handleResponseUtil

class UserEventServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
) : UserEventService {
    override suspend fun joinEvent(eventUser: UserEvent): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            print("Esto es lo que envia el cliente: $eventUser")
            val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/user-events") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(eventUser)
            }
            handleResponseUtil(response)
            return true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
    override suspend fun leaveEvent(eventUser: UserEvent): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.delete("${ApiConfig.BASE_URL}/user-events") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(eventUser)
            }
            handleResponseUtil(response)
            return true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
}