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


@Composable
fun SearchFriendsScreen(onBackClick: () -> Unit) {
    var name by remember { mutableStateOf("") }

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
                        value = name,
                        onValueChange = { name = it },
                        label = "Nombre"
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }

        // Lista scrollable de amigos (esto puede ser muchas filas)
        items(20) { // usa tu lista de amigos reales aquí
            SearchFriendsRow() // Tu composable de cada fila
        }
    }
}