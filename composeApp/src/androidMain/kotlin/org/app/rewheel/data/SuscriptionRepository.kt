package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.app.rewheel.models.PageResponse
import org.app.rewheel.models.Suscription

class SuscriptionRepository(private val client: HttpClient) {

    suspend fun getPlans(): List<Suscription> =
        client.get("suscriptions/all").body<PageResponse<Suscription>>().content.distinctBy { it.plan }

    suspend fun subscribe(uuid: String) {
        client.post("suscriptions/$uuid/subscribe")
    }
}
