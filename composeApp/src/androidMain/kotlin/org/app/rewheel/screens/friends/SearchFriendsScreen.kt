package org.app.rewheel.screens.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.common.EmptyMessage
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.friends.UserCard
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.data.AppContainer
import org.app.rewheel.models.User
import org.app.rewheel.state.LoadScreenModel

data class SearchData(val me: User, val users: List<User>)

class SearchFriendsScreenModel : LoadScreenModel<SearchData>() {

    override suspend fun fetch(): SearchData {
        val me = AppContainer.users.me()
        return SearchData(me, AppContainer.friends.getSuggestions(me.uuid).filter { it.uuid != me.uuid })
    }

    fun add(data: SearchData, user: User) = launchAction {
        AppContainer.friends.sendRequest(data.me.uuid, user.uuid)
        updateData { it.copy(users = it.users - user) }
    }
}

class SearchFriendsScreen : Screen {
    @Composable
    override fun Content() {
        val model = rememberScreenModel { SearchFriendsScreenModel() }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        var search by rememberSaveable { mutableStateOf("") }
        message?.let { MessageDialog("Algo salió mal", it, onDismiss = model::clearMessage) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Buscar amigos")
            StateContent(model) { data ->
                val users = data.users.filter {
                    it.name.orEmpty().contains(search.trim(), ignoreCase = true) ||
                        it.nickname.orEmpty().contains(search.trim(), ignoreCase = true)
                }
                Column {
                    CustomTextField(
                        search, { search = it }, "Buscar por nombre o apodo",
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                    if (users.isEmpty()) EmptyMessage("Sin resultados", "No encontramos a nadie con ese nombre.")
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        items(users, key = { it.uuid }) { user ->
                            UserCard(user, enabled = !busy, onAdd = { model.add(data, user) })
                        }
                    }
                }
            }
        }
    }
}
