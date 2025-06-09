package org.app.rewheel.screens.friends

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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.bars.NavBar
import org.app.rewheel.components.bars.NavTab
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.ConfirmDialog
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.friends.FriendRow
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.User
import org.app.rewheel.state.LoadScreenModel

data class FriendsData(val me: User, val friends: List<User>, val requests: List<User>)

class FriendsScreenModel : LoadScreenModel<FriendsData>() {

    override suspend fun fetch(): FriendsData {
        val me = AppContainer.users.me()
        return FriendsData(me, AppContainer.friends.getFriends(me.uuid), AppContainer.friends.getRequests(me.uuid))
    }

    fun accept(data: FriendsData, friend: User) = launchAction {
        AppContainer.friends.accept(data.me.uuid, friend.uuid)
        updateData { it.copy(friends = it.friends + friend, requests = it.requests - friend) }
    }

    fun reject(data: FriendsData, friend: User) = launchAction {
        AppContainer.friends.reject(data.me.uuid, friend.uuid)
        updateData { it.copy(requests = it.requests - friend) }
    }

    fun remove(data: FriendsData, friend: User) = launchAction {
        AppContainer.friends.remove(data.me.uuid, friend.uuid)
        updateData { it.copy(friends = it.friends - friend) }
    }
}

class FriendsScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { FriendsScreenModel() }
        val message by model.message.collectAsState()
        var toRemove by remember { mutableStateOf<User?>(null) }
        message?.let { MessageDialog("Algo salió mal", it, onDismiss = model::clearMessage) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar()
            StateContent(model, modifier = Modifier.weight(1f)) { data ->
                toRemove?.let { friend ->
                    ConfirmDialog(
                        title = "Eliminar amigo",
                        message = "¿Quieres eliminar a ${friend.displayName} de tus amigos?",
                        confirmText = "Eliminar",
                        onConfirm = {
                            toRemove = null
                            model.remove(data, friend)
                        },
                        onDismiss = { toRemove = null },
                    )
                }
                LazyColumn(contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp)) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            CustomButton("Nuevo amigo", { navigator.push(SearchFriendsScreen()) }, icon = R.drawable.add)
                            CustomButton(
                                "Tabla de posiciones",
                                { navigator.push(LeaderboardScreen()) },
                                icon = R.drawable.leaderboard,
                            )
                        }
                    }
                    item { ListTitle("Lista de amigos", if (data.friends.isEmpty()) "Aún no tienes amigos agregados" else "Tus amigos actuales") }
                    items(data.friends, key = { it.uuid }) { friend ->
                        FriendRow(friend, removeLabel = "Eliminar amigo", onRemove = { toRemove = friend })
                    }
                    item {
                        ListTitle(
                            "Solicitudes de amistad",
                            if (data.requests.isEmpty()) "No tienes solicitudes pendientes" else "Personas que quieren ser tus amigos",
                        )
                    }
                    items(data.requests, key = { "request-${it.uuid}" }) { friend ->
                        FriendRow(
                            friend,
                            removeLabel = "Rechazar solicitud",
                            onRemove = { model.reject(data, friend) },
                            onAccept = { model.accept(data, friend) },
                        )
                    }
                }
            }
            NavBar(NavTab.FRIENDS)
        }
    }
}

@Composable
private fun ListTitle(title: String, subtitle: String) {
    Column(modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge)
        Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
