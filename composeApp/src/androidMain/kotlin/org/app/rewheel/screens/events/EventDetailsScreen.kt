package org.app.rewheel.screens.events

import android.graphics.drawable.Icon
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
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
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.common.OtherImageAsync
import org.app.rewheel.components.events.RowParticipants
import org.app.rewheel.viewmodels.EventsViewModel
import org.app.rewheel.utils.ConvertDateUtil
class EventDetailScreen(val eventId: String) : Screen {
    @Composable
    override fun Content() {
        var isJoined by remember { mutableStateOf(false) }
        val navigator = LocalNavigator.current!!
        val orangeColor = Color(0xFFFF8D4E)
        val backgroundColor = Color.White
        val eventViewModel = remember { EventsViewModel() }
        val convertDateUtil = ConvertDateUtil()
        val totalParticipants = eventViewModel.totalUsers
        LoadScreens(
            loadData = {
                eventViewModel.getEventByUUID(eventId)
            },
            content = {
                eventWithUser ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(backgroundColor)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .background(Color.White)
                    ) {
                        Text(
                            text = "Detalles del Evento",
                            modifier = Modifier.align(Alignment.Center),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium
                        )
                        IconButton(
                            onClick = { navigator.pop() },
                            modifier = Modifier.align(Alignment.CenterStart)
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .background(Color(0xFFF5F5F5))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                                .width(500.dp)
                        ) {
                            OtherImageAsync(
                                url = eventWithUser?.event?.image_url ?: ""
                            )
                        }
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = eventWithUser?.event?.name ?: "Nombre no disponible",
                                fontSize = 40.sp,
                                fontWeight = FontWeight.Bold,
                                color = orangeColor
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(top = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocationOn,
                                    contentDescription = "Ubicación",
                                    tint = orangeColor
                                )
                                Text(
                                    text = eventWithUser?.event?.place_name ?: "",
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(top = 4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DateRange,
                                    contentDescription = "Fecha",
                                    tint = orangeColor
                                )
                                Text(
                                    text = convertDateUtil.formatToFullDateWithNameAndTime(eventWithUser?.event?.start_date ?: ""),
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 4.dp)
                                )
                            }

                            RowParticipants(eventWithUser?.users ?: emptyList(), totalParticipants)
                            Text(
                                text = "Descripcion",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 16.dp)
                            )

                            Text(
                                text = eventWithUser?.event?.description ?: "Descripción no disponible",
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                            Text(
                                text = "Ubicacion",
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 16.dp)
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp)
                                    .padding(top = 8.dp, bottom = 32.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color(0xFFE0E0E0))
                            ) {

                                Image(
                                    painter = painterResource(Res.drawable.location),
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            Row(
                                modifier = Modifier.Companion.fillMaxWidth().padding(horizontal = 24.dp),
                                verticalAlignment = Alignment.Companion.CenterVertically
                            ){
                                Text(
                                    text = "Puntos:",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                                Text(
                                    text = "${eventWithUser?.event?.points ?: 0} pts",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                                Spacer(modifier= Modifier.padding(32.dp))
                                // Botón de unirse
                                Button(
                                    onClick = { isJoined = !isJoined },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                        .height(48.dp),
                                    shape = RoundedCornerShape(24.dp),
                                    border = if (isJoined) BorderStroke(1.dp, orangeColor) else null,
                                    colors = ButtonDefaults.buttonColors(
                                        backgroundColor = if (isJoined) Color.White else orangeColor,
                                        contentColor = if (isJoined) orangeColor else Color.White
                                    )
                                ) {
                                    Text(
                                        text = if (isJoined) "Unido al evento" else "Unirme",
                                        fontSize = 16.sp
                                    )
                                }
                            }

                        }
                    }


                }
            }
        )
    }
}