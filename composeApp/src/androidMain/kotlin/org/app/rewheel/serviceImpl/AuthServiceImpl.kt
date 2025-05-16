package org.app.rewheel.serviceImpl

import android.content.Context
import android.content.Intent
import android.net.Uri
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
import org.app.rewheel.errors.*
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

            when (response.status) {
                HttpStatusCode.OK -> {
                    val token = response.body<LoginJWT>().token
                    if (!token.isNullOrEmpty()) {
                        tokenStorage.saveToken(token)
                        tokenStorage.saveUser(user.email)

                        println("token: ${token}")

                        return true
                    } else {
                        throw UnauthorizedException("Token is empty")
                    }
                }
                HttpStatusCode.BadRequest -> throw BadRequestException("Invalid login data")
                HttpStatusCode.Unauthorized -> throw UnauthorizedException("Invalid credentials")
                HttpStatusCode.NotFound -> throw ResourceNotFoundException("Login endpoint not found")
                HttpStatusCode.InternalServerError -> throw ServerErrorException("Server error during login")
                else -> throw UnknownApiException("Unexpected status: ${response.status}")
            }

        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun register(user: RegisterUser): Boolean {
        try {
            val response: HttpResponse = client.post("${ApiConfig.BASE_URL}/auth/signup") {
                contentType(ContentType.Application.Json)
                setBody(user)
            }

            when (response.status) {
                HttpStatusCode.OK, HttpStatusCode.Created -> {
                    println("User registered successfully")
                    return true
                }
                HttpStatusCode.BadRequest -> throw BadRequestException("Invalid registration data")
                HttpStatusCode.Conflict -> throw BadRequestException("User already exists")
                HttpStatusCode.InternalServerError -> throw ServerErrorException("Server error during registration")
                else -> throw UnknownApiException("Unexpected status: ${response.status}")
            }
        } catch (e: GlobalException) {
            throw e
        } catch (e: Exception) {
            throw NetworkException("Network error: ${e.message}")
        }
    }

    override suspend fun me(): User {
        val token = tokenStorage.getToken()
        if (token == null) {
            throw UnauthorizedException("Token not found. User is not logged in.")
        }

        val response: HttpResponse = client.get("${ApiConfig.BASE_URL}/auth/me") {
            contentType(ContentType.Application.Json)
            header("Authorization", "Bearer $token")
        }
        return when (response.status) {
            HttpStatusCode.OK -> response.body()
            HttpStatusCode.NotFound -> throw ResourceNotFoundException("User not found")
            HttpStatusCode.Unauthorized -> {
                tokenStorage.clearToken()
                throw UnauthorizedException("Invalid or expired token")
            }
            else -> throw GlobalException(response.status.value, "Unexpected error: ${response.status.description}")
        }
    }

    override suspend fun logout(): Boolean {
        try {
            val token = tokenStorage.getToken()
            if (token == null) {
                throw UnauthorizedException("No token found. User may not be logged in.")
            }
            tokenStorage.clearToken()
            return true
        } catch (e: UnauthorizedException) {
            throw e
        } catch (e: NetworkException) {
            throw e
        } catch (e: Exception) {
            throw InternalServerException("Unexpected error during logout: ${e.message}")
        }
    }


    //* In this case, we are using Google OAuth for authentication.
    //* The initiateGoogleOAuth function constructs the URL for Google OAuth authentication.
    override suspend fun initiateGoogleOAuth(): String {
        return "${ApiConfig.BASE_URL}/oauth2/authorization/google"
    }

    override suspend fun handleOAuthCallback(url: String): Boolean {
        try {
            val response = client.get(url)
            when (response.status) {
                HttpStatusCode.OK -> {
                    val loginJwt = response.body<LoginJWT>()
                    tokenStorage.saveToken(loginJwt.token)
                    return true
                }
                else -> throw UnauthorizedException("OAuth authentication failed")
            }
        } catch (e: Exception) {
            throw NetworkException("OAuth error: ${e.message}")
        }
    }

    override suspend fun googleOauth(): Boolean {
        try {
            val authUrl = initiateGoogleOAuth()
            openBrowser(authUrl)
            return true
        } catch (e: Exception) {
            throw NetworkException("Google OAuth failed: ${e.message}")
        }
    }

    private fun openBrowser(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        AndroidContext.applicationContext.startActivity(intent)
    }
}

object AndroidContext {
    lateinit var applicationContext: Context
}