package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.models.Event
import org.app.rewheel.service.EventService
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.errors.*
import org.app.rewheel.models.PageResponse
import org.app.rewheel.models.User
import org.app.rewheel.utils.*

class EventServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
) : EventService {

    override suspend fun getEventByUUID(uuid: String): Event? {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/$uuid") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token") 
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun createEvent(event: Event): Event {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/events") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token") 
                setBody(event)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }
    override suspend fun updateEvent(event: Event, uuid: String): Event {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.put("${ApiConfig.BASE_URL}/events/$uuid") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
                setBody(event)
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }



    override suspend fun deleteEvent(uuid: String): String {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.delete("${ApiConfig.BASE_URL}/events/$uuid") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            response.bodyAsText()
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getEventByName(name: String): Event? {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/name/$name") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseObjectResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllEventsByLocation(location: String): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/location/$location") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllEventsByPointsReward(pointsReward: BigInteger): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/points-reward/$pointsReward") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllEventsByStartDate(startDate: String): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/start-date/$startDate") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllEventsByEndDate(endDate: String): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/end-date/$endDate") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getEventBySubscriptionUUID(uuid: String): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/subscription/$uuid") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun searchEvent(search: String): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/search?search=$search") {
                contentType(ContentType.Application.Json) 
                   header("Authorization", "Bearer $token")
            }
            handleResponseUtil(response)
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getAllEvents(page: Int): List<Event> {
        return try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/all?page=$page") {
                contentType(ContentType.Application.Json)
                   header("Authorization", "Bearer $token")
            }

//            val pageResponse = response.body<PageResponse<Event>>()
//            val content = pageResponse.content

            handleResponseUtil(response)
//            val rawResponse = response.bodyAsText()
//            println("Raw Response: $rawResponse")
            parseListResponseUtil(response, Event.serializer())
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun getUserByEvent(uuid: String): List<User> {
        return try{
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("Token not found. User is not logged in.")
            }
            val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/events/$uuid/participants") {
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