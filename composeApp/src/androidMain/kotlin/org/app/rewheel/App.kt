package org.app.rewheel

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.app.rewheel.screens.SplashScreen
import cafe.adriel.voyager.navigator.Navigator

@Composable
fun App() {
    Navigator(SplashScreen())
}

