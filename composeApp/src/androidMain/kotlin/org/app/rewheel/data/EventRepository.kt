package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import kotlinx.serialization.Serializable
import org.app.rewheel.models.Event
import org.app.rewheel.models.User

@Serializable
private data class EventReference(val uuid: String)

@Serializable
private data class ParticipationRequest(val event: EventReference)

class EventRepository(private val client: HttpClient) {

    suspend fun getAll(): List<Event> = client.get("events/all").body()

    suspend fun get(uuid: String): Event = client.get("events/$uuid").body()

    suspend fun getParticipants(uuid: String): List<User> = client.get("events/$uuid/participants").body()

    suspend fun join(uuid: String) {
        client.post("user-events") { jsonBody(ParticipationRequest(EventReference(uuid))) }
    }

    suspend fun leave(uuid: String) {
        client.delete("user-events") { jsonBody(ParticipationRequest(EventReference(uuid))) }
    }
}
