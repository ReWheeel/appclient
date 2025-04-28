package org.app.rewheel.storage

import com.russhwolf.settings.Settings

object TokenStorage {
    private lateinit var settings: Settings

    fun init(settingsFactory: SettingsFactory) {
        settings = settingsFactory.createSettings()
    }

    private const val TOKEN_KEY = "auth_token"

    fun saveToken(token: String) {
        settings.putString(TOKEN_KEY, token)
    }

    fun getToken(): String? {
        return settings.getStringOrNull(TOKEN_KEY)
    }

    fun clearToken() {
        settings.remove(TOKEN_KEY)
    }
}
