package org.app.rewheel.screens

import android.app.Application
import androidx.compose.foundation.layout.*
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.compose.material.Text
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
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.map.MapComponent
import org.app.rewheel.components.buttons.ButtonRide
import org.app.rewheel.viewmodels.LiveTourViewModel


object LiveTourScreen : Screen {
    @Composable
    override fun Content() {
        val context = LocalContext.current.applicationContext as Application
        val viewModel: LiveTourViewModel = remember { LiveTourViewModel(context) }

        val route = viewModel.route
        val is_tracking by viewModel.is_tracking
        val elapsed_seconds by viewModel.elapsed_seconds
        val initial_latitude by viewModel.initial_latitude
        val initial_longitude by viewModel.initial_longitude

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
                    Column(
                        modifier = Modifier.padding(end = 16.dp)
                    ) {
                        Text(
                            text = "Mi recorrido",
                            color = Color.Black,
                            style = MaterialTheme.typography.h6
                                .copy(fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        )
                        Text(
                            text = "$date_time",
                            color = Color(0xFF3700B3),
                            style = MaterialTheme.typography.body1
                        )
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
                MapComponent(
                    modifier = Modifier.fillMaxSize(),
                    latitude = initial_latitude,
                    longitude = initial_longitude,
                    route_points = route
                )

                ButtonRide(
                    is_tracking,
                    onClick = { viewModel.toggleTracking() },
                    modifier = Modifier
                        .padding(56.dp)
                        .align(Alignment.BottomCenter)
                )
            }
        }
    }
}