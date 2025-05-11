package org.app.rewheel.storage
import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings

class SettingsFactory(private val context: Context) {
     fun createSettings(): Settings {
        val delegate = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        return SharedPreferencesSettings(delegate)
    }
}