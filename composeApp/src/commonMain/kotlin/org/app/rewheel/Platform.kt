package org.app.rewheel

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform