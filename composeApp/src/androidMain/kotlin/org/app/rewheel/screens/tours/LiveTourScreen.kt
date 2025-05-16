package org.app.rewheel.screens

import android.Manifest
import android.app.Application
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.AlertDialog
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.core.content.ContextCompat
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.launch
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.components.buttons.ButtonRide
import org.app.rewheel.screens.tours.SuccessRouteScreen
import org.app.rewheel.viewmodels.LiveTourViewModel


class LiveTourScreen() : Screen {
    @Composable
    override fun Content() {
        val context = LocalContext.current.applicationContext as Application
        val viewModel: LiveTourViewModel = remember { LiveTourViewModel(context) }
        val route = viewModel.route
        val is_tracking by viewModel.is_tracking
        val elapsed_seconds by viewModel.elapsed_seconds
        val initial_latitude by viewModel.initial_latitude
        val initial_longitude by viewModel.initial_longitude
        val location_ready by viewModel.location_ready
        val navigator = LocalNavigator.current!!

        val isLoading by viewModel.isLoading
        val routeCreated by viewModel.routeCreated
        val coroutineScope = rememberCoroutineScope()


        val minutes = elapsed_seconds / 60
        val seconds = elapsed_seconds % 60
        val date_formated = String.format("%02d:%02d", minutes, seconds)
        var date_time by remember {
            mutableStateOf(
                java.text.SimpleDateFormat(
                    "dd 'de' MMMM 'del' yyyy",
                    java.util.Locale("es", "ES")
                ).format(System.currentTimeMillis())
            )
        }
        val orange = Color(0xFFF5853F)


        var showPermissionDialog by remember { mutableStateOf(false) }
        val permissionLauncher = rememberLauncherForActivityResult (
            contract = ActivityResultContracts.RequestPermission(),
            onResult = { isGranted ->
                if (isGranted) {
                    viewModel.checkInitialLocation()
                } else {
                    showPermissionDialog = true
                }
            }
        )

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = orange)
            }
            return
        }

        if (routeCreated) {
            LaunchedEffect(Unit) {
                navigator.push(SuccessRouteScreen())
                viewModel.routeCreated.value = false
            }
            return
        }


        LaunchedEffect(Unit) {
            val permission = Manifest.permission.ACCESS_FINE_LOCATION
            val granted = ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED
            if (!granted) {
                permissionLauncher.launch(permission)
            } else {
                viewModel.checkInitialLocation()
            }
        }
        if (showPermissionDialog) {
            AlertDialog(
                onDismissRequest = {},
                confirmButton = {
                    TextButton(onClick = {
                        showPermissionDialog = false
                        permissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                    }) {
                        Text("Conceder permiso")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showPermissionDialog = false }) {
                        Text("Cancelar")
                    }
                },
                title = { Text("Permiso de ubicación requerido") },
                text = { Text("Esta aplicación necesita acceso a tu ubicación para mostrar el mapa.") }
            )
        }

        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Surface(
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
                    .zIndex(1f)
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(32.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier
                    ) {
                        IconButton(
                            onClick = { navigator.pop() },
                            modifier = Modifier.size(36.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver",
                                tint = Color.Black,
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Column {
                            Text(
                                text = "Mi recorrido",
                                color = Color.Black,
                                style = MaterialTheme.typography.h6.copy(
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )

                            Text(
                                text = date_time,
                                color = Color(0xFF3700B3),
                                style = MaterialTheme.typography.body1
                            )
                        }
                    }

                    Box {
                        if (!is_tracking) {
                            val offsets = listOf(
                                DpOffset(-1.dp, -1.dp),
                                DpOffset(1.dp, -1.dp),
                                DpOffset(-1.dp, 1.dp),
                                DpOffset(1.dp, 1.dp)
                            )
                            offsets.forEach { offset ->
                                Text(
                                    text = date_formated,
                                    color = orange,
                                    style = MaterialTheme.typography.h6.copy(
                                        fontSize = 40.sp,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.offset(x = offset.x, y = offset.y)
                                )
                            }
                        }
                        Text(
                            text = date_formated,
                            color = if (is_tracking) orange else Color.White,
                            style = MaterialTheme.typography.h6.copy(
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }


            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                if (location_ready) {
                    MapComponent(
                        modifier = Modifier.fillMaxSize(),
                        latitude = initial_latitude,
                        longitude = initial_longitude,
                        route_points = route
                    )
                    ButtonRide(
                        is_tracking,
                        onClick = {
                            coroutineScope.launch {
                                try {
                                    viewModel.toggleTracking()
                                }catch (e:Exception){
                                    println("Error al iniciar el recorrido: ${e.message}")
                                }
                            }
                        },
                        modifier = Modifier
                            .padding(56.dp)
                            .align(Alignment.BottomCenter)
                    )
                } else {
                    CircularProgressIndicator(color = orange, modifier = Modifier.align(Alignment.Center))
                }
            }

        }
    }
}