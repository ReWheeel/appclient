package org.app.rewheel.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.app.rewheel.components.CustomBottomNavBar
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun HomeScreen(userEmail: String, onLogoutClick: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Hola, $userEmail 👋", style = MaterialTheme.typography.h5)

            Spacer(modifier = Modifier.height(24.dp))

            Button(onClick = onLogoutClick) { Text("Cerrar sesión") }
        }

        CustomBottomNavBar(
            selectedIndex = selectedTab,
            onItemSelected = { selectedTab = it },
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}
