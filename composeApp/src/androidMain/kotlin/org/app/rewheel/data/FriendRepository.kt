package org.app.rewheel.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.app.rewheel.models.Friendship
import org.app.rewheel.models.User

class FriendRepository(private val client: HttpClient) {

    suspend fun getFriends(me: String): List<User> =
        client.get("friendships/getAllMyFriendships/$me").body<List<Friendship>>().map { it.friend }

    suspend fun getRequests(me: String): List<User> =
        client.get("friendships/getAllMyPendingFriendships/$me").body<List<Friendship>>().map { it.friend }

    suspend fun getSuggestions(me: String): List<User> = client.get("friendships/getAllUserUnknown/$me").body()

    suspend fun getLeaderboard(me: String): List<User> = client.get("friendships/leaderBoard/$me").body()

    suspend fun sendRequest(me: String, friend: String) {
        client.post("friendships/sendFriendshipRequest/$me/$friend")
    }

    suspend fun accept(me: String, friend: String) {
        client.post("friendships/acceptFriendshipRequest/$me/$friend")
    }

    suspend fun reject(me: String, friend: String) {
        client.post("friendships/rejectFriendshipRequest/$me/$friend")
    }

    suspend fun remove(me: String, friend: String) {
        client.delete("friendships/deleteFriendshipRequest/$me/$friend")
    }
}
