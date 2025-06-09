package org.app.rewheel.screens.events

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
import org.app.rewheel.components.events.EventCard
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Event
import org.app.rewheel.state.LoadScreenModel

class EventsScreenModel : LoadScreenModel<List<Event>>() {
    override suspend fun fetch() = AppContainer.events.getAll().sortedBy { it.start_date }
}

class EventsListScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { EventsScreenModel() }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar()
            Text("Próximos eventos", style = MaterialTheme.typography.headlineSmall, modifier = Modifier.padding(16.dp))
            StateContent(model, modifier = Modifier.weight(1f)) { events ->
                if (events.isEmpty()) {
                    EmptyMessage("No hay eventos por ahora", "Vuelve pronto, siempre hay una nueva rodada en camino.")
                }
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(events, key = { it.uuid }) { event ->
                        EventCard(event, onClick = { navigator.push(EventDetailScreen(event.uuid)) })
                    }
                }
            }
            NavBar(NavTab.EVENTS)
        }
    }
}
