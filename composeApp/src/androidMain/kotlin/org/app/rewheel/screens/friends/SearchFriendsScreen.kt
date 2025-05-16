package org.app.rewheel.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.models.User

import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import kotlinx.coroutines.launch

import org.app.rewheel.R
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.friends.UserCard
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.viewmodels.FriendsViewModel
import org.app.rewheel.viewmodels.HomeViewModel
import java.time.format.TextStyle

class SearchFriendsScreen(private val initialName: String) : Screen {
    @Composable
    override fun Content() {
        var searchText by remember { mutableStateOf("") }
        val friendsViewModel = remember { FriendsViewModel() }
        val scope = rememberCoroutineScope()

        var myUser by remember { mutableStateOf<User?>(null) }
        var userList by remember { mutableStateOf<List<User>>(emptyList()) }
        val loadingStates = remember { mutableStateMapOf<String, Boolean>() }

        LoadScreens(
            loadData = {
                val me = friendsViewModel.fetchUser()
                myUser = me
                userList = friendsViewModel.getUserForSearch()
                    .filter { it.uuid != me.uuid }
            },
            content = {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    TopBarCustomText(text = "Buscar amigos")

                    CustomTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        label = "Buscar por nombre o apodo",
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                    )

                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(userList) { user ->
                            val isLoading = loadingStates[user.uuid] == true

                            UserCard(
                                user = user,
                                isLoading = isLoading,
                                onClick = {
                                    scope.launch {
                                        loadingStates[user.uuid] = true
                                        friendsViewModel.addFriend(user.uuid)
                                        userList = userList.filterNot { it.uuid == user.uuid }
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



