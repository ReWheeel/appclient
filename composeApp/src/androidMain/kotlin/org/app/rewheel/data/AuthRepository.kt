package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import kotlinx.serialization.Serializable

@Serializable
private data class LoginRequest(val email: String, val password: String)

@Serializable
private data class RegisterRequest(val name: String, val email: String, val password: String)

@Serializable
private data class LoginResponse(val token: String)

class AuthRepository(private val client: HttpClient, private val session: SessionStorage) {

    suspend fun login(email: String, password: String) {
        val response: LoginResponse = client.post("auth/login") {
            jsonBody(LoginRequest(email.trim(), password))
        }.body()
        session.saveToken(response.token)
    }

    /** Creates the account and logs in with it. */
    suspend fun register(name: String, email: String, password: String) {
        client.post("auth/signup") {
            jsonBody(RegisterRequest(name.trim(), email.trim(), password))
        }
        login(email, password)
    }

    fun logout() = session.clear()
}
