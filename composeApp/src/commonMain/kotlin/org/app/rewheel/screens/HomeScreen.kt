package org.app.rewheel.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.CustomBottomNavBar
import org.app.rewheel.viewmodels.AuthViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.cupon
import appclient.composeapp.generated.resources.leaderboard
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.delay
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.screens.friends.LeaderboardScreen

object ViewModelProvider {
    val authViewModel = AuthViewModel()
}


object HomeScreen : Screen {
    @Composable
    override fun Content() {
        val authViewModel = ViewModelProvider.authViewModel
        val email by authViewModel.email.collectAsState()
        LaunchedEffect(Unit) {
            delay(500)
            println("HomeScreen - email actualizado: $email")
        }
        var selectedTab by remember { mutableStateOf(0) }
        println("email: $email")
        val navigator = LocalNavigator.current!!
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
                Text(text = "Hola, ${email}👋", style = MaterialTheme.typography.h5)

                Spacer(modifier = Modifier.height(24.dp))

                Button(onClick = {}) { Text("Cerrar sesión") }

                CustomButtonWithIcon(
                    text = "Tabla de posiciones",
                    drawableResId = Res.drawable.cupon,
                    onClick = { navigator.push(CouponStoreScreen) },
                    backgroundColor = Color(0xFFFF8C42),
                    modifier = Modifier
                        .padding(horizontal = 32.dp),
                    textColor = Color.White
                )

            }

            CustomBottomNavBar(
                selectedIndex = selectedTab,
                onItemSelected = { selectedTab = it },
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}
