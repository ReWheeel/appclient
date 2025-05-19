package org.app.rewheel.screens.events

import android.graphics.drawable.Icon
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.location
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.jetbrains.compose.resources.painterResource
import appclient.composeapp.generated.resources.person
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.common.OtherImageAsync
import org.app.rewheel.components.events.RowParticipants
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.viewmodels.EventsViewModel
import org.app.rewheel.utils.ConvertDateUtil
import org.app.rewheel.utils.JsonGeoPointsUtil

class EventDetailScreen(val eventId: String) : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!
        val orangeColor = Color(0xFFFF8D4E)
        val backgroundColor = Color.White
        val surfaceColor = Color(0xFFFAFAFA)
        val eventViewModel = remember { EventsViewModel() }
        var isJoined by remember { mutableStateOf(eventViewModel.isUserInEvent) }

        val convertDateUtil = ConvertDateUtil()
        val jsonGeoPointsUtil = JsonGeoPointsUtil()
        var isLoading by remember { mutableStateOf(false) }

        LoadScreens(
            loadData = { eventViewModel.getEventByUUID(eventId) },
            content = { eventWithUser ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(surfaceColor)
                        .verticalScroll(rememberScrollState())
                ) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color.White,
                        elevation = 1.dp
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                                .padding(horizontal = 8.dp)
                        ) {
                            IconButton(
                                onClick = { navigator.pop() },
                                modifier = Modifier.align(Alignment.CenterStart)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Volver",
                                    tint = Color.DarkGray
                                )
                            }
                            Text(
                                text = "Detalles del Evento",
                                modifier = Modifier.align(Alignment.Center),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp)
                            .padding(16.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.LightGray)
                    ) {
                        OtherImageAsync(
                            url = eventWithUser?.event?.image_url ?: "",
                        )
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp)
                    ) {
                        Text(
                            text = eventWithUser?.event?.name ?: "Nombre no disponible",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = orangeColor,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Ubicación",
                                tint = orangeColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = eventWithUser?.event?.place_name ?: "",
                                fontSize = 16.sp,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = "Fecha",
                                tint = orangeColor,
                                modifier = Modifier.size(20.dp)
                            )
                            Text(
                                text = convertDateUtil.formatToFullDateWithNameAndTime(eventWithUser?.event?.start_date ?: ""),
                                fontSize = 16.sp,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        RowParticipants(eventWithUser?.users ?: emptyList(), totalParticipants = eventWithUser?.users?.size ?: 0)
                        Spacer(modifier = Modifier.height(24.dp))

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            backgroundColor = Color.White,
                            elevation = 0.dp,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Descripción",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = orangeColor
                                )
                                Text(
                                    text = eventWithUser?.event?.description ?: "",
                                    fontSize = 15.sp,
                                    modifier = Modifier.padding(top = 8.dp)
                                )
                            }
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            backgroundColor = Color.White,
                            elevation = 0.dp,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Ubicación",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = orangeColor
                                )
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp)
                                        .padding(top = 8.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                ) {
                                    MapComponent(
                                        latitude = jsonGeoPointsUtil.parseGeoPoints(eventWithUser?.event?.location ?: "").firstOrNull()?.latitude ?: 0.0,
                                        longitude = jsonGeoPointsUtil.parseGeoPoints(eventWithUser?.event?.location ?: "").firstOrNull()?.longitude ?: 0.0,
                                        zoom_level = 16.6,
                                        route_points = jsonGeoPointsUtil.parseGeoPoints(eventWithUser?.event?.location ?: ""),
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Puntos: ",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = "${eventWithUser?.event?.points ?: 0} pts",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = orangeColor
                                )
                            }


                            Button(
                                onClick = {
                                    isLoading = true
                                    CoroutineScope(Dispatchers.Main).launch {
                                        eventViewModel.joinOrLeaveEvent()
                                        delay(2000)
                                        isLoading = false
                                    }
                                },
                                modifier = Modifier
                                    .width(140.dp)
                                    .height(44.dp),
                                shape = RoundedCornerShape(22.dp),
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = if (isJoined.value) Color.White else orangeColor
                                ),
                                border = if (isJoined.value) BorderStroke(1.dp, orangeColor) else null
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(
                                        color = if (isJoined.value) orangeColor else Color.White,
                                        modifier = Modifier.size(20.dp)
                                    )
                                } else {
                                    Text(
                                        text = if (isJoined.value) "Unido" else "Unirme",
                                        color = if (isJoined.value) orangeColor else Color.White,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }
            }
        )
    }
}