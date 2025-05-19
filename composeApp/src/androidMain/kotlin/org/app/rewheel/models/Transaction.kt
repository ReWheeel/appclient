package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class Transaction(
    val uuid: String ? = null,
    val description: String ? = null,

    @Serializable(with = BigIntegerSerializer::class)
    val points: BigInteger,

    val user: User,
    val reward: Reward
)
