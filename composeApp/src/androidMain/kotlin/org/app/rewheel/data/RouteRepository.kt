package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.app.rewheel.models.NewRoute
import org.app.rewheel.models.Route

class RouteRepository(private val client: HttpClient) {

    suspend fun getMine(me: String): List<Route> = client.get("routes/user/$me/createdAt").body()

    suspend fun get(uuid: String): Route = client.get("routes/$uuid").body()

    suspend fun create(me: String, route: NewRoute): Route =
        client.post("routes/user/$me") { jsonBody(route) }.body()
}
