package org.app.rewheel.service

import org.app.rewheel.models.Friendship

interface FriendshipService {

    suspend fun getAllFriendships(): List<Friendship>
    suspend fun getAllMyFriendships(uuid: String): List<Friendship>
    suspend fun getMyPendingFriendships(uuid: String): List<Friendship>

    suspend fun friendshipRequest(
        uuid: String,
        friendUUID: String,
        status: String
    ): Friendship
}