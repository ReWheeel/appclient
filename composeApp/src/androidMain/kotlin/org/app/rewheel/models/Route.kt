package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Route(
    val uuid: String,
    val name: String,
    val distance_kilometers: Double,
    val duration_minutes: Double,
    val geo_points: List<GeoPoint> = emptyList(),
    val points: Long,
)

/** Distance and points are calculated by the server. */
@Serializable
data class NewRoute(
    val name: String,
    val duration_minutes: Double,
    val geo_points: List<GeoPoint>,
)
