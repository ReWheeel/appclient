package org.app.rewheel.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Checkbox
import androidx.compose.material.CheckboxDefaults
import androidx.compose.material.Divider
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.logo
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomButton
import org.app.rewheel.components.PasswordField
import org.jetbrains.compose.resources.painterResource
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import org.app.rewheel.components.buttons.SocialMediaRow
import org.app.rewheel.components.inputs.CustomTextField

object RegisterScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!

        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var termsAccepted by remember { mutableStateOf(false) }

        val orangeButton = Color(0xFFFF8D4E)
        val backgroundColor = Color.Companion.White

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .background(backgroundColor)
                .padding(16.dp)
        ) {
            // Back button and Logo
            Row(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.Companion.CenterVertically
            ) {
                IconButton(onClick = { navigator.pop() }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Volver"
                    )
                }

                Spacer(modifier = Modifier.Companion.weight(1f))

                Image(
                    painter = painterResource(Res.drawable.logo),
                    contentDescription = null,
                    contentScale = ContentScale.Companion.Crop,
                    modifier = Modifier.Companion.height(100.dp).padding(16.dp)
                )

                Spacer(modifier = Modifier.Companion.weight(1f))
            }

            Text("Registro", fontSize = 24.sp, fontWeight = FontWeight.Companion.Bold)
            Spacer(modifier = Modifier.Companion.height(8.dp))
            Text("Crea tu cuenta para iniciar sesión", fontSize = 16.sp, color = Color.Companion.Gray)
            Spacer(modifier = Modifier.Companion.height(24.dp))

            CustomTextField(value = name, onValueChange = { name = it }, label = "Nombre")
            Spacer(modifier = Modifier.Companion.height(16.dp))

            CustomTextField(value = email, onValueChange = { email = it }, label = "Correo Electrónico")
            Spacer(modifier = Modifier.Companion.height(16.dp))

            PasswordField(value = password, onValueChange = { password = it }, focusedBorderColor = orangeButton)
            Spacer(modifier = Modifier.Companion.height(16.dp))

            Text("Repita la contraseña", fontSize = 16.sp)
            PasswordField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                focusedBorderColor = orangeButton
            )

            Row(
                verticalAlignment = Alignment.Companion.CenterVertically,
                modifier = Modifier.Companion.padding(vertical = 8.dp)
            ) {
                Checkbox(
                    checked = termsAccepted,
                    onCheckedChange = { termsAccepted = it },
                    colors = CheckboxDefaults.colors(checkedColor = orangeButton)
                )
                Text(
                    text = "He leído los Términos y Condiciones y las Políticas de Privacidad.",
                    fontSize = 14.sp,
                    color = Color.Companion.Gray
                )
            }

            CustomButton(
                text = "Registrarse",
                onClick = {
                    // Aquí iría la lógica real de registro
                    println("Registro: $name, $email, $password")
                    navigator.replace(LoginScreen) // O navega donde necesites
                },
                backgroundColor = orangeButton,
                enabled = name.isNotBlank() && email.isNotBlank() &&
                        password.isNotBlank() && confirmPassword.isNotBlank() &&
                        password == confirmPassword && termsAccepted
            )

            Spacer(modifier = Modifier.Companion.height(16.dp))

            Row(
                modifier = Modifier.Companion.fillMaxWidth(),
                verticalAlignment = Alignment.Companion.CenterVertically
            ) {
                Divider(modifier = Modifier.Companion.weight(1f))
                Text(
                    "Registrate con:",
                    modifier = Modifier.Companion.padding(horizontal = 8.dp),
                    color = Color.Companion.Gray
                )
                Divider(modifier = Modifier.Companion.weight(1f))
            }

            Spacer(modifier = Modifier.Companion.height(16.dp))

            SocialMediaRow()
        }
    }
}