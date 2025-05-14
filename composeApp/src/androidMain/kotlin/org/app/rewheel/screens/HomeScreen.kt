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
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.delay
import org.app.rewheel.components.CustomButtonWithIcon
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.R
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.buttons.ButtonLogout
import org.app.rewheel.components.common.FullScreenLoader
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.viewmodels.HomeViewModel


class HomeScreen : Screen {
    @Composable
    override fun Content() {
        val homeViewModel = remember { HomeViewModel() }
        var isLoading by remember { mutableStateOf(true) }
        val navigator = LocalNavigator.current!!
        val user by remember { homeViewModel.user }

        LaunchedEffect(Unit) {
            try {
                homeViewModel.fetchUser()
            } finally {
                delay(2000)
                isLoading = false
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            if (isLoading) {
                FullScreenLoader()
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    TopBar(withBackButton = false)
                    ButtonLogout()

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Add debug print
                        println("Current user in UI: $user")

                        if (user != null) {
                            Text(
                                text = "¡Bienvenido, ${user?.nickname} !👋",
                                style = MaterialTheme.typography.h5
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        CustomButtonWithIcon(
                            text = "Tienda de cupones",
                            drawableResId = R.drawable.cupon,
                            onClick = { navigator.push(CouponStoreScreen) },
                            backgroundColor = Color(0xFFFF8C42),
                            modifier = Modifier.padding(horizontal = 32.dp),
                            textColor = Color.White
                        )
                    }
                }
            }
        }
    }
}