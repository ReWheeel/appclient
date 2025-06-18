package org.app.rewheel

import androidx.activity.SystemBarStyle
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import cafe.adriel.voyager.navigator.Navigator
import org.app.rewheel.data.AppContainer
import org.app.rewheel.screens.HomeScreen
import org.app.rewheel.screens.SplashContent
import org.app.rewheel.screens.auth.LoginScreen
import org.app.rewheel.theme.ReWheelTheme

@Composable
fun App() {
    val token by AppContainer.session.token.collectAsState()
    val darkMode by AppContainer.session.darkMode.collectAsState()
    var showSplash by rememberSaveable { mutableStateOf(true) }
    val dark = darkMode ?: isSystemInDarkTheme()

    val activity = LocalActivity.current as? ComponentActivity
    LaunchedEffect(dark, showSplash) {
        val transparent = android.graphics.Color.TRANSPARENT
        val style = if (dark || showSplash) SystemBarStyle.dark(transparent)
        else SystemBarStyle.light(transparent, transparent)
        activity?.enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
    }

    ReWheelTheme(dark) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            if (showSplash) {
                SplashContent(onFinished = { showSplash = false })
            } else {
                // Login, logout and an expired session all rebuild the navigation from here
                val loggedIn = token != null
                key(loggedIn) {
                    Navigator(if (loggedIn) HomeScreen() else LoginScreen()) { navigator ->
                        AnimatedContent(
                            targetState = navigator.lastItem,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "screen",
                        ) { screen ->
                            navigator.saveableState("screen", screen) { screen.Content() }
                        }
                    }
                }
            }
        }
    }
}
