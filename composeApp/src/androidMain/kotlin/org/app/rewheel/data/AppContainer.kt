package org.app.rewheel.data

import android.content.Context
import com.russhwolf.settings.SharedPreferencesSettings

/** Single place where the dependencies are created. */
object AppContainer {

    lateinit var session: SessionStorage
        private set

    private val client by lazy { createApiClient(session) }

    val auth by lazy { AuthRepository(client, session) }
    val users by lazy { UserRepository(client) }
    val events by lazy { EventRepository(client) }
    val friends by lazy { FriendRepository(client) }
    val rewards by lazy { RewardRepository(client) }
    val routes by lazy { RouteRepository(client) }
    val suscriptions by lazy { SuscriptionRepository(client) }

    fun init(context: Context) {
        val preferences = context.getSharedPreferences("AppPrefs", Context.MODE_PRIVATE)
        session = SessionStorage(SharedPreferencesSettings(preferences))
    }
}
