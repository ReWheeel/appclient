package org.app.rewheel.storage

import com.russhwolf.settings.Settings
import org.app.rewheel.models.User

object TokenStorage {
    private lateinit var settings: Settings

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

    fun clearToken() {
        settings.remove(TOKEN_KEY)
    }

}
