package org.app.rewheel.serviceImpl

import io.ktor.client.HttpClient
import io.ktor.client.request.*
import io.ktor.http.headers
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.Suscription
import org.app.rewheel.service.SuscriptionService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.utils.*

class SuscriptionServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage,
) : SuscriptionService {
    override suspend fun getAllSuscriptions(): List<Suscription> {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.get("${ApiConfig.BASE_URL}/suscriptions/all") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Suscription.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun createSuscription(suscription: Suscription): Suscription {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.post("${ApiConfig.BASE_URL}/suscriptions") {
                header("Authorization", "Bearer $token")
                setBody(suscription)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Suscription.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateSuscription(suscription: Suscription): Boolean {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.put("${ApiConfig.BASE_URL}/suscriptions/${suscription.uuid}") {
                header("Authorization", "Bearer $token")
                setBody(suscription)
            }
            handleResponseUtil(response)
            true
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun deleteSuscription(uuid: String): String {
        return try {
            val token = tokenStorage.getToken() ?: throw UnauthorizedException("Token not found. User is not logged in.")
            val response = client.delete("${ApiConfig.BASE_URL}/suscriptions/$uuid") {
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            "Suscription deleted successfully"
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
}