package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class Reward(
    val uuid: String,
    val title: String,
    val description: String,
    val status: Boolean,
    @Serializable(with = BigIntegerSerializer::class)
    val points: BigInteger,
    val image_url: String,
    val business_uuid: String,
    val business: Business? = null,
)