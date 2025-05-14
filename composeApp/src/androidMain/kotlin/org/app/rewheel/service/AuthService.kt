package org.app.rewheel.service

import org.app.rewheel.models.User
import org.app.rewheel.models.auth.LoginJWT
import org.app.rewheel.models.auth.LoginUser
import org.app.rewheel.models.auth.RegisterUser

interface AuthService {
    suspend fun login(user: LoginUser): Boolean
    suspend fun register(user: RegisterUser): Boolean


    suspend fun me(): User
    suspend fun logout(): Boolean

    suspend fun googleOauth(): Boolean
    suspend fun handleOAuthCallback(url: String): Boolean
    suspend fun initiateGoogleOAuth(): String

}