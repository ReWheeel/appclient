package org.app.rewheel.screens.tours

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.coroutineScope
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.ButtonRide
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.GeoPoint
import org.app.rewheel.models.NewRoute
import org.app.rewheel.models.Route
import org.app.rewheel.state.userMessage
import org.app.rewheel.tracking.Ride
import org.app.rewheel.tracking.RideTracker
import org.app.rewheel.tracking.TrackingService
import org.app.rewheel.utils.formatKm
import org.app.rewheel.utils.formatTimer
import org.app.rewheel.utils.formatToday

private const val MIN_POINTS = 2

data class LiveTourState(
    val location: GeoPoint? = null,
    val saving: Boolean = false,
    val message: String? = null,
    val saved: Route? = null,
)

class LiveTourScreenModel : ScreenModel {

    private val _state = MutableStateFlow(LiveTourState())
    val state = _state.asStateFlow()

    // Only called once the permission is granted
    @SuppressLint("MissingPermission")
    fun findLocation(context: Context) {
        LocationServices.getFusedLocationProviderClient(context)
            .getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                _state.value = if (location == null) _state.value.copy(message = "Activa el GPS para ubicarte en el mapa.")
                else _state.value.copy(location = GeoPoint(location.latitude, location.longitude), message = null)
            }
            .addOnFailureListener { error ->
                Log.w("LiveTour", "Location failed", error)
                _state.value = _state.value.copy(message = "No pudimos obtener tu ubicación.")
            }
    }

    fun start(context: Context) {
        _state.value = _state.value.copy(message = null)
        RideTracker.start()
        TrackingService.start(context)
    }

    /** If saving fails the ride is kept, so the user can try again. */
    fun finish(context: Context) {
        TrackingService.stop(context)
        RideTracker.finish()
        val ride = RideTracker.ride.value ?: return
        if (ride.points.size < MIN_POINTS) {
            RideTracker.clear()
            _state.value = _state.value.copy(message = "El recorrido fue muy corto para guardarlo.")
            return
        }
        _state.value = _state.value.copy(saving = true, message = null)
        coroutineScope.launch {
            try {
                val me = AppContainer.users.me().uuid
                val route = AppContainer.routes.create(
                    me, NewRoute("Recorrido del ${formatToday()}", ride.seconds / 60.0, ride.points)
                )
                RideTracker.clear()
                _state.value = _state.value.copy(saving = false, saved = route)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w("LiveTour", "The ride was not saved", e)
                _state.value = _state.value.copy(saving = false, message = e.userMessage())
            }
        }
    }

    fun discard(context: Context) {
        TrackingService.stop(context)
        RideTracker.clear()
        _state.value = _state.value.copy(message = null)
    }
}

class LiveTourScreen : Screen {
    @Composable
    override fun Content() {
        val context = LocalContext.current.applicationContext
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { LiveTourScreenModel() }
        val state by model.state.collectAsState()
        val ride by RideTracker.ride.collectAsState()
        var hasPermission by remember { mutableStateOf(context.canUseLocation()) }

        val permissions = rememberLauncherForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            hasPermission = context.canUseLocation()
        }
        val askPermissions = { permissions.launch(requiredPermissions()) }

        LaunchedEffect(Unit) { if (!hasPermission) askPermissions() }
        LaunchedEffect(hasPermission) { if (hasPermission) model.findLocation(context) }
        LaunchedEffect(state.saved) { state.saved?.let { navigator.replace(SuccessRouteScreen(it.points, it.distance_kilometers)) } }
        BackHandler(enabled = state.saving) {}

        Column(modifier = Modifier.fillMaxSize()) {
            Surface(shadowElevation = 6.dp, color = MaterialTheme.colorScheme.surface) {
                Column {
                    TopBar(title = "Mi recorrido")
                    RideStats(ride)
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                val position = ride?.points?.lastOrNull() ?: state.location
                when {
                    !hasPermission -> PermissionMessage(askPermissions)
                    position != null -> MapComponent(
                        center = position,
                        path = ride?.points.orEmpty(),
                        modifier = Modifier.fillMaxSize(),
                    )
                    state.message == null -> CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    state.message?.let { Notice(it) }
                    when {
                        state.saving -> CircularProgressIndicator()
                        ride?.finishedAt != null -> {
                            CustomButton("Guardar recorrido", onClick = { model.finish(context) })
                            CustomButton("Descartar", onClick = { model.discard(context) })
                        }
                        position != null && hasPermission -> ButtonRide(
                            isActive = ride != null,
                            size = 104.dp,
                            onClick = { if (ride == null) model.start(context) else model.finish(context) },
                        )
                        state.message != null -> CustomButton("Reintentar", onClick = { model.findLocation(context) })
                    }
                }
            }
        }
    }
}

@Composable
private fun RideStats(ride: Ride?) {
    var seconds by remember { mutableLongStateOf(ride?.seconds ?: 0) }
    LaunchedEffect(ride?.startedAt, ride?.finishedAt) {
        do {
            seconds = ride?.seconds ?: 0
            delay(500)
        } while (ride != null && ride.finishedAt == null)
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 24.dp, end = 24.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(formatToday(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(formatKm((ride?.meters ?: 0.0) / 1000), style = MaterialTheme.typography.titleLarge)
        }
        Text(formatTimer(seconds), style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun PermissionMessage(onAsk: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        EmptyMessage("Necesitamos tu ubicación", "La usamos solo durante el recorrido, para dibujar tu ruta y medir la distancia.")
        CustomButton("Dar permiso", onClick = onAsk)
    }
}

@Composable
private fun Notice(text: String) {
    Surface(shape = MaterialTheme.shapes.medium, shadowElevation = 4.dp) {
        Text(text, modifier = Modifier.padding(16.dp))
    }
}

private fun Context.canUseLocation() =
    ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED

private fun requiredPermissions() = buildList {
    add(Manifest.permission.ACCESS_FINE_LOCATION)
    add(Manifest.permission.ACCESS_COARSE_LOCATION)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) add(Manifest.permission.POST_NOTIFICATIONS)
}.toTypedArray()
