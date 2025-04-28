package org.app.rewheel.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class LoginJWT (
    val token: String,
    val expiresIn: Long,
)