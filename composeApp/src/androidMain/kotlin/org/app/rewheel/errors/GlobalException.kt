package org.app.rewheel.errors

open class GlobalException(
    val code: Int,
    override val message: String
) : Exception(message)
