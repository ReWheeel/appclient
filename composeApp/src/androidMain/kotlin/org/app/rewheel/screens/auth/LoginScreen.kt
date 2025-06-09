package org.app.rewheel.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.app.rewheel.R
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.components.inputs.PasswordField
import org.app.rewheel.components.inputs.SocialMediaRow

class LoginScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { AuthScreenModel() }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        var email by rememberSaveable { mutableStateOf("") }
        var password by remember { mutableStateOf("") }

        message?.let { MessageDialog("No pudimos iniciar sesión", it, onDismiss = model::clearMessage) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
        ) {
            Image(
                painterResource(R.drawable.bike_image),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp),
            )
            Column(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Image(painterResource(R.drawable.logo), contentDescription = "ReWheel", modifier = Modifier.width(200.dp), contentScale = ContentScale.FillWidth)
                Text("¡Bienvenido!", style = MaterialTheme.typography.headlineSmall)
                CustomTextField(email, { email = it }, "Correo electrónico", keyboardType = KeyboardType.Email)
                PasswordField(password, { password = it })
                CustomButton(
                    text = "Iniciar sesión",
                    loading = busy,
                    enabled = email.isNotBlank() && password.isNotBlank(),
                    onClick = { model.login(email, password) },
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("¿No tienes cuenta?")
                    TextButton(onClick = { navigator.push(RegisterScreen()) }) { Text("¡Regístrate gratis!") }
                }
                SocialMediaRow("O continúa con:")
            }
        }
    }
}
