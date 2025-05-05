package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val uuid: String,
    val description: String,
    val points: BigInteger,

    val user: User,
    val reward: Reward
)
