package org.app.rewheel.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class LoginUser(
    val email: String,
    val password: String
)