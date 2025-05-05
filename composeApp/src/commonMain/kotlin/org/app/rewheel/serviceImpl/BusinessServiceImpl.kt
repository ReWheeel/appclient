package org.app.rewheel.serviceImpl

import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.errors.NetworkException
import org.app.rewheel.models.Business
import org.app.rewheel.service.BusinessService
import org.app.rewheel.storage.TokenStorage
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.put
import org.app.rewheel.utils.*

class BusinessServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
) : BusinessService {

    override suspend fun allBusinesses(): List<Business> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/business/all") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Business.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun createBusiness(business: Business): Business {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.post("${ApiConfig.BASE_URL}/business/create") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(business)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Business.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }


    override suspend fun getBusinessByUUID(uuid: String): Business {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.get("${ApiConfig.BASE_URL}/business/$uuid") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Business.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }


    override suspend fun updateBusiness(business: Business): Business {
        return  try{
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val  response = client.put("${ApiConfig.BASE_URL}/business/${business.uuid}") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")
                setBody(business)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Business.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun updateBusinessStatus(
        business: Business,
        status: Boolean
    ): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.put("${ApiConfig.BASE_URL}/business/${business.uuid}/status?status=$status") {
                contentType(ContentType.Application.Json)
                header("Authorization", "Bearer $token")

                setBody(business)
            }
            handleResponseUtil(response)
            true
        }catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun deleteBusiness(business: Business): Boolean {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response = client.delete("${ApiConfig.BASE_URL}/business/${business.uuid}") {
                contentType(ContentType.Application.Json)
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