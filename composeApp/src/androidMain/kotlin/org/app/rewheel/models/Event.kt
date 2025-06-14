package org.app.rewheel.models

import kotlinx.serialization.SerializationException
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class Event(
    val uuid: String,
    val name: String,
    val description: String? = null,
    // JSON text with the points of the route: [{"lat":19.7,"lng":-101.1}]
    val location: String? = null,
    val points: Long,
    val start_date: String,
    val end_date: String,
    val image_url: String? = null,
    val place_name: String? = null,
) {
    val path: List<GeoPoint>
        get() = try {
            Json.decodeFromString<List<EventPoint>>(location.orEmpty()).map { GeoPoint(it.lat, it.lng) }
        } catch (e: SerializationException) {
            emptyList()
        }
}

@Serializable
private data class EventPoint(val lat: Double, val lng: Double)
