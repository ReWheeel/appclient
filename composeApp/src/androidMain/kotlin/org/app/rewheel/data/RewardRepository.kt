package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import kotlinx.serialization.Serializable
import org.app.rewheel.models.Reward
import org.app.rewheel.models.Transaction

@Serializable
private data class RedeemRequest(val description: String)

class RewardRepository(private val client: HttpClient) {

    suspend fun getAvailable(me: String): List<Reward> = client.get("rewards/user/$me").body()

    suspend fun get(uuid: String): Reward = client.get("rewards/$uuid").body()

    suspend fun getRedeemed(me: String): List<Reward> =
        client.get("transactions/user/$me").body<List<Transaction>>().map { it.reward }

    suspend fun redeem(me: String, rewardUuid: String) {
        client.post("transactions/$me/$rewardUuid") { jsonBody(RedeemRequest("Cupón canjeado")) }
    }
}
