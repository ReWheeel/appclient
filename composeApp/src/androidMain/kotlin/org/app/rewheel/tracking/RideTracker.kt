package org.app.rewheel.tracking

import android.location.Location
import android.os.SystemClock
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.app.rewheel.models.GeoPoint

data class Ride(
    val points: List<GeoPoint> = emptyList(),
    val meters: Double = 0.0,
    // Time since boot, it does not change if the user adjusts the clock
    val startedAt: Long = 0,
    val finishedAt: Long? = null,
) {
    val seconds: Long
        get() = if (startedAt == 0L) 0 else ((finishedAt ?: SystemClock.elapsedRealtime()) - startedAt) / 1000
}

/** Holds the current ride. The service writes here and the screen reads it. */
object RideTracker {

    private const val MAX_ACCURACY_METERS = 30f

    private val _ride = MutableStateFlow<Ride?>(null)
    val ride: StateFlow<Ride?> = _ride.asStateFlow()

    fun start() {
        _ride.value = Ride(startedAt = SystemClock.elapsedRealtime())
    }

    fun finish() = _ride.update { it?.copy(finishedAt = it.finishedAt ?: SystemClock.elapsedRealtime()) }

    fun clear() {
        _ride.value = null
    }

    fun add(location: Location) {
        if (location.accuracy > MAX_ACCURACY_METERS) return
        _ride.update { ride ->
            if (ride == null || ride.finishedAt != null) return@update ride
            val meters = ride.points.lastOrNull()?.let { distance(it, location) } ?: 0f
            ride.copy(
                points = ride.points + GeoPoint(location.latitude, location.longitude),
                meters = ride.meters + meters,
            )
        }
    }

    private fun distance(from: GeoPoint, to: Location): Float {
        val result = FloatArray(1)
        Location.distanceBetween(from.latitude, from.longitude, to.latitude, to.longitude, result)
        return result[0]
    }
}
