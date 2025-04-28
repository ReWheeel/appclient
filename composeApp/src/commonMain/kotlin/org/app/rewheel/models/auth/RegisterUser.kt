package org.app.rewheel.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class RegisterUser (
    var name: String,
    var email: String,
    var password: String
)