package org.app.rewheel.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.auth.RegisterUser
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase

class AuthViewModel : ViewModel() {
    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )

    private val authUseCase = AuthUseCase(authService = authService)

    private val _email = MutableStateFlow(TokenStorage.getEmail() ?: "")
    val email: StateFlow<String> = _email

    suspend fun login(email: String, password: String): Boolean {
        val success = authUseCase.login(email, password)
        if (success) {
            _email.value = email
            TokenStorage.saveEmail(email) 
            println("Login successful for user: ${_email.value}")
        }
        return success
    }

    suspend fun register(registerUser: RegisterUser): Boolean {
        return authUseCase.register(registerUser)
    }
}

