package org.app.rewheel.models.auth

import kotlinx.serialization.Serializable

@Serializable
data class RegisterUser (
//    var username: String? = null,
    var email: String,
    var password: String
)