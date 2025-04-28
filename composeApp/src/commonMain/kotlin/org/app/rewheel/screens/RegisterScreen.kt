package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import appclient.composeapp.generated.resources.logo
import org.jetbrains.compose.resources.painterResource
import org.app.rewheel.components.CustomTextField
import org.app.rewheel.components.PasswordField
import org.app.rewheel.components.CustomButton

@Composable
fun RegisterScreen(onBackClick: () -> Unit, onRegisterClick: (email: String, password: String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var termsAccepted by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val orangeButton = Color(0xFFFF8D4E)
    val backgroundColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        // Back button and Logo
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { onBackClick() }) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Volver"
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Image(
                painter = painterResource(Res.drawable.logo),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.height(100.dp).padding(16.dp)
            )

            Spacer(modifier = Modifier.weight(1f))
        }

        // Registration title and description
        Text(
            text = "Registro",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Text(
            text = "Crea tu cuenta para iniciar sesión",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        //nombre
        CustomTextField(
            value = name,
            onValueChange = { name = it },
            label = "Nombre"
        )
        Spacer(modifier = Modifier.height(16.dp))
        //email
        CustomTextField(
            value = email,
            onValueChange = { email = it },
            label = "Correo Electronico"
        )
        Spacer(modifier = Modifier.height(16.dp))
        //password
        PasswordField(
            value = password,
            onValueChange = { password = it },
            focusedBorderColor = orangeButton
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Repita la contraseña",
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        PasswordField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            focusedBorderColor = orangeButton
        )

        // Terms and conditions checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Checkbox(
                checked = termsAccepted,
                onCheckedChange = { termsAccepted = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = orangeButton
                )
            )

            Text(
                text = "He leído los Términos y Condiciones y las Políticas de Privacidad.",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        // Register button
        CustomButton(
            text = "Registrarse",
            onClick = {
                // Aquí iría la lógica de registro cuando se integre el ViewModel
                onRegisterClick(email, password)
                println("Registro: $name, $email, $password")
            },
            backgroundColor = orangeButton,
            enabled = name.isNotBlank() && email.isNotBlank() &&
                    password.isNotBlank() && confirmPassword.isNotBlank() &&
                    password == confirmPassword && termsAccepted
        )

        // Social login options
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Divider(modifier = Modifier.weight(1f))
            Text(
                text = "Registrate con:",
                modifier = Modifier.padding(horizontal = 8.dp),
                color = Color.Gray
            )
            Divider(modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Social media icons
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            SocialIcon("X")
            SocialIcon("Instagram")
            SocialIcon("Facebook")
            SocialIcon("Google")
        }
    }
}

@Composable
fun SocialIcon(platform: String) {
    IconButton(
        onClick = { println("Clic en $platform") },
        modifier = Modifier
            .size(48.dp)
            .background(Color.LightGray, RoundedCornerShape(24.dp))
    ) {
        Text(text = platform.first().toString(), fontSize = 16.sp)
    }
}

