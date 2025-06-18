package org.app.rewheel.screens.auth

import org.app.rewheel.data.ApiException
import org.app.rewheel.data.AppContainer
import org.app.rewheel.state.ActionScreenModel
import org.app.rewheel.state.userMessage

class AuthScreenModel : ActionScreenModel() {

    fun login(email: String, password: String) = launchAction(::loginError) {
        AppContainer.auth.login(email, password)
    }

    fun register(name: String, email: String, password: String) = launchAction(::registerError) {
        AppContainer.auth.register(name, email, password)
    }

    private fun loginError(error: Throwable) =
        if ((error as? ApiException)?.status in listOf(400, 401)) "El correo o la contraseña no son correctos."
        else error.userMessage()

    private fun registerError(error: Throwable) =
        if ((error as? ApiException)?.status == 409) "Ya existe una cuenta con ese correo." else error.userMessage()
}
