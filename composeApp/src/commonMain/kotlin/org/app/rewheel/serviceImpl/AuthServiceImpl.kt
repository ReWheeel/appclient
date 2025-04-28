package org.app.rewheel.serviceImpl

import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.service.AuthService
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.app.rewheel.config.ApiConfig
import org.app.rewheel.models.auth.RegisterUser

class AuthServiceImpl(
    private val client: HttpClient
) : AuthService {

    override suspend fun login(user: LoginUser): Boolean {
        val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/auth/login") {
            setBody(user)
        }
        return response.status.value == 200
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
}