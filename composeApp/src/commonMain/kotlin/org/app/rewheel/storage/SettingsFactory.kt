package org.app.rewheel.storage

import com.russhwolf.settings.Settings

expect class SettingsFactory {
    fun createSettings(): Settings
}