package org.app.rewheel.storage

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import com.russhwolf.settings.Settings
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.User
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.usescase.AuthUseCase

object TokenStorage {
    private lateinit var settings: Settings

    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val authUseCase = AuthUseCase(authService = authService)

    fun init(settingsFactory: SettingsFactory) {
        settings = settingsFactory.createSettings()
    }

    private const val TOKEN_KEY = "auth_token"
    private const val USER_KEY = "user_key"

    fun saveToken(token: String) {
        settings.putString(TOKEN_KEY, token)
    }

    fun getToken(): String? {
        return settings.getStringOrNull(TOKEN_KEY)
    }

    fun saveUser(email: String) {
        return settings.putString(USER_KEY, email)
    }
    fun getUser(): String? {
        return settings.getStringOrNull(USER_KEY)
    }

    fun clearToken() {
        settings.remove(TOKEN_KEY)
        settings.remove(USER_KEY)
    }

    suspend fun isTokenValid(): String? {
        return try {
            authUseCase.me()
            getToken()
        } catch (e: Exception) {
            null
        }
    }
}