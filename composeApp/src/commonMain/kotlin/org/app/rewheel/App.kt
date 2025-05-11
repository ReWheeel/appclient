package org.app.rewheel

import androidx.compose.runtime.Composable
import org.app.rewheel.screens.EditProfileScreen
import org.app.rewheel.screens.SplashScreen
import org.app.rewheel.screens.SettingsScreen


@Composable
fun App() {
    EditProfileScreen(
        onNavigateBack = {  },
        onImagePick = {
            // Aquí agregas la lógica para seleccionar una imagen
        }
    )
}
