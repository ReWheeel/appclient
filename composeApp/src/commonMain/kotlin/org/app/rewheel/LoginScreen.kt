package org.app.rewheel

import androidx.compose.foundation.Image
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import appclient.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
@Composable
fun LoginScreen(
    onLoginClick: (email: String, password: String) -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
    onSocialLogin: (provider: String) -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Placeholder for bike image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                // Here you would load your actual image
                // Para cargar la imagen real, usa:
                //Image(
                //    painter = painterResource(Res.drawable.bike_image), // Uso correcto para KMP
                //    contentDescription = "Bicicleta", // Idealmente, usa stringResource(Res.string.bike_desc)
                //    contentScale = ContentScale.Crop,
                //    modifier = Modifier.fillMaxSize()
                //)


            }

            Spacer(modifier = Modifier.height(16.dp))

            // Logo RW con icono de bicicleta
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(8.dp)
            ) {
                Text(
                    text = "RW",
                    fontSize = 32.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.width(4.dp))
                // Placeholder for bicycle icon
                Text("🚲", fontSize = 24.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "¡Bienvenido!",
                fontSize = 24.sp,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Email field
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Correo electrónico") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Password field with visibility toggle
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Contraseña") },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                trailingIcon = {
                    TextButton(
                        onClick = { passwordVisible = !passwordVisible },
                        contentPadding = PaddingValues(8.dp)
                    ) {
                        Text(
                            text = if (passwordVisible) "👁️" else "👁️‍🗨️",
                            fontSize = 18.sp
                        )
                    }
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Forgot password link
            Box(modifier = Modifier.fillMaxWidth()) {
                TextButton(
                    onClick = { onForgotPasswordClick() },
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    Text(
                        text = "¿Olvidaste tu contraseña?",
                        color = Color(0xFFFF8C42) // Orange color similar to the button
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Login button
            Button(
                onClick = { onLoginClick(email, password) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFFFF8C42)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    "Iniciar Sesión",
                    color = Color.White,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Register link
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("¿No tienes cuenta?")
                TextButton(onClick = { onRegisterClick() }) {
                    Text(
                        text = "¡Regístrate gratis ahora!",
                        color = Color(0xFFFF8C42),

                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Divider with text
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    text = "O continúa con:",
                    modifier = Modifier.padding(horizontal = 8.dp),
                    color = Color.Gray
                )
                Divider(modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Social login buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SocialLoginButton(provider = "twitter") { onSocialLogin("twitter") }
                SocialLoginButton(provider = "instagram") { onSocialLogin("instagram") }
                SocialLoginButton(provider = "facebook") { onSocialLogin("facebook") }
                SocialLoginButton(provider = "google") { onSocialLogin("google") }
            }
        }
    }
}

@Composable
fun SocialLoginButton(
    provider: String,
    onClick: () -> Unit
) {
    val iconText = when (provider) {
        "twitter" -> "𝕏"
        "instagram" -> "📸"
        "facebook" -> "f"
        "google" -> "G"
        else -> "?"
    }

    Button(
        onClick = onClick,
        modifier = Modifier.size(48.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            backgroundColor = when (provider) {
                "twitter" -> Color.Black
                "instagram" -> Color(0xFFE1306C)
                "facebook" -> Color(0xFF1877F2)
                "google" -> Color.White
                else -> Color.Gray
            }
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = iconText,
            color = if (provider == "google") Color.Black else Color.White,
            fontSize = 18.sp
        )
    }
}