package org.app.rewheel.state

import android.util.Log
import cafe.adriel.voyager.core.model.ScreenModel
import cafe.adriel.voyager.core.model.coroutineScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.app.rewheel.data.ApiException

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Error(val message: String) : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
}

/** Base for screens that send something to the API, like a form or a button. */
abstract class ActionScreenModel : ScreenModel {

    private val _busy = MutableStateFlow(false)
    val busy: StateFlow<Boolean> = _busy.asStateFlow()

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    /** Runs one action at a time. [errorMessage] can replace the default text of an error. */
    protected fun launchAction(
        errorMessage: (Throwable) -> String = Throwable::userMessage,
        action: suspend () -> Unit,
    ) {
        if (_busy.value) return
        _busy.value = true
        _message.value = null
        coroutineScope.launch {
            try {
                action()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w("ActionScreenModel", "Action failed", e)
                _message.value = errorMessage(e)
            } finally {
                _busy.value = false
            }
        }
    }

    protected fun showMessage(text: String) {
        _message.value = text
    }

    fun clearMessage() {
        _message.value = null
    }
}

/** Base for screens that show data loaded from the API. */
abstract class LoadScreenModel<T> : ActionScreenModel() {

    private val _state = MutableStateFlow<UiState<T>>(UiState.Loading)
    val state: StateFlow<UiState<T>> = _state.asStateFlow()

    protected abstract suspend fun fetch(): T

    /** Reloading keeps the current data on screen instead of showing the loader again. */
    fun load() {
        if (_state.value !is UiState.Success) _state.value = UiState.Loading
        coroutineScope.launch {
            try {
                _state.value = UiState.Success(fetch())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.w("LoadScreenModel", "Loading failed", e)
                if (_state.value !is UiState.Success) _state.value = UiState.Error(e.userMessage())
            }
        }
    }

    protected fun updateData(change: (T) -> T) = _state.update {
        if (it is UiState.Success) UiState.Success(change(it.data)) else it
    }
}

fun Throwable.userMessage(): String = when ((this as? ApiException)?.status) {
    null -> "No se pudo conectar. Revisa tu conexión a internet."
    400 -> "Revisa los datos e intenta de nuevo."
    401 -> "Tu sesión terminó. Inicia sesión de nuevo."
    403 -> "No tienes acceso a esta información."
    404 -> "No encontramos lo que buscas."
    409 -> "Ese dato ya está en uso."
    503 -> "Este servicio no está disponible por ahora."
    else -> "Algo salió mal. Intenta más tarde."
}
