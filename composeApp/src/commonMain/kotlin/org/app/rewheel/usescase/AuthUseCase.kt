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
    suspend fun register(name:String, email: String, password: String): Boolean {
        val request = RegisterUser(name, email, password)
        return authService.register(request)
    }
    suspend fun me(): User {
        return authService.me()
    }
    suspend fun logout(): Boolean {
        return authService.logout()
    }
}