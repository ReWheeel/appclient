package org.app.rewheel.serviceImpl

import org.app.rewheel.models.Friendship
import org.app.rewheel.service.FriendshipService

class FriendshipServiceImpl : FriendshipService {
    override suspend fun getAllFriendships(): List<Friendship> {
        TODO("Not yet implemented")
    }

    override suspend fun gellMyFriendships(uuid: String): List<Friendship> {
        TODO("Not yet implemented")
    }

    override suspend fun getMyPendingFriendships(uuid: String): List<Friendship> {
        TODO("Not yet implemented")
    }

    override suspend fun friendshipRequest(
        uuid: String,
        friendUUID: String,
        status: String
    ): Boolean {
        TODO("Not yet implemented")
    }
}