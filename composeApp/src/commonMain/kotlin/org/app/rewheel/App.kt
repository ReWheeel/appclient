package org.app.rewheel

import androidx.compose.runtime.Composable
import org.app.rewheel.screens.SplashScreen
import cafe.adriel.voyager.navigator.Navigator
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.couponstore.CouponStoreScreen
import org.app.rewheel.screens.friends.FriendsScreen


//@Composable
//fun App() {
//    val authService = remember {
//        AuthServiceImpl(
//            client = HttpClientProvider.client,
//            tokenStorage = TokenStorage
//        )
//    }
//    val authUseCase = remember { AuthUseCase(authService) }
//
//    var currentScreen by remember { mutableStateOf("home") }
//    var userEmail by remember { mutableStateOf("") }
//    val coroutineScope = rememberCoroutineScope()
//
//    when (currentScreen) {
//        "splash" -> {
//            SplashScreen(
//                onSplashComplete = {
//                    currentScreen = "login"
//                }
//            )
//        }
//        "login" -> {
//            LoginScreen(
//                onLoginClick = { email, password ->
//                    coroutineScope.launch{
//                        println("Iniciando sesion con: " + email + " y " + password)
//                        val success = authUseCase.login(email, password)
//
//                        if (success) {
//                            val token = TokenStorage.getToken()
//                            println("El token actual es: $token")
//                            userEmail = email
//                            currentScreen = "home"
//                        } else {
//                            println("Login fallido")
//                        }
//                    }
//                },
//                onRegisterClick = {
//                    currentScreen = "register"
//                },
//                onForgotPasswordClick = {
//                    println("Navegando a recuperación de contraseña")
//                },
//                onSocialLogin = { provider ->
//                    println("Login con proveedor: $provider")
//                }
//            )
//        }
//        "register" -> {
//            RegisterScreen(
//                onBackClick = { currentScreen = "login" },
//                onRegisterClick = {name,  email, password ->
//                    coroutineScope.launch {
//                        val success = authUseCase.register(name, email, password)
//                        if (success) {
//                            userEmail = email
//                            currentScreen = "home"
//                        } else {
//                            println("Registro fallido")
//                        }
//                    }
//                }
//            )
//        }
//        "home" -> {
//            HomeScreen(
//                userEmail = userEmail,
//                onLogoutClick = {
//                    currentScreen = "login"
//                    userEmail = ""
//                }
//            )
//        }
//        "friends" -> {
//            FriendsScreen(
//                onBackClick = { currentScreen = "home" },
//                onButtonClick = { screenName -> currentScreen = screenName }
//            )
//        }
//        "searchfriends" -> {
//            SearchFriendsScreen(
//                onBackClick = {currentScreen = "friends"}
//            )
//        }
//        "leaderboard" -> {
//            LeaderboardScreen(
//                onBackClick = { currentScreen = "friends" },
//            )
//        }
//    }
//}

@Composable
fun App() {
    Navigator(FriendsScreen)
}
