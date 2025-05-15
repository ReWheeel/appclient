package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Serializable
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class Route(
    val name: String,
    val distance_kilometers: Double,
    val duration_Minutes: Int,
    val geoPoints: String,
    @Serializable(with = BigIntegerSerializer::class)
    val points: BigInteger,
    val user: User? = null,
)
