package org.app.rewheel.screens.events

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.logo
import appclient.composeapp.generated.resources.madero_background
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomBottomNavBar
import org.app.rewheel.screens.HomeScreen
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource


// Modelo de datos para un evento
data class EventItem(
    val id: String,
    val title: String,
    val location: String,
    val date: String,
    val points: Int,
    val imageResId: DrawableResource
)

object EventListScreen : Screen {
    @OptIn(ExperimentalResourceApi::class)
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!
        var selectedTab by remember { mutableStateOf(0) }
        // Color naranja similar al que usas en RegisterScreen
        val orangeColor = Color(0xFFFF8D4E)
        val backgroundColor = Color.Companion.White

        // Datos de ejemplo para eventos (en una app real, esto vendría de un ViewModel)
        val events = listOf(
            EventItem(
                id = "1",
                title = "Recorrido Av. Madero",
                location = "Avenida Madero",
                date = "01 de Marzo 2025",
                points = 18000,
                imageResId = Res.drawable.madero_background
            ),
            EventItem(
                id = "2",
                title = "Recorrido Av. Madero",
                location = "Avenida Madero",
                date = "01 de Marzo 2025",
                points = 18000,
                imageResId = Res.drawable.madero_background
            ),
            EventItem(
                id = "3",
                title = "Recorrido Lago",
                location = "Parque del Lago",
                date = "15 de Marzo 2025",
                points = 20000,
                imageResId = Res.drawable.madero_background
            )
        )

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .background(backgroundColor)
        ) {
            // Header con logo y botón de regreso
            Row(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.Companion.CenterVertically
            ) {
                IconButton(onClick = { navigator.pop() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver"
                    )
                }

                Spacer(modifier = Modifier.Companion.weight(1f))

                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = null,
                    contentScale = ContentScale.Companion.Crop,
                    modifier = Modifier.Companion.height(100.dp).padding(16.dp)
                )

                Spacer(modifier = Modifier.Companion.weight(1f))
            }

            // Título de la sección
            Text(
                text = "Próximos eventos:",
                fontWeight = FontWeight.Companion.Bold,
                fontSize = 22.sp,
                modifier = Modifier.Companion.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            // Lista de eventos
            LazyColumn(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(events) { event ->
                    EventCard(
                        event = event,
                        onClick = {
                            // Aquí podrías navegar a una pantalla de detalles del evento
                            println("Evento seleccionado: ${event.title}")
                            navigator.push(EventDetailScreen(event.id))
                            // Ejemplo: navigator.push(EventDetailScreen(event.id))
                        }
                    )
                }
            }

            // Espacio para la navbar (que ya tienes implementada)
            Spacer(modifier = Modifier.Companion.height(56.dp))
            CustomBottomNavBar(
                selectedIndex = selectedTab,
                onItemSelected = { selectedTab = it },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun EventCard(
    event: EventItem,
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
                contentDescription = event.title,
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
                    text = event.title,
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
                                text = event.date,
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