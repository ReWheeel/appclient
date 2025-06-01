package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val uuid: String,
    val nickname: String? = null,
    val name: String? = null,
    // Only present for the logged user
    val email: String? = null,
    val phone: String? = null,
    val points: Long? = null,
    val photo: String? = null,
    val suscription: Suscription? = null,
) {
    val displayName: String get() = nickname ?: name ?: "Ciclista"
}
