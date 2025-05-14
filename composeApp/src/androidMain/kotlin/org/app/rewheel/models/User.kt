package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.app.rewheel.enums.UserRole

@Serializable
data class User(
    val uuid: String,
    val nickname: String? = null,
    val name: String,
    val email: String,
    val phone: String? = null,
    @Contextual
    val points: BigInteger?,
    val photo: String? = null,
    val role: UserRole? = null,
    val suscription: Suscription? = null,
    val routes: List<Route> = emptyList(),
    val friendships: List<Friendship> = emptyList(),
    val  userEvents: String? = null,
    val events: List<Event> = emptyList()
)
