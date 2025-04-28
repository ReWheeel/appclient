package org.app.rewheel.usescase

import org.app.rewheel.models.auth.LoginJWT
import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.models.auth.RegisterUser
import org.app.rewheel.service.AuthService

class AuthUseCase(
    private val authService: AuthService
) {
    suspend fun execute(email: String, password: String): Boolean {
        val request = LoginUser(email, password)
        return authService.login(request)
    }
    suspend fun register(email: String, password: String): Boolean {
        val request = RegisterUser(email, password)
        return authService.register(request)
    }
}