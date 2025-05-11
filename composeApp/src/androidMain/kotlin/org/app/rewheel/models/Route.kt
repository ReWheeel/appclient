package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Route(
    val  name: String,
    val distance_kilometers: Double,
    val duration_Minutes: Int,
)
