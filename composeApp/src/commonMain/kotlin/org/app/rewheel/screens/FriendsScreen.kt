package org.app.rewheel.screens

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.unit.dp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.leaderboard
import appclient.composeapp.generated.resources.add
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.components.TopBar
import org.jetbrains.compose.resources.DrawableResource




@Composable
fun FriendsScreen(onBackClick: () -> Unit) {
    LazyColumn (){
        item {
            Row (modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
                ) {
                TopBar(onBackClick = onBackClick)
            }
            Spacer(modifier = Modifier.height(16.dp))
            CustomButtonWithIcon(
                text = "Nuevo Amigo",
                drawableResId = Res.drawable.add, // Your drawable resource
                onClick = { },
                backgroundColor = Color(0xFFFF8C42),
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .height(64.dp),
                textColor = Color.White
            )
            CustomButtonWithIcon(
                text = "Tabla de posiciones",
                drawableResId = Res.drawable.leaderboard, // Your drawable resource
                onClick = { },
                backgroundColor = Color(0xFFFF8C42),
                modifier = Modifier
                    .padding(horizontal = 32.dp),
                textColor = Color.White
            )

        }

    }
}