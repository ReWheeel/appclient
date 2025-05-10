package org.app.rewheel.storage

import com.russhwolf.settings.Settings

object TokenStorage {
    private lateinit var settings: Settings

    fun init(settingsFactory: SettingsFactory) {
        settings = settingsFactory.createSettings()
    }

    private const val TOKEN_KEY = "auth_token"
    private const val EMAIL_KEY = "user_email"

    fun saveToken(token: String) {
        settings.putString(TOKEN_KEY, token)
    }

    fun getToken(): String? {
        return settings.getStringOrNull(TOKEN_KEY)
    }

    fun clearToken() {
        settings.remove(TOKEN_KEY)
    }

    fun saveEmail(email: String) {
        settings.putString(EMAIL_KEY, email)
    }

    fun getEmail(): String? {
        return settings.getStringOrNull(EMAIL_KEY)
    }
}
