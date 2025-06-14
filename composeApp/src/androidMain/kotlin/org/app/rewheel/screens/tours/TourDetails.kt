package org.app.rewheel.screens.tours

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Route
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.utils.formatKm
import org.app.rewheel.utils.formatMinutes

class TourDetailsScreenModel(private val uuid: String) : LoadScreenModel<Route>() {
    override suspend fun fetch() = AppContainer.routes.get(uuid)
}

class TourDetails(private val uuid: String) : Screen {

    override val key: ScreenKey = "tour-$uuid"

    @Composable
    override fun Content() {
        val model = rememberScreenModel { TourDetailsScreenModel(uuid) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Detalles de la ruta")
            StateContent(model) { route ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .navigationBarsPadding()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                ) {
                    val start = route.geo_points.firstOrNull()
                    if (start == null) {
                        EmptyMessage("Sin mapa", "Este recorrido no tiene puntos guardados.", Modifier.weight(1f))
                    } else {
                        MapComponent(
                            center = start,
                            path = route.geo_points,
                            fitPath = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .clip(MaterialTheme.shapes.large),
                        )
                    }
                    Text(route.name, style = MaterialTheme.typography.headlineSmall)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Stat(formatKm(route.distance_kilometers), "Distancia", Modifier.weight(1f))
                        Stat(formatMinutes(route.duration_minutes), "Tiempo", Modifier.weight(1f))
                        Stat("+${route.points}", "Puntos", Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun Stat(value: String, label: String, modifier: Modifier = Modifier) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer,
        modifier = modifier,
    ) {
        Column(modifier = Modifier.padding(vertical = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleMedium)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}
