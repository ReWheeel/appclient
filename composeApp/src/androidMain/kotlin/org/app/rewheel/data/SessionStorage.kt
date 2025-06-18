package org.app.rewheel.data

import com.russhwolf.settings.Settings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Keeps the session token and the theme preference on the device. */
class SessionStorage(private val settings: Settings) {

    private val _token = MutableStateFlow(settings.getStringOrNull(TOKEN_KEY))
    val token: StateFlow<String?> = _token.asStateFlow()

    // null follows the system theme
    private val _darkMode = MutableStateFlow(settings.getBooleanOrNull(DARK_MODE_KEY))
    val darkMode: StateFlow<Boolean?> = _darkMode.asStateFlow()

    fun saveToken(token: String) {
        settings.putString(TOKEN_KEY, token)
        _token.value = token
    }

    fun clear() {
        settings.remove(TOKEN_KEY)
        _token.value = null
    }

    fun setDarkMode(enabled: Boolean) {
        settings.putBoolean(DARK_MODE_KEY, enabled)
        _darkMode.value = enabled
    }

    private companion object {
        const val TOKEN_KEY = "auth_token"
        const val DARK_MODE_KEY = "dark_mode"
    }
}
