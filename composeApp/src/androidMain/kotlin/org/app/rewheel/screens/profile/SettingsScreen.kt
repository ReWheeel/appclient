package org.app.rewheel.screens.profile

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.settings.SettingsItem
import org.app.rewheel.components.settings.SettingsSection
import org.app.rewheel.data.AppContainer
import org.app.rewheel.screens.couponstore.MyRewards
import org.app.rewheel.screens.suscription.SuscriptionScreen

private data class Info(val title: String, val text: String)

private val help = Info(
    "Ayuda y soporte técnico",
    "Si el mapa no te ubica, revisa que el GPS esté activo y que ReWheel tenga permiso de ubicación.",
)
private val terms = Info(
    "Términos y condiciones",
    "ReWheel es un proyecto escolar de demostración. Los negocios, cupones y suscripciones no son reales. " +
        "Tu ubicación solo se registra mientras haces un recorrido.",
)

class SettingsScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val darkMode by AppContainer.session.darkMode.collectAsState()
        val isDark = darkMode ?: isSystemInDarkTheme()
        var info by remember { mutableStateOf<Info?>(null) }
        info?.let { MessageDialog(it.title, it.text, onDismiss = { info = null }) }

        Column(modifier = Modifier.fillMaxSize()) {
            TopBar(title = "Ajustes")
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
            ) {
                SettingsSection("Cuenta") {
                    SettingsItem(R.drawable.profile, "Editar perfil", onClick = { navigator.push(EditProfileScreen()) })
                    SettingsItem(R.drawable.coupons, "Mis cupones", onClick = { navigator.push(MyRewards()) })
                    SettingsItem(R.drawable.subscription, "Suscripción", onClick = { navigator.push(SuscriptionScreen()) })
                }
                SettingsSection("Soporte") {
                    SettingsItem(R.drawable.help, help.title, onClick = { info = help })
                    SettingsItem(R.drawable.terms, terms.title, onClick = { info = terms })
                }
                SettingsSection("Sistema") {
                    SettingsItem(R.drawable.language, "Idioma", subtitle = "Español")
                    SettingsItem(R.drawable.security, "Modo oscuro", onClick = { AppContainer.session.setDarkMode(!isDark) }) {
                        Switch(checked = isDark, onCheckedChange = null)
                    }
                }
                CustomButton("Cerrar sesión", onClick = AppContainer.auth::logout)
            }
        }
    }
}
