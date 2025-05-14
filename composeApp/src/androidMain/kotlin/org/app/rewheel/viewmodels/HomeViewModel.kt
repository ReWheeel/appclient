package org.app.rewheel.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.User
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase

class HomeViewModel : ViewModel() {
    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val _user = mutableStateOf<User?>(null)
    val user = _user as State<User?>
    private val authUseCase = AuthUseCase(authService = authService)

    fun fetchUser() {
        viewModelScope.launch {
            try {
                val result = authUseCase.me()
                _user.value = result
                println("User fetched: ${_user.value?.nickname}")
            } catch (e: Exception) {
                println("Error fetching user: ${e.message}")
                e.printStackTrace()
            }
        }
    }
}