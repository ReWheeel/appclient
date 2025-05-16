package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.app.rewheel.enums.UserRole
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class User(
    val uuid: String,
    val nickname: String? = null,
    val name: String? = null,
    val email: String,
    val phone: String? = null,

    val password: String? = null,

    @Serializable(with = BigIntegerSerializer::class)
    val points: BigInteger? = null,
    val photo: String? = null,
    val role: UserRole? = null,
    val suscription: Suscription? = null,
    val routes: List<Route>? = emptyList(),
    val friendships: List<Friendship>? = emptyList(),
    val  userEvents: String? = null,
    val events: List<Event>? = emptyList()
)
