package org.app.rewheel

import androidx.compose.runtime.Composable
import org.app.rewheel.screens.SplashScreen
import org.app.rewheel.screens.SettingsScreen


@Composable
fun App() {
    SettingsScreen(
        onBackClick = { },
        onEditProfileClick = { /* Navegar a Edit Profile */ },
        onSecurityClick = { /* Navegar a Seguridad */ },
        onHelpSupportClick = { /* Navegar a Ayuda */ },
        onTermsConditionsClick = { /* Navegar a Términos */ },
        onLanguageClick = { /* Navegar a Lenguaje */ },
        onDarkModeToggle = { isDarkMode -> /* Cambiar tema */ },
        onLogoutClick = { /* Cerrar sesión */ }
    )
}
