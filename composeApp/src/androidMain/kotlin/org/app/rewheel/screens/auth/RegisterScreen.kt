package org.app.rewheel.screens.auth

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
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import org.app.rewheel.components.CustomButton
import org.app.rewheel.components.PasswordField
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.components.TopBar
import org.app.rewheel.components.buttons.SocialMediaRow
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.components.common.ErrorDialog
import org.app.rewheel.components.common.FullScreenLoader
import org.app.rewheel.models.auth.RegisterUser
import org.app.rewheel.viewmodels.AuthViewModel


class RegisterScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.current!!
        val authViewModel = AuthViewModel()

        var name by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }
        var confirmPassword by remember { mutableStateOf("") }
        var termsAccepted by remember { mutableStateOf(false) }
        var isLoading by remember { mutableStateOf(false) }

        var showErrorDialog by remember { mutableStateOf(false) }

        if (showErrorDialog) {
            ErrorDialog(message =
                "El registro ha fallado, revise su conexion de internet e intente mas tarde" ,
                onDismiss = {
                    showErrorDialog = false
                }
            )
        }

        val coroutineScope = rememberCoroutineScope()

        val orangeButton = Color(0xFFFF8D4E)
        val backgroundColor = Color.White

        if (isLoading) {
            FullScreenLoader(color = orangeButton)
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(16.dp)
        ) {
            TopBar()

            Text("Registro", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Crea tu cuenta para iniciar sesión", fontSize = 16.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(24.dp))

            CustomTextField(value = name, onValueChange = { name = it }, label = "Nombre")
            Spacer(modifier = Modifier.height(16.dp))

            CustomTextField(value = email, onValueChange = { email = it }, label = "Correo Electrónico")
            Spacer(modifier = Modifier.height(16.dp))

            PasswordField(value = password, onValueChange = { password = it }, focusedBorderColor = orangeButton)
            Spacer(modifier = Modifier.height(16.dp))

            Text("Repita la contraseña", fontSize = 16.sp)
            PasswordField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                focusedBorderColor = orangeButton
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Checkbox(
                    checked = termsAccepted,
                    onCheckedChange = { termsAccepted = it },
                    colors = CheckboxDefaults.colors(checkedColor = orangeButton)
                )
                Text(
                    text = "He leído los Términos y Condiciones y las Políticas de Privacidad.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            CustomButton(
                text = "Registrarse",
                onClick = {
                    coroutineScope.launch {
                        isLoading = true
                        try {
                            val user = RegisterUser(
                                name = name,
                                email = email,
                                password = password
                            )
                            val success = authViewModel.register(user)
                            delay(4000)
                            isLoading = false
                            if (success) {
                                navigator.replace(LoginScreen())
                            } else {
                                println("Registro fallido")
                            }
                        } catch (e: Exception) {
                            isLoading = false
                            println("Error al registrar: ${e.message}")
                            showErrorDialog = true
                        }
                    }
                },
                backgroundColor = orangeButton,
                enabled = name.isNotBlank() && email.isNotBlank() &&
                        password.isNotBlank() && confirmPassword.isNotBlank() &&
                        password == confirmPassword && termsAccepted
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    "Registrate con:",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = Color.Gray
                )
                Divider(modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            SocialMediaRow()
        }
    }

}