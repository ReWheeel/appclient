package org.app.rewheel.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.components.inputs.PasswordField
import org.app.rewheel.components.inputs.SocialMediaRow

const val MIN_PASSWORD_LENGTH = 8

class RegisterScreen : Screen {
    @Composable
    override fun Content() {
        val model = rememberScreenModel { AuthScreenModel() }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        var name by rememberSaveable { mutableStateOf("") }
        var email by rememberSaveable { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmation by remember { mutableStateOf("") }
        var termsAccepted by rememberSaveable { mutableStateOf(false) }

        val shortPassword = password.isNotEmpty() && password.length < MIN_PASSWORD_LENGTH
        val differentPassword = confirmation.isNotEmpty() && confirmation != password

        message?.let { MessageDialog("No pudimos crear tu cuenta", it, onDismiss = model::clearMessage) }

        Column(modifier = Modifier.fillMaxSize().imePadding()) {
            TopBar()
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .navigationBarsPadding()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Registro", style = MaterialTheme.typography.headlineSmall)
                Text("Crea tu cuenta y empieza a sumar puntos", color = MaterialTheme.colorScheme.onSurfaceVariant)
                CustomTextField(name, { name = it }, "Nombre")
                CustomTextField(email, { email = it }, "Correo electrónico", keyboardType = KeyboardType.Email)
                PasswordField(
                    password, { password = it },
                    error = if (shortPassword) "Usa al menos $MIN_PASSWORD_LENGTH caracteres" else null,
                )
                PasswordField(
                    confirmation, { confirmation = it },
                    label = "Repite la contraseña",
                    error = if (differentPassword) "Las contraseñas no coinciden" else null,
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier
                        .toggleable(termsAccepted, role = Role.Checkbox, onValueChange = { termsAccepted = it })
                        .padding(vertical = 8.dp),
                ) {
                    Checkbox(checked = termsAccepted, onCheckedChange = null)
                    Text(
                        "He leído los Términos y Condiciones y las Políticas de Privacidad.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                CustomButton(
                    text = "Registrarse",
                    loading = busy,
                    enabled = name.isNotBlank() && email.isNotBlank() && password.length >= MIN_PASSWORD_LENGTH &&
                        password == confirmation && termsAccepted,
                    onClick = { model.register(name, email, password) },
                )
                SocialMediaRow("Regístrate con:")
            }
        }
    }
}
