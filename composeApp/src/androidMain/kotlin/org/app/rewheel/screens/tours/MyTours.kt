package org.app.rewheel.screens.tours

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.components.bars.NavBar
import org.app.rewheel.components.bars.NavTab
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.maps.RouteItem
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Route
import org.app.rewheel.state.LoadScreenModel

class MyToursScreenModel : LoadScreenModel<List<Route>>() {
    override suspend fun fetch() = AppContainer.routes.getMine(AppContainer.users.me().uuid)
}

class MyTours : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { MyToursScreenModel() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar()
            Text("Mis rutas", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(16.dp))
            StateContent(model, modifier = Modifier.weight(1f)) { routes ->
                if (routes.isEmpty()) {
                    EmptyMessage("Aún no tienes rutas", "Toca la bicicleta para iniciar tu primer recorrido.")
                }
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(routes, key = { it.uuid }) { route ->
                        RouteItem(route, onClick = { navigator.push(TourDetails(route.uuid)) })
                    }
                }
            }
            NavBar(NavTab.TOURS)
        }
    }
}
