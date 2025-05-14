package org.app.rewheel.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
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
import androidx.compose.material3.MaterialTheme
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
import org.app.rewheel.components.PasswordField
import org.app.rewheel.screens.auth.RegisterScreen
import org.jetbrains.compose.resources.painterResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.buttons.SocialButton
import org.app.rewheel.components.buttons.SocialMediaRow
import org.app.rewheel.components.common.ErrorDialog
import org.app.rewheel.components.common.FullScreenLoader
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.viewmodels.AuthViewModel




class  LoginScreen : Screen {
    @Composable
    override fun Content() {
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        val primaryColor =    MaterialTheme.colorScheme.primary


        val authViewModel = AuthViewModel()
        val navigator = LocalNavigator.current!!
        val coroutineScope = rememberCoroutineScope()


        var isLoading by remember { mutableStateOf(false) }
        var showErrorDialog by remember { mutableStateOf(false) }

        if (showErrorDialog) {
            ErrorDialog(message =
                "El inicio de sesion ha fallado, revise su conexion de internet e intente mas tarde" ,
                onDismiss = {
                    showErrorDialog = false
                }
            )
        }
        if (isLoading) {
            FullScreenLoader()
        }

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
                Spacer(modifier = Modifier.Companion.height(16.dp))
                TopBar(withBackButton = false)
                Spacer(modifier = Modifier.Companion.height(16.dp))
                Text(
                    text = "¡Bienvenido!",
                    fontSize = 24.sp,
                    color = Color.Companion.Black
                )
                Spacer(modifier = Modifier.Companion.height(16.dp))

                CustomTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Correo electrónico"
                )

                Spacer(modifier = Modifier.Companion.height(8.dp))

                PasswordField(
                    value = password,
                    onValueChange = { password = it },
                    focusedBorderColor = primaryColor
                )

                Spacer(modifier = Modifier.Companion.height(8.dp))

                Box(modifier = Modifier.Companion.fillMaxWidth()) {
                    TextButton(
                        onClick = {},
                        modifier = Modifier.Companion.align(Alignment.Companion.CenterEnd)
                    ) {
                        Text(
                            text = "¿Olvidaste tu contraseña?",
                            color = primaryColor // Orange color similar to the button
                        )
                    }
                }
                Spacer(modifier = Modifier.Companion.height(16.dp))
                CustomButton(
                    text = "Iniciar Sesión",
                    onClick = {
                        coroutineScope.launch {
                            isLoading = true
                            try {
                                authViewModel.login(email, password)
                                delay(4000)
                                isLoading = false
                                navigator.replace(HomeScreen())
                            }catch (e:Exception){
                                isLoading = false
                                println("Error al iniciar sesion: ${e.message}")
                                showErrorDialog = true
                            }
                        }
                    },
                    backgroundColor = primaryColor,
                    modifier = Modifier.Companion
                )

                Spacer(modifier = Modifier.Companion.height(16.dp))
                // Register link
                Row(
                    modifier = Modifier.Companion.fillMaxWidth().padding(horizontal = 32.dp),
                    verticalAlignment = Alignment.Companion.CenterVertically
                ) {
                    Text("¿No tienes cuenta?")
                    TextButton(onClick = { navigator.push(RegisterScreen()) }) {
                        Text(
                            text = "¡Regístrate gratis ahora!",
                            color = primaryColor,
                            )
                    }
                }

                Spacer(modifier = Modifier.Companion.height(16.dp))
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
                SocialMediaRow()
            }
        }
    }


}