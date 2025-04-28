package org.app.rewheel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.LoginScreen
import org.app.rewheel.screens.RegisterScreen
import org.app.rewheel.screens.SplashScreen
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Button
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.compose_multiplatform
import org.app.rewheel.components.buttons.ButtonRide

@Composable
fun App() {
    // Estado para controlar la navegación
    var currentScreen by remember { mutableStateOf("splash") } // Comenzamos con "splash"
    var userEmail by remember { mutableStateOf("") }

    // Mostrar la pantalla correspondiente según el estado
    when (currentScreen) {
        "splash" -> {
            SplashScreen(
                onSplashComplete = {
                    currentScreen = "login"
                }
            )
        }
        "login" -> {
            LoginScreen(
                onLoginClick = { email, password ->
                    // Implementa la lógica de inicio de sesión
                    userEmail = email
                    println("Login con: $email y $password")
                    currentScreen = "home"
                },
                onRegisterClick = {
                    // Navegar a la pantalla de registro
                    currentScreen = "register"
                },
                onForgotPasswordClick = {
                    // Lógica para recuperación de contraseña
                    println("Navegando a recuperación de contraseña")
                },
                onSocialLogin = { provider ->
                    // Lógica para inicio de sesión con redes sociales
                    println("Login con proveedor: $provider")
                }
            )
        }
        "register" -> {
            RegisterScreen(
                onBackClick = { currentScreen = "login" },
                onRegisterClick = { email, password ->
                    userEmail = email
                    currentScreen = "home"
                }
            )
        }
        "home" -> {
            HomeScreen(
                userEmail = userEmail,
                onLogoutClick = {
                    currentScreen = "login"
                    userEmail = "" // opcional: limpiar el correo
                }
            )
        }
    }
}