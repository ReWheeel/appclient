package org.app.rewheel

import androidx.compose.runtime.Composable
import org.app.rewheel.screens.EditProfileScreen
import org.app.rewheel.screens.SplashScreen
import org.app.rewheel.screens.SettingsScreen
import org.app.rewheel.screens.SuscriptionScreen


@Composable
fun App() {
    SuscriptionScreen(onBackClicked = {
        // Acciones a realizar cuando se haga clic en el botón de retroceso
        println("Regresando...")
    })
}
