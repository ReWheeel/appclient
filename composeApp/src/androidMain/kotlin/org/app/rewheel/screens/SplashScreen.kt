package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.bike

import appclient.composeapp.generated.resources.rw
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.Navigator
import kotlinx.coroutines.delay
import org.app.rewheel.screens.auth.LoginScreen
import org.app.rewheel.storage.TokenStorage
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalResourceApi::class)
class SplashScreen : Screen {
    @Composable
    override fun Content() {
        var token: String? = null
        val navigator = LocalNavigator.current!!
        val orangeColor = Color(0xFFFF7728)

        LaunchedEffect(key1 = true) {
            try {
                token = TokenStorage.isTokenValid()
            } catch (e: Exception) {
                println("Error: ${e.message}")
            }
            delay(2000)
            if (token != null) {
                navigator.replace(HomeScreen())
            }else{
                navigator.replace(LoginScreen())
            }


        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient(
                        colorStops = arrayOf(
                            0f to Color(0xFFF5853F),
                            0.57f to Color(0xFFF97527),
                            0.69f to Color(0xFFFF6D18),
                            1f to Color(0xFFFF5C02)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Logo RW
                Image(
                    painter = painterResource(Res.drawable.rw),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.height(200.dp).width(350.dp).padding(16.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Texto en español
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "Convierte cada kilómetro",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "en una recompensa",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Normal,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(80.dp))

                // Icono del ciclista
                Image(
                    painter = painterResource(Res.drawable.bike),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.height(150.dp).width(150.dp).padding(16.dp)
                )
            }
        }
    }
}
