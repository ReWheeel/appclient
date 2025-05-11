package org.app.rewheel.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.bike_image
import appclient.composeapp.generated.resources.logo
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomButton
import org.app.rewheel.components.CustomTextField
import org.app.rewheel.components.PasswordField
import org.app.rewheel.screens.auth.RegisterScreen
import org.jetbrains.compose.resources.painterResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.viewmodels.AuthViewModel


object ViewModelProvider {
    val authViewModel = AuthViewModel()
}

object LoginScreen : Screen {
    @Composable
    override fun Content() {
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        val orangeButton = Color(0xFFFF8D4E)
        val navigator = LocalNavigator.current!!
        val authViewModel = ViewModelProvider.authViewModel
        val coroutineScope = rememberCoroutineScope()



        Box(
            modifier = Modifier.Companion
                .fillMaxWidth()
                .height(200.dp)
                .padding(bottom = 24.dp)
        ) {
            Image(
                painter = painterResource(Res.drawable.bike_image),
                contentDescription = null,
                contentScale = ContentScale.Companion.Crop,
                modifier = Modifier.Companion.fillMaxSize()
            )
        }

        Box(
            modifier = Modifier.Companion.fillMaxSize(),
            contentAlignment = Alignment.Companion.Center
        ) {
            Column(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.Companion.CenterHorizontally
            ) {
                // Placeholder for bike image


                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Logo RW con icono de bicicleta
                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = null,
                    contentScale = ContentScale.Companion.Crop,
                    modifier = Modifier.Companion.height(100.dp).padding(16.dp)
                )



                Spacer(modifier = Modifier.Companion.height(16.dp))

                Text(
                    text = "¡Bienvenido!",
                    fontSize = 24.sp,
                    color = Color.Companion.Black
                )

                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Email field
                CustomTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Correo electrónico"
                )

                Spacer(modifier = Modifier.Companion.height(8.dp))

                // Password field with visibility toggle
                PasswordField(
                    value = password,
                    onValueChange = { password = it },
                    focusedBorderColor = orangeButton
                )

                Spacer(modifier = Modifier.Companion.height(8.dp))

                // Forgot password link
                Box(modifier = Modifier.Companion.fillMaxWidth()) {
                    TextButton(
                        onClick = {},
                        modifier = Modifier.Companion.align(Alignment.Companion.CenterEnd)
                    ) {
                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            color = Color(0xFFFF8C42) // Orange color similar to the button
                        )
                    }
                }

                Spacer(modifier = Modifier.Companion.height(16.dp))

                CustomButton(
                    text = "Iniciar Sesión",
                    onClick = {
                        coroutineScope.launch {

                            val success = authViewModel.login(email, password)
                            if (success) {
                                delay(100)
                                navigator.replace(HomeScreen)
                            } else {
                                println("Login fallido")
                            }
                        }
                    },
                    backgroundColor = Color(0xFFFF8C42),
                    modifier = Modifier.Companion
                )

                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Register link
                Row(
                    modifier = Modifier.Companion.fillMaxWidth().padding(horizontal = 32.dp),
                    verticalAlignment = Alignment.Companion.CenterVertically
                ) {
                    Text("¿No tienes cuenta?")
                    TextButton(onClick = { navigator.push(RegisterScreen) }) {
                        Text(
                            text = "¡Regístrate gratis ahora!",
                            color = Color(0xFFFF8C42),

                            )
                    }
                }

                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Divider with text
                Row(
                    modifier = Modifier.Companion.fillMaxWidth(),
                    verticalAlignment = Alignment.Companion.CenterVertically
                ) {
                    Divider(modifier = Modifier.Companion.weight(1f))
                    Text(
                        text = "O continúa con:",
                        modifier = Modifier.Companion.padding(horizontal = 8.dp),
                        color = Color.Companion.Gray
                    )
                    Divider(modifier = Modifier.Companion.weight(1f))
                }

                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Social login buttons
                Row(
                    modifier = Modifier.Companion.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    SocialLoginButton(provider = "twitter") {}
                    SocialLoginButton(provider = "instagram") { }
                    SocialLoginButton(provider = "facebook") { }
                    SocialLoginButton(provider = "google") {}
                }
            }
        }
    }

    @Composable
    fun SocialLoginButton(
        provider: String,
        onClick: () -> Unit
    ) {
        val iconText = when (provider) {
            "twitter" -> "𝕏"
            "instagram" -> "📸"
            "facebook" -> "f"
            "google" -> "G"
            else -> "?"
        }

        Button(
            onClick = onClick,
            modifier = Modifier.Companion.size(48.dp),
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                backgroundColor = when (provider) {
                    "twitter" -> Color.Companion.Black
                    "instagram" -> Color(0xFFE1306C)
                    "facebook" -> Color(0xFF1877F2)
                    "google" -> Color.Companion.White
                    else -> Color.Companion.Gray

                }
            ),
            contentPadding = PaddingValues(0.dp)
        ) {
            Text(
                text = iconText,
                color = if (provider == "google") Color.Companion.Black else Color.Companion.White,
                fontSize = 18.sp
            )
        }
    }
}