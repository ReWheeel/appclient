package org.app.rewheel.usescase

import org.app.rewheel.models.User
import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.models.auth.RegisterUser
import org.app.rewheel.service.AuthService

class AuthUseCase(
    private val authService: AuthService
) {
    suspend fun login(email: String, password: String): Boolean {
        val request = LoginUser(email, password)
        return authService.login(request)
    }
    suspend fun register(registerUser: RegisterUser): Boolean {
        return authService.register(registerUser)
    }
    suspend fun me(): User {
        return authService.me()
    }
    suspend fun logout(): Boolean {
        return authService.logout()
    }

    suspend fun googleOauth(): Boolean {
        return authService.googleOauth()
    }
    suspend fun handleOAuthCallback(url: String): Boolean {
        return authService.handleOAuthCallback(url)
    }
}