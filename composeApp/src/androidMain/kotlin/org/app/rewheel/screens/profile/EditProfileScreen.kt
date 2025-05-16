package org.app.rewheel.screens.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.core.screen.Screen
import coil.compose.rememberAsyncImagePainter
import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.app.rewheel.components.TopBarCustomText
import org.app.rewheel.components.PasswordField
import org.app.rewheel.components.common.LoadScreens
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.models.User
import org.app.rewheel.viewmodels.HomeViewModel

class EditProfileScreen : Screen {
    @Composable
    override fun Content() {
        var nombre by remember { mutableStateOf("Oliver Mondragon Reyes") }
        var correo by remember { mutableStateOf("oliver@mail.com") }
        var sobrenombre by remember { mutableStateOf("ItsDragon99") }
        var telefono by remember { mutableStateOf("+ 52 1234567890") }
        var contrasena by remember { mutableStateOf("***********") }
        val homeViewModel = remember { HomeViewModel() }
        var isLoading by remember { mutableStateOf(false) }

        val orangeColor = Color(0xFFFF7F50)
        val scrollState = rememberScrollState()
        LoadScreens(
            loadData = {
                homeViewModel.fetchUser()
            },
            content = { user ->

                val context = LocalContext.current
                val scrollState = rememberScrollState()
                val orangeColor = Color(0xFFFF7F50)

                var editableUser by remember { mutableStateOf(user ?: User(
                    uuid = "",
                    email = "",
                    photo = null,
                    name = null,
                    nickname = null,
                    phone = null,
                    points = BigInteger.ZERO
                )) }

                var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
                val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
                    uri?.let {
                        selectedImageUri = it
                        editableUser = editableUser.copy(photo = it.toString())
                    }
                }

                Box(modifier = Modifier.fillMaxSize()) {
                    Text(
                        text = "Puntos: ${editableUser.points ?: BigInteger.ZERO}",
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(16.dp),
                        color = orangeColor,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.White)
                    ) {
                        TopBarCustomText("Editar perfil")

                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState)
                                .padding(horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Spacer(modifier = Modifier.height(16.dp))

                            Box(
                                modifier = Modifier
                                    .size(120.dp)
                                    .clip(CircleShape)
                                    .background(Color.LightGray),
                                contentAlignment = Alignment.Center
                            ) {
                                if (selectedImageUri != null) {
                                    Image(
                                        painter = rememberAsyncImagePainter(selectedImageUri),
                                        contentDescription = "Foto de perfil",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                } else if (!editableUser.photo.isNullOrEmpty()) {
                                    UserProfileImage(
                                        user = editableUser,
                                        size = 120,
                                        onClick = {}
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Sin foto",
                                        tint = Color.Gray,
                                        modifier = Modifier.size(64.dp)
                                    )
                                }

                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Cambiar foto",
                                    tint = Color.White,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .align(Alignment.BottomEnd)
                                        .background(
                                            color = Color.Black.copy(alpha = 0.6f),
                                            shape = CircleShape
                                        )
                                        .clickable {
                                            launcher.launch("image/*")
                                        }
                                        .padding(4.dp)
                                )
                            }


                            Spacer(modifier = Modifier.height(24.dp))


                            CustomTextField(
                                value = editableUser.name ?: "",
                                onValueChange = { nuevoNombre ->
                                    editableUser = editableUser.copy(name = nuevoNombre)
                                },
                                label = "Nombre"
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            CustomTextField(
                                value = editableUser.email,
                                onValueChange = { nuevoCorreo ->
                                    editableUser = editableUser.copy(email = nuevoCorreo)
                                },
                                label = "Correo electrónico"
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            CustomTextField(
                                value = editableUser.nickname ?: "",
                                onValueChange = { nuevoNick ->
                                    editableUser = editableUser.copy(nickname = nuevoNick)
                                },
                                label = "Sobrenombre"
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            CustomTextField(
                                value = editableUser.phone ?: "",
                                onValueChange = { nuevoTelefono ->
                                    editableUser = editableUser.copy(phone = nuevoTelefono)
                                },
                                label = "Teléfono"
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            PasswordField(
                                value = editableUser.password ?: "*********",
                                onValueChange = { newPassword ->
                                    editableUser = editableUser.copy(password = newPassword)
                                },
                                label = "Contraseña",
                                focusedBorderColor = orangeColor
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            Button(
                                onClick = {
                                    isLoading = true
                                    CoroutineScope(Dispatchers.Main).launch {
                                     try {
                                         println("Usuario a guardar: $editableUser")
                                         homeViewModel.saveUser(editableUser)
                                     } catch (e: Exception) {
                                            println("Error al guardar el usuario: ${e.message}")
                                        }
                                        delay(2000)
                                        isLoading = false
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = orangeColor,
                                    contentColor = Color.White
                                ),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(
                                        color = Color.White,
                                        modifier = Modifier.size(20.dp),
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Text(
                                        text = "Guardar cambios",
                                        color = Color.White,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }
            }

        )


    }
}