package org.app.rewheel.screens.friends

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.SearchFriendsRow
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.models.User


class SearchFriendsScreen(private val initialName: String) : Screen {
    @Composable
    override fun Content() {
        var name by remember { mutableStateOf(initialName) }


        var searchText by remember { mutableStateOf("") }


        val allUsers: List<User> = remember {
            listOf(
                User(
                    uuid = "1",
                    nickname = "juanp",
                    name = "Juan Pérez",
                    email = "juan@ejemplo.com",
                    phone = "123456789",
                    points = null,
                    photo = "https://example.com/juan.jpg"
                ),
                User(
                    uuid = "2",
                    nickname = "mariag",
                    name = "María García",
                    email = "maria@ejemplo.com",
                    phone = "987654321",
                    points = null,
                    photo = "https://example.com/maria.jpg"
                ),
            )
        }

        val filteredUsers: List<User> = remember(searchText) {
            if (searchText.isEmpty()) {
                allUsers
            } else {
                allUsers.filter { user ->
                    user.name?.contains(searchText, ignoreCase = true) == true ||
                            user.nickname?.contains(searchText, ignoreCase = true) == true
                }
            }
        }



        val navigator = LocalNavigator.current!!
        val bgGradient = Brush.linearGradient(
            0.0f to Color(0xFFFF5C02),
            500.0f to Color(0xFFF5853F),
            start = Offset.Zero,
            end = Offset.Infinite,
        )

        Text(text = name)
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            item {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(bgGradient)
                ) {
                    Column {
                        TopBarCustomText(text = "Buscar amigos")
                        Spacer(modifier = Modifier.height(16.dp))
                        CustomTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            label = "Nombre",
                            modifier = Modifier.padding(horizontal = 32.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }

            items(filteredUsers.size) { index ->
                val user = filteredUsers[index]
                SearchFriendsRow(user = user)
            }
        }
    }
}