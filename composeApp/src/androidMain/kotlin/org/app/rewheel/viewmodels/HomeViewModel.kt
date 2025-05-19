package org.app.rewheel.viewmodels

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.launch
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.FileData
import org.app.rewheel.models.User
import org.app.rewheel.service.UserService
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.serviceImpl.ImageServiceImpl
import org.app.rewheel.serviceImpl.UserServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase
import org.app.rewheel.usescase.UserUseCase

class HomeViewModel : ViewModel() {
    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val userService = UserServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val imageService = ImageServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val _user = mutableStateOf<User?>(null)
    val user = _user as State<User?>
    private val authUseCase = AuthUseCase(authService = authService)
    private val userUseCase = UserUseCase(userService = userService)

     val _uriImage = mutableStateOf<Uri?>(null)

    suspend fun fetchUser(): User {
        var token = TokenStorage.getToken()
        val result = authUseCase.me()
        _user.value = result
        return result
    }

    suspend fun saveUser(userUpdate: User, context: Context) {
        val updatedUser = userUpdate.copy(
            photo = userUpdate.photo?.let { photoUri ->
                try {
                    val fileData = uriToFileData(Uri.parse(photoUri), context)
                    println(fileData)
                    fileData?.let { imageService.uploadImage(it) }
                } catch (e: Exception) {
                    e.printStackTrace()
                    null
                }
            } ?: user.value?.photo
        )
        val result = userUseCase.updateUser(updatedUser)
        if (result) {
            println("Usuario actualizado correctamente")
        } else {
            println("Error al actualizar el usuario")
        }
    }


    private fun uriToFileData(uri: Uri, context: Context): FileData? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri) ?: return null
            val bytes = inputStream.readBytes()
            inputStream.close()

            val mimeType = context.contentResolver.getType(uri) ?: "image/jpeg"
            val name = uri.lastPathSegment?.split("/")?.last() ?: "image.jpg"

            FileData(
                name = name,
                mimeType = mimeType,
                bytes = bytes
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

}
