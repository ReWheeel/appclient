package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class GeoPoint(
    val uuid: String ? = null,
    val route_uuid: String? = null,
    val latitude: Double,
    val longitude: Double,
)