package org.app.rewheel

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.screens.FriendsScreen
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.LeaderboardScreen
import org.app.rewheel.screens.LoginScreen
import org.app.rewheel.screens.RegisterScreen
import org.app.rewheel.screens.SearchFriendsScreen
import org.app.rewheel.screens.SplashScreen
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase

@Composable
fun App() {
    val authService = remember {
        AuthServiceImpl(
            client = HttpClientProvider.client,
            tokenStorage = TokenStorage
        )
    }

    val authUseCase = remember { AuthUseCase(authService) }

    var currentScreen by remember { mutableStateOf("searchfriends") }
    var userEmail by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()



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
                    coroutineScope.launch{
                        println("Iniciando sesion con: " + email + " y " + password)
                        val success = authUseCase.execute(email, password)

                        if (success) {
                            val token = TokenStorage.getToken()
                            println("El token actual es: $token")
                            userEmail = email
                            currentScreen = "home"
                        } else {
                            println("Login fallido")
                        }
                    }
                },
                onRegisterClick = {
                    currentScreen = "register"
                },
                onForgotPasswordClick = {
                    println("Navegando a recuperación de contraseña")
                },
                onSocialLogin = { provider ->
                    println("Login con proveedor: $provider")
                }
            )
        }
        "register" -> {
            RegisterScreen(
                onBackClick = { currentScreen = "login" },
                onRegisterClick = {name,  email, password ->
                    coroutineScope.launch {
                        val success = authUseCase.register(email, password)
                        if (success) {
                            userEmail = email
                            currentScreen = "home"
                        } else {
                            println("Registro fallido")
                        }
                    }
                }
            )
        }
        "home" -> {
            HomeScreen(
                userEmail = userEmail,
                onLogoutClick = {
                    currentScreen = "login"
                    userEmail = ""
                }
            )
        }
        "friends" -> {
            FriendsScreen(
                onBackClick = { currentScreen = "home" },
                onButtonClick = { screenName -> currentScreen = screenName }
            )
        }
        "searchfriends" -> {
            SearchFriendsScreen(
                onBackClick = {currentScreen = "friends"}
            )
        }
        "leaderboard" -> {
            LeaderboardScreen(
                onBackClick = { currentScreen = "friends" },
            )
        }
    }
}
