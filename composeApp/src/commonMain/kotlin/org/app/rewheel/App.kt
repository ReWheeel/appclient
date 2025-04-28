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