package org.app.rewheel.screens.friends

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import kotlinx.coroutines.launch
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.friends.UserCard
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.models.User
import org.app.rewheel.viewmodels.FriendsViewModel

class SearchFriendsScreen(private val initialName: String) : Screen {
    @Composable
    override fun Content() {
        var searchText by remember { mutableStateOf("") }
        val friendsViewModel = remember { FriendsViewModel() }
        val scope = rememberCoroutineScope()

        var myUser by remember { mutableStateOf<User?>(null) }
        var userList by remember { mutableStateOf<List<User>>(emptyList()) }
        val loadingStates = remember { mutableStateMapOf<String, Boolean>() }

        val filteredUsers =
                remember(searchText, userList) {
                    if (searchText.isBlank()) {
                        userList
                    } else {
                        userList.filter { user ->
                            user?.name?.contains(searchText, ignoreCase = true) == true ||
                                    user.nickname?.contains(searchText, ignoreCase = true) == true
                        }
                    }
                }

        LoadScreens(
                loadData = {
                    val me = friendsViewModel.fetchUser()
                    myUser = me
                    userList = friendsViewModel.getUserForSearch().filter { it.uuid != me.uuid }
                },
                content = {
                    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        TopBarCustomText(text = "Buscar amigos")

                        CustomTextField(
                                value = searchText,
                                onValueChange = { searchText = it },
                                label = "Buscar por nombre o apodo",
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                        )

                        LazyColumn(modifier = Modifier.fillMaxSize()) {
                            items(filteredUsers) { user ->
                                val isLoading = loadingStates[user.uuid] == true

                                UserCard(
                                        user = user,
                                        isLoading = isLoading,
                                        onClick = {
                                            scope.launch {
                                                loadingStates[user.uuid] = true
                                                friendsViewModel.addFriend(user.uuid)
                                                userList =
                                                        userList.filterNot { it.uuid == user.uuid }
                                                loadingStates.remove(user.uuid)
                                            }
                                        }
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                            }
                        }
                    }
                }
        )
    }
}
