package org.app.rewheel.screens.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class EditProfileScreen(onImagePick: () -> Unit) : Screen {
    @Composable
    override fun Content() {

        var nombre by remember { mutableStateOf("Oliver Mondragon Reyes") }
        var correo by remember { mutableStateOf("oliver@mail.com") }
        var sobrenombre by remember { mutableStateOf("ItsDragon99") }
        var telefono by remember { mutableStateOf("+ 52 1234567890") }
        var contrasena by remember { mutableStateOf("***********") }

        val orangeColor = Color(0xFFFF7F50)
        val scrollState = rememberScrollState()

        Column(
            modifier = Modifier.Companion
                .fillMaxSize()
                .background(Color.Companion.White)
        ) {
            // Top bar
            Row(
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.Companion.CenterVertically
            ) {
                IconButton(
                    onClick = {},
                    modifier = Modifier.Companion.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Regresar",
                        tint = Color.Companion.Black
                    )
                }

                Spacer(modifier = Modifier.Companion.weight(1f))

                Text(
                    text = "Editar perfil",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Companion.Medium
                )

                Spacer(modifier = Modifier.Companion.weight(1f))

                Spacer(modifier = Modifier.Companion.size(40.dp))
            }

            // Content
            Column(
                modifier = Modifier.Companion
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.Companion.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.Companion.height(16.dp))

                // Container
                Box(
                    modifier = Modifier.Companion
                        .size(120.dp)
                        .wrapContentSize(Alignment.Companion.Center)
                ) {
                    // Default profile pic
                    Image(
                        painter = painterResource(id = R.drawable.default_user),
                        contentDescription = "Ícono cámara",
                        modifier = Modifier.Companion
                            .size(120.dp)
                            .clip(CircleShape)
                            .border(2.dp, orangeColor, CircleShape)
                    )

                    // Camera Icon
                    Box(
                        modifier = Modifier.Companion
                            .size(36.dp)
                            .align(Alignment.Companion.BottomEnd)
                            .offset(x = 4.dp, y = 8.dp)
                            .clip(CircleShape)
                            .background(Color.Companion.White)
                            .clickable(onClick = {})
                            .zIndex(1f),
                        contentAlignment = Alignment.Companion.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.camera),
                            contentDescription = "Ícono cámara",
                            contentScale = ContentScale.Companion.Crop,
                            modifier = Modifier.Companion.fillMaxSize()
                        )
                    }
                }

                Spacer(modifier = Modifier.Companion.height(24.dp))

                // Inputs
                FormField(label = "Nombre", value = nombre, onValueChange = { nombre = it })
                FormField(
                    label = "Correo eletronico", value = correo, onValueChange = { correo = it },
                    keyboardType = KeyboardType.Companion.Email
                )
                FormField(label = "Sobrenombre", value = sobrenombre, onValueChange = { sobrenombre = it })
                FormField(
                    label = "Teléfono", value = telefono, onValueChange = { telefono = it },
                    keyboardType = KeyboardType.Companion.Phone
                )
                FormField(
                    label = "Contraseña",
                    value = contrasena,
                    onValueChange = { contrasena = it },
                    isPassword = true
                )

                Spacer(modifier = Modifier.Companion.height(24.dp))

                // Save Btn
                Button(
                    onClick = { /* Aquí iría la lógica para guardar cambios */ },
                    modifier = Modifier.Companion
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = orangeColor,
                        contentColor = Color.Companion.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Guardar cambios",
                        color = Color.Companion.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Companion.Medium
                    )
                }

                Spacer(modifier = Modifier.Companion.height(24.dp))
            }
        }
    }

    @Composable
    fun FormField(
        label: String,
        value: String,
        onValueChange: (String) -> Unit,
        keyboardType: KeyboardType = KeyboardType.Companion.Text,
        isPassword: Boolean = false
    ) {
        val orangeColor = Color(0xFFFF7F50)

        Column(modifier = Modifier.Companion.fillMaxWidth()) {
            Text(
                text = label,
                style = MaterialTheme.typography.body1,
                modifier = Modifier.Companion.padding(bottom = 4.dp)
            )

            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.Companion
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.Companion.None,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = orangeColor,
                    unfocusedBorderColor = Color.Companion.Gray,
                    cursorColor = orangeColor
                )
            )
        }
    }
}