package org.app.rewheel.screens.profile

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.model.rememberScreenModel
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import org.app.rewheel.components.bars.TopBar
import org.app.rewheel.components.buttons.CustomButton
import org.app.rewheel.components.common.MessageDialog
import org.app.rewheel.components.common.StateContent
import org.app.rewheel.components.common.UserProfileImage
import org.app.rewheel.components.inputs.CustomTextField
import org.app.rewheel.components.inputs.PasswordField
import org.app.rewheel.data.ApiException
import org.app.rewheel.data.AppContainer
import org.app.rewheel.data.ProfileUpdate
import org.app.rewheel.models.User
import org.app.rewheel.screens.auth.MIN_PASSWORD_LENGTH
import org.app.rewheel.state.LoadScreenModel
import org.app.rewheel.state.userMessage
import org.app.rewheel.utils.formatPoints

class EditProfileScreenModel : LoadScreenModel<User>() {

    private val _saved = MutableStateFlow(false)
    val saved = _saved.asStateFlow()

    override suspend fun fetch() = AppContainer.users.me()

    fun save(context: Context, user: User, update: ProfileUpdate, photo: Uri?) = launchAction(::saveError) {
        val photoUrl = photo?.let { uri ->
            val (bytes, type) = withContext(Dispatchers.IO) {
                val resolver = context.contentResolver
                val bytes = resolver.openInputStream(uri)?.use { it.readBytes() } ?: throw IOException("Unreadable image")
                bytes to (resolver.getType(uri) ?: "image/jpeg")
            }
            AppContainer.users.uploadPhoto(bytes, type)
        }
        AppContainer.users.update(user.uuid, update.copy(photo = photoUrl))
        _saved.value = true
    }

    private fun saveError(error: Throwable) = when ((error as? ApiException)?.status) {
        409 -> "Ese apodo o teléfono ya está en uso."
        503 -> "El servicio de fotos no está disponible. Quita la foto nueva para guardar los demás datos."
        else -> error.userMessage()
    }
}

class EditProfileScreen : Screen {
    @Composable
    override fun Content() {
        val navigator = LocalNavigator.currentOrThrow
        val model = rememberScreenModel { EditProfileScreenModel() }
        val busy by model.busy.collectAsState()
        val message by model.message.collectAsState()
        val saved by model.saved.collectAsState()
        message?.let { MessageDialog("No pudimos guardar los cambios", it, onDismiss = model::clearMessage) }
        LaunchedEffect(saved) { if (saved) navigator.pop() }

        Column(modifier = Modifier.fillMaxSize().imePadding()) {
            TopBar(title = "Editar perfil")
            StateContent(model) { user -> ProfileForm(user, busy, onSave = model::save) }
        }
    }
}

@Composable
private fun ProfileForm(user: User, busy: Boolean, onSave: (Context, User, ProfileUpdate, Uri?) -> Unit) {
    val context = LocalContext.current.applicationContext
    var name by rememberSaveable { mutableStateOf(user.name.orEmpty()) }
    var nickname by rememberSaveable { mutableStateOf(user.nickname.orEmpty()) }
    var phone by rememberSaveable { mutableStateOf(user.phone.orEmpty()) }
    var password by remember { mutableStateOf("") }
    var photo by rememberSaveable { mutableStateOf<Uri?>(null) }
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri -> photo = uri }
    val pickPhoto = { picker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }
    val shortPassword = password.isNotEmpty() && password.length < MIN_PASSWORD_LENGTH

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .navigationBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        UserProfileImage(photo ?: user.photo, size = 120.dp, onClick = pickPhoto)
        if (photo == null) TextButton(onClick = pickPhoto) { Text("Cambiar foto") }
        else TextButton(onClick = { photo = null }) { Text("Quitar foto nueva") }
        Text(
            "${formatPoints(user.points ?: 0)} puntos",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        CustomTextField(name, { name = it }, "Nombre")
        CustomTextField(user.email.orEmpty(), {}, "Correo electrónico", enabled = false)
        CustomTextField(nickname, { nickname = it }, "Sobrenombre")
        CustomTextField(phone, { phone = it }, "Teléfono", keyboardType = KeyboardType.Phone)
        PasswordField(
            password, { password = it },
            label = "Nueva contraseña (opcional)",
            error = if (shortPassword) "Usa al menos $MIN_PASSWORD_LENGTH caracteres" else null,
        )
        CustomButton(
            text = "Guardar cambios",
            loading = busy,
            enabled = name.isNotBlank() && !shortPassword,
            onClick = {
                val update = ProfileUpdate(
                    name = name.trim(),
                    nickname = nickname.trim().ifEmpty { null },
                    phone = phone.trim().ifEmpty { null },
                    password = password.ifEmpty { null },
                )
                onSave(context, user, update, photo)
            },
        )
    }
}
