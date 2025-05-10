package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class User(
    val uuid: String,
    val nickname: String,
    val name: String,
    val email: String,

    val phone: String,

    @Contextual
    val points: BigInteger?,
    val photo: String?,
//    val role: UserRole,
//    val suscription: Suscription?,
//    val routes: List<Route>,
//    val friendships: List<Friendship>
)
