package org.app.rewheel.viewmodels


import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.compose.runtime.State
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
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.Route
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.serviceImpl.RouteServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase
import org.app.rewheel.usescase.RouteUseCase
import org.app.rewheel.utils.JsonGeoPointsUtil
import org.osmdroid.util.GeoPoint

class LiveTourViewModel(private val context: Context) : ViewModel() {
    private val routeService = RouteServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val authUseCase = AuthUseCase(
        authService = AuthServiceImpl(
            client = HttpClientProvider.client,
            tokenStorage = TokenStorage
        )
    )
    private val routeUseCase = RouteUseCase(routeService = routeService, authUseCase = authUseCase)

    private val jsonGeoPointsUtil = JsonGeoPointsUtil()
    val route = mutableStateListOf<GeoPoint>()
    var last_location = mutableStateOf<Location?>(null)
    var total_distance = mutableStateOf(0f)
    var is_tracking = mutableStateOf(false)
    var elapsed_seconds = mutableStateOf(0)
    var initial_latitude = mutableStateOf(19.4326)
    var initial_longitude = mutableStateOf(-99.1332)
    var location_ready = mutableStateOf(false)

    var isLoading = mutableStateOf(false)
    var routeCreated = mutableStateOf(false)


    private val _routes = mutableStateOf<List<Route>>(emptyList())
    val routes = _routes as State<List<Route>>

    private val _routeFetch = mutableStateOf<Route?>(null)
    val routeFetch: State<Route?> get() = _routeFetch

    init {
        checkInitialLocation()
    }

    suspend fun toggleTracking() {
        is_tracking.value = !is_tracking.value
        if (is_tracking.value) {
            startTracking()
        } else {
            isLoading.value = true
            val geoPointsModel = jsonGeoPointsUtil.convertGeoPointsToModel(route)
            val distance = jsonGeoPointsUtil.calculateTotalDistance(route)

            val date_time = java.text.SimpleDateFormat(
                "dd 'de' MMMM 'del' yyyy",
                java.util.Locale("es", "ES")
            ).format(System.currentTimeMillis())

            val routeObj = Route(
                name = "Recorrido $date_time",
                distance_kilometers = distance,
                duration_minutes = elapsed_seconds.value / 60.0,
                geo_points = geoPointsModel,
                points = jsonGeoPointsUtil.calculatePoints(distance, elapsed_seconds.value)
            )
            try {
                routeUseCase.createRoute(routeObj)
                routeCreated.value = true
            } catch (e: Exception) {
                Log.e("LiveTourViewModel", "Error al crear la ruta", e)
            } finally {
                resetTracking()
                isLoading.value = false
            }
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
                delay(5_000)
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

    suspend fun fetchMyRoutes(): List<Route>? {
        return try {
            val result = routeUseCase.getRoutesByUser()
            _routes.value = result
            result
        } catch (e: Exception) {
            Log.e("LiveTourViewModel", "Error al obtener rutas", e)
            null
        }
    }
    suspend fun fetchRouteByUUID(routeId: String): Route? {
        return try {
            val result = routeUseCase.getRouteByUUID(routeId)
            _routeFetch.value = result
            result
        } catch (e: Exception) {
            Log.e("LiveTourViewModel", "Error al obtener ruta por ID", e)
            null
        }
    }
}