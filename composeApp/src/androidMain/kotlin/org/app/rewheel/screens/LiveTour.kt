package org.app.rewheel.screens

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.android.gms.tasks.Tasks
import kotlinx.coroutines.Dispatchers
import org.app.rewheel.components.MapComponent
import org.osmdroid.util.GeoPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

@Composable
fun LiveTour() {
    val context = LocalContext.current
    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    val route = remember { mutableStateListOf<GeoPoint>() }
    var last_location by remember { mutableStateOf<Location?>(null) }
    var total_distance by remember { mutableStateOf(0f) }
    var is_tracking by remember { mutableStateOf(false) }
    var elapsed_seconds by remember { mutableStateOf(0) }

    LaunchedEffect(is_tracking) {
        while (is_tracking) {
            delay(1000)
            elapsed_seconds++
        }
    }
    LaunchedEffect(is_tracking) {
        while (is_tracking) {
            delay(10_000)
            val hasPermission = ContextCompat.checkSelfPermission(
                context, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED

            if (!hasPermission) {
                Log.e("LiveTour", "No tiene permiso de ubicación")
                continue
            }

            try {
                val location = withContext(Dispatchers.IO) {
                    Tasks.await(
                        fusedLocationClient.getCurrentLocation(
                            Priority.PRIORITY_HIGH_ACCURACY,
                            CancellationTokenSource().token
                        )
                    )
                }

                location?.let {
                    val geoPoint = GeoPoint(it.latitude, it.longitude)
                    route.add(geoPoint)

                    last_location?.let { last ->
                        total_distance += last.distanceTo(it)
                    }
                    last_location = it
                }
            } catch (e: Exception) {
                Log.e("LiveTour", "Error al obtener ubicación", e)
            }
        }
    }
    val minutes = elapsed_seconds / 60
    val seconds = elapsed_seconds % 60

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(53.dp)
                .background(Color(0xFF3700B3))
                .zIndex(1f),
            contentAlignment = Alignment.Center
        ) {
            Text("Live Tour", color = Color.White, style = MaterialTheme.typography.h6)
        }

        Column(modifier = 
            Modifier.padding(8.dp)
            .zIndex(1f)
        ) {
            Text("Tiempo transcurrido: ${"%02d:%02d".format(minutes, seconds)}")
            Text("Distancia recorrida: ${total_distance.toInt()} m")
        }

        Box(modifier = Modifier.weight(1f)) {
            MapComponent(
                modifier = Modifier.fillMaxSize(),
                route_points = route
            )

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.BottomCenter
            ) {
                Box(
                    modifier = Modifier
                        .padding(16.dp)
                        .background(
                            color = if (is_tracking) Color.Red else Color.Green,
                            shape = MaterialTheme.shapes.medium
                        )
                        .clickable {
                            is_tracking = !is_tracking
                            if (!is_tracking) {
                                elapsed_seconds = 0
                                total_distance = 0f
                                route.clear()
                                last_location = null
                            }
                        }
                        .padding(horizontal = 24.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = if (is_tracking) "parar" else "iniiciar",
                        color = Color.White
                    )
                }
            }
        }
    }
}
