package org.app.rewheel.screens.events

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.NetworkImage
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.events.IconText
import org.app.rewheel.components.events.RowParticipants
import org.app.rewheel.components.maps.MapComponent
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.Event
import org.app.rewheel.models.User
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.utils.formatEventDate
import org.app.rewheel.utils.formatPoints

data class EventDetails(val event: Event, val participants: List<User>, val me: User) {
    val joined: Boolean get() = participants.any { it.uuid == me.uuid }
}

class EventDetailsScreenModel(private val uuid: String) : LoadScreenModel<EventDetails>() {

    override suspend fun fetch() = EventDetails(
        event = AppContainer.events.get(uuid),
        participants = AppContainer.events.getParticipants(uuid),
        me = AppContainer.users.me(),
    )

    fun toggle(joined: Boolean) = launchAction {
        if (joined) AppContainer.events.leave(uuid) else AppContainer.events.join(uuid)
        val participants = AppContainer.events.getParticipants(uuid)
        updateData { it.copy(participants = participants) }
    }
}

class EventDetailScreen(private val eventId: String) : Screen {

    override val key: ScreenKey = "event-$eventId"

    @Composable
    override fun Content() {
        val model = rememberScreenModel { EventDetailsScreenModel(eventId) }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        message?.let { MessageDialog("Algo salió mal", it, onDismiss = model::clearMessage) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Detalles del evento")
            StateContent(model) { details ->
                Column(modifier = Modifier.fillMaxSize()) {
                    EventInfo(details, modifier = Modifier.weight(1f))
                    JoinBar(details, busy, onClick = { model.toggle(details.joined) })
                }
            }
        }
    }
}

@Composable
private fun EventInfo(details: EventDetails, modifier: Modifier = Modifier) {
    val event = details.event
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        NetworkImage(
            event.image_url,
            modifier = Modifier
                .fillMaxWidth()
                .height(208.dp)
                .clip(MaterialTheme.shapes.large),
        )
        Text(event.name, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary)
        val textColor = MaterialTheme.colorScheme.onSurface
        val iconColor = MaterialTheme.colorScheme.primary
        IconText(Icons.Default.LocationOn, event.place_name ?: "Ubicación por confirmar", textColor, iconColor)
        IconText(Icons.Default.DateRange, formatEventDate(event.start_date), textColor, iconColor)
        RowParticipants(details.participants)

        Section("Descripción") { Text(event.description.orEmpty()) }
        event.path.firstOrNull()?.let { start ->
            Section("Ubicación") {
                MapComponent(
                    center = start,
                    path = event.path,
                    fitPath = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(MaterialTheme.shapes.small),
                )
            }
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun JoinBar(details: EventDetails, busy: Boolean, onClick: () -> Unit) {
    Surface(shadowElevation = 12.dp, color = MaterialTheme.colorScheme.surfaceContainerLow) {
        Row(
            modifier = Modifier
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                "${formatPoints(details.event.points)} pts",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            val buttonModifier = Modifier.width(160.dp).height(48.dp)
            if (details.joined) {
                OutlinedButton(
                    onClick = onClick,
                    enabled = !busy,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                    modifier = buttonModifier,
                ) { Text("Salir del evento") }
            } else {
                Button(onClick = onClick, enabled = !busy, modifier = buttonModifier) { Text("Unirme") }
            }
        }
    }
}
