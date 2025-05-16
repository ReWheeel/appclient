package org.app.rewheel.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cafe.adriel.voyager.navigator.LocalNavigator
import kotlinx.coroutines.launch
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.User
import org.app.rewheel.service.UserService
import org.app.rewheel.serviceImpl.AuthServiceImpl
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
    private val _user = mutableStateOf<User?>(null)
    val user = _user as State<User?>
    private val authUseCase = AuthUseCase(authService = authService)
    private val userUseCase = UserUseCase(userService = userService)



    suspend fun fetchUser(): User {
        var token = TokenStorage.getToken()
        val result = authUseCase.me()
        _user.value = result
        return result
    }

     suspend fun saveUser(userUpdate: User) {
         val updatedUser = userUpdate.copy(
                 photo = userUpdate.photo ?: user.value?.photo
                 )
         val result = userUseCase.updateUser(updatedUser)
        if (result) {
            println("Usuario actualizado correctamente")
        } else {
            println("Error al actualizar el usuario")
        }

    }

}
