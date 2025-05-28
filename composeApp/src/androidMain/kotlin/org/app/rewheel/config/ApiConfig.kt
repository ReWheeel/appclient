package org.app.rewheel.config

import org.app.rewheel.BuildConfig

object ApiConfig {
    val BASE_URL = BuildConfig.API_URL.trimEnd('/')
    const val TIMEOUT = 30
}