package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class Reward(
    val uuid: String,
    val title: String,
    val descrition: String,
    val status: Boolean,
    @Contextual
    val points: BigInteger,
    val image_url: String,
    val business: Business,
)