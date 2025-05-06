package org.app.rewheel.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import org.app.rewheel.components.CustomTextField
import org.app.rewheel.components.SearchFriendsRow
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.models.User


@Composable
fun SearchFriendsScreen(onBackClick: () -> Unit) {
    var searchText by remember { mutableStateOf("") }


    val allUsers = remember {
        listOf(
            User(
                uuid = "1",
                nickname = "juanp",
                name = "Juan Pérez",
                email = "juan@ejemplo.com",
                phone = "123456789",
                photo = null
            ),
            User(
                uuid = "2",
                nickname = "mariag",
                name = "María García",
                email = "maria@ejemplo.com",
                phone = "987654321",
                photo = null
            ),

        )
    }

    val filteredUsers = remember(searchText) {
        if (searchText.isEmpty()) {
            allUsers
        } else {
            allUsers.filter { user ->
                user.name.contains(searchText, ignoreCase = true) ||
                        user.nickname.contains(searchText, ignoreCase = true)
            }
        }
    }




    val bgGradient = Brush.linearGradient(
        0.0f to Color(0xFFFF5C02),
        500.0f to Color(0xFFF5853F),
        start = Offset.Zero,
        end = Offset.Infinite,
    )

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
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            ) {
                Column {
                    TopBarCustomText(onBackClick = onBackClick, text = "Buscar amigos")
                    Spacer(modifier = Modifier.height(16.dp))
                    CustomTextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        label = "Nombre"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }

        // Lista scrollable de amigos (esto puede ser muchas filas)
        items(filteredUsers) { user ->
            SearchFriendsRow(user = user)
        }

    }
}