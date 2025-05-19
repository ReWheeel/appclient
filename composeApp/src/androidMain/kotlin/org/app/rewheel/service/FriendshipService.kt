package org.app.rewheel.service

import org.app.rewheel.models.Friendship
import org.app.rewheel.models.User

interface FriendshipService {

    suspend fun getAllFriendships(): List<Friendship>
    suspend fun getAllMyFriendships(uuid: String): List<Friendship>
    suspend fun getMyPendingFriendships(uuid: String): List<Friendship>

    suspend fun friendshipRequest(
        uuid: String,
        friendUUID: String,
        status: String
    ): Friendship

    suspend fun sendFriendshipRequest(
        uuid: String,
        friendUUID: String,
    ): Friendship

    suspend fun acceptFriendshipRequest(
        uuid: String,
        friendUUID: String,
    ): Friendship

    suspend fun rejectFriendshipRequest(
        uuid: String,
        friendUUID: String,
    ): Boolean
    suspend fun deleteFriendship(
        uuid: String,
        friendUUID: String,
    ): Boolean

    suspend fun leaderboardFriendship(
        uuid: String,
    ): List<User>

    suspend fun  getUnknownUsers(
        uuid: String,
    ): List<User>
}