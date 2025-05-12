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
import androidx.compose.material.OutlinedButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.DateRange
//import androidx.compose.material3.*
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
import appclient.composeapp.generated.resources.logo
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.jetbrains.compose.resources.ExperimentalResourceApi
//import org.jetbrains.compose.resources.Res
import org.jetbrains.compose.resources.painterResource
import appclient.composeapp.generated.resources.madero_background
import appclient.composeapp.generated.resources.person

data class EventDetailScreen(val eventId: String) : Screen {
    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Content() {
        var isJoined by remember { mutableStateOf(false) }
        val navigator = LocalNavigator.current!!
        val orangeColor = Color(0xFFFF8D4E)
        val backgroundColor = Color.White

        // En una aplicación real, buscarías el evento por ID desde tu repositorio o ViewModel
        // Aquí simulamos datos estáticos para el evento seleccionado
        val event = EventItem(
            id = eventId,
            title = "Carrera de bicicletas",
            location = "Avenida Madero",
            date = "01 de Marzo del 2025, 10:00 pm",
            points = 19000,
            imageResId = Res.drawable.madero_background // Usa tu imagen real
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
        ) {
            // Header con título y botón de regreso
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

            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color(0xFFF5F5F5))
            ) {
                // Imagen del evento
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                ) {
                    Image(
                        painter = painterResource(event.imageResId),
                        contentDescription = "Imagen del evento",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                // Información del evento
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    // Título del evento
                    Text(
                        text = event.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = orangeColor
                    )

                    // Información de ubicación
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
                            text = event.location,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }

                    // Información de fecha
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
                            text = event.date,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }

                    // Participantes
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        // Avatares de participantes (círculos superpuestos)
                        Row {
                            for (i in 0 until 3) {
                                Box(
                                    modifier = Modifier
                                        .offset(x = (i * (-16)).dp)
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(Color.Gray)
                                        .zIndex(3f - i)
                                ) {
                                    // En una app real, aquí cargarías las imágenes de perfil
                                    Image(
                                        painter = painterResource(Res.drawable.person), // Asegúrate de tener esta imagen
                                        contentDescription = "Participante ${i+1}",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                            }
                        }

                        Text(
                            text = "10 participantes",
                            fontSize = 14.sp,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }

                    // Encabezado de Descripción
                    Text(
                        text = "Descripcion",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 16.dp)
                    )

                    // Texto descriptivo
                    Text(
                        text = "¡Vive la emoción de pedalear bajo las estrellas y únete al " +
                                "evento ciclista más esperado del mes! 🚴‍♂️ ¡Revívete! te invita a " +
                                "una rodada nocturna donde podrás recorrer la ciudad junto a otros " +
                                "apasionados del ciclismo, acumular puntos extra en la app y disfrutar " +
                                "de una experiencia cargada de energía, compañerismo y sorpresas.",
                        fontSize = 14.sp,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    // Encabezado de Ubicación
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
                            text = "${event.points} pts",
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
}