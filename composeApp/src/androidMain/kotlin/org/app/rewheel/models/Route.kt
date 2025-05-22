package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Serializable
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class Route(
    val uuid: String? = null,
    val name: String,
    val distance_kilometers: Double,
    val duration_minutes: Double,
//    val geo_points: String,
    val geo_points: List<GeoPoint> = emptyList(),
    @Serializable(with = BigIntegerSerializer::class)
    val points: BigInteger,

    val user: User? = null,

    val user_uuid: String? = null,
)
