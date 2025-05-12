package org.app.rewheel.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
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
import appclient.composeapp.generated.resources.Res
import androidx.compose.ui.zIndex
import appclient.composeapp.generated.resources.default
import cafe.adriel.voyager.core.screen.Screen
import org.app.rewheel.R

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
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
//                    onClick = onBackClicked,
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Regresar",
                        tint = Color.Black
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Editar perfil",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.weight(1f))

                Spacer(modifier = Modifier.size(40.dp))
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                // Container
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .wrapContentSize(Alignment.Center)
                ) {
                    // Default profile pic
                    Image(
                        painter = painterResource(id = R.drawable.default_user),
                        contentDescription = "Ícono cámara",
                        modifier = Modifier
                            .size(120.dp)
                            .clip(CircleShape)
                            .border(2.dp, orangeColor, CircleShape)
                    )

                    // Camera Icon
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .align(Alignment.BottomEnd)
                            .offset(x = 4.dp, y = 8.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .clickable(onClick = onImagePick)
                            .zIndex(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.camera),
                            contentDescription = "Ícono cámara",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Inputs
                FormField(label = "Nombre", value = nombre, onValueChange = { nombre = it })
                FormField(
                    label = "Correo eletronico", value = correo, onValueChange = { correo = it },
                    keyboardType = KeyboardType.Email
                )
                FormField(label = "Sobrenombre", value = sobrenombre, onValueChange = { sobrenombre = it })
                FormField(
                    label = "Teléfono", value = telefono, onValueChange = { telefono = it },
                    keyboardType = KeyboardType.Phone
                )
                FormField(
                    label = "Contraseña",
                    value = contrasena,
                    onValueChange = { contrasena = it },
                    isPassword = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Save Btn
                Button(
                    onClick = { /* Aquí iría la lógica para guardar cambios */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = androidx.compose.material.ButtonDefaults.buttonColors(
                        backgroundColor = orangeColor,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Guardar cambios",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    @Composable
    fun FormField(
        label: String,
        value: String,
        onValueChange: (String) -> Unit,
        keyboardType: KeyboardType = KeyboardType.Text,
        isPassword: Boolean = false
    ) {
        val orangeColor = Color(0xFFFF7F50)

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = label,
                style = MaterialTheme.typography.body1,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
                colors = androidx.compose.material.TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = orangeColor,
                    unfocusedBorderColor = Color.Gray,
                    cursorColor = orangeColor
                )
            )
        }
    }
}
