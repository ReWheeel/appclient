package org.app.rewheel.serviceImpl

import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.service.AuthService
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.models.User
import org.app.rewheel.models.auth.LoginJWT
import org.app.rewheel.models.auth.RegisterUser
import org.app.rewheel.storage.TokenStorage

class AuthServiceImpl(
    private val client: HttpClient,
    private val tokenStorage: TokenStorage
) : AuthService {

    override suspend fun login(user: LoginUser): Boolean {
        try {
            val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }
            println("El response: " + response)
            if (response.status == HttpStatusCode.OK) {
                val responseBody = response.body<LoginJWT>()
                val token = responseBody.token

                if (!token.isNullOrEmpty()) {
                    tokenStorage.saveToken(token)
                    return true
                }
            }
            return false

        } catch (e: Exception) {
            println("Error en login: ${e.message}")
            return false
        }
    }

    override suspend fun register(user: RegisterUser): Boolean {
//        val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/auth/signup") {
//            contentType(ContentType.Application.Json)
//            setBody(user)
//        }

        val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/auth/signup") {
            contentType(ContentType.Application.Json)
            setBody(user)
        }
        if (response.status.value == 200) {
            println("User registered successfully")
            return true
        }
        return false

        return response.status.value == 200
    }

    override suspend fun me(): User {
        TODO("Not yet implemented")
    }

    override suspend fun logout(): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun googleOauth(): Boolean {
        TODO("Not yet implemented")
    }
}