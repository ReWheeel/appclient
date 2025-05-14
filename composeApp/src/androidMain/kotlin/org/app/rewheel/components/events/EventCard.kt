package org.app.rewheel.components.events

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.madero_background
import org.app.rewheel.models.Event
import org.app.rewheel.screens.events.EventItem
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource


/**
 * Componente reutilizable de tarjeta de evento
 * Este componente puede ser utilizado de forma independiente
 * en cualquier parte de tu aplicación.
 */

@OptIn(ExperimentalResourceApi::class)
@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.Companion
            .fillMaxWidth()
            .height(120.dp)
            .clickable(onClick = onClick),
        elevation = 4.dp,
        shape = RoundedCornerShape(12.dp)
    ) {
        Box {
            // Imagen de fondo
            Image(
                painter = painterResource(Res.drawable.madero_background), // Usa un recurso directo
                contentDescription = event.name,
                modifier = Modifier.Companion.fillMaxSize(),
                contentScale = ContentScale.Companion.Crop
            )

            // Gradiente oscuro sobre la imagen
            Box(
                modifier = Modifier.Companion
                    .fillMaxSize()
                    .background(
                        Color.Black.copy(alpha = 0.4f)
                    )
            )

            // Contenido de la tarjeta
            Column(
                modifier = Modifier.Companion
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Título del evento
                Text(
                    text = event.name,
                    color = Color(0xFFFF8D4E), // Color naranja como en tu RegisterScreen
                    fontWeight = FontWeight.Companion.Bold,
                    fontSize = 18.sp
                )

                Row(
                    modifier = Modifier.Companion.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Companion.Bottom
                ) {
                    // Ubicación y fecha
                    Column {
                        Row(
                            verticalAlignment = Alignment.Companion.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Ubicación",
                                tint = Color.Companion.White,
                                modifier = Modifier.Companion.size(16.dp)
                            )
                            Text(
                                text = event.location,
                                color = Color.Companion.White,
                                fontSize = 14.sp
                            )
                        }

                        Spacer(modifier = Modifier.Companion.height(4.dp))

                        Row(
                            verticalAlignment = Alignment.Companion.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = "Fecha",
                                tint = Color.Companion.White,
                                modifier = Modifier.Companion.size(16.dp)
                            )
                            Text(
                                text = event.star_date,
                                color = Color.Companion.White,
                                fontSize = 14.sp
                            )
                        }
                    }

                    // Puntos
                    Column(
                        horizontalAlignment = Alignment.Companion.End
                    ) {
                        Text(
                            text = "Pts.",
                            color = Color.Companion.White,
                            fontSize = 12.sp
                        )
                        Text(
                            text = event.points.toString(),
                            color = Color(0xFFFF8D4E), // Color naranja
                            fontWeight = FontWeight.Companion.Bold,
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }
    }
}