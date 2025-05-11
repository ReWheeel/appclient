package org.app.rewheel.viewmodels


import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.tasks.Tasks
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.osmdroid.util.GeoPoint

class LiveTourViewModel(private val context: Context) : ViewModel() {
    val route = mutableStateListOf<GeoPoint>()
    var last_location = mutableStateOf<Location?>(null)
    var total_distance = mutableStateOf(0f)
    var is_tracking = mutableStateOf(false)
    var elapsed_seconds = mutableStateOf(0)
    var initial_latitude = mutableStateOf(19.4326)
    var initial_longitude = mutableStateOf(-99.1332)
    var location_ready = mutableStateOf(false)
    init {
        checkInitialLocation()
    }

    fun toggleTracking() {
        is_tracking.value = !is_tracking.value
        if (is_tracking.value) {
            startTracking()
        } else {
            resetTracking()
        }
    }

    private fun startTracking() {
        viewModelScope.launch {
            while (is_tracking.value) {
                delay(1000)
                elapsed_seconds.value++
            }
        }

        viewModelScope.launch {
            while (is_tracking.value) {
                delay(10_000)
                updateLocation()
            }
        }
    }

    private fun resetTracking() {
        route.clear()
        last_location.value = null
        total_distance.value = 0f
        elapsed_seconds.value = 0
    }

    private fun updateLocation() {
        val hasPermission = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!hasPermission) {
            Log.e("LiveTourViewModel", "No tiene permiso de ubicación")
            return
        }

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
                val location = Tasks.await(
                    fusedLocationClient.getCurrentLocation(
                        Priority.PRIORITY_HIGH_ACCURACY,
                        CancellationTokenSource().token
                    )
                )

                location?.let {
                    val geoPoint = GeoPoint(it.latitude, it.longitude)
                    route.add(geoPoint)

                    last_location.value?.let { last ->
                        total_distance.value += last.distanceTo(it)
                    }
                    last_location.value = it
                }
            } catch (e: Exception) {
                Log.e("LiveTourViewModel", "Error al obtener ubicación", e)
            }
        }
    }

    fun checkInitialLocation() {
        val hasPermission = ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (hasPermission) {
            viewModelScope.launch(Dispatchers.IO) {
                try {
                    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
                    val location = Tasks.await(
                        fusedLocationClient.getCurrentLocation(
                            Priority.PRIORITY_HIGH_ACCURACY,
                            CancellationTokenSource().token
                        )
                    )
                    location?.let {
                        initial_latitude.value = it.latitude
                        initial_longitude.value = it.longitude
                        location_ready.value = true
                    }
                } catch (e: Exception) {
                    Log.e("LiveTourViewModel", "Error obteniendo ubicación inicial", e)
                }
            }
        } else {
            Log.e("LiveTourViewModel", "No tiene permiso de ubicación")
        }
    }
}