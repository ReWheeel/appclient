package org.app.rewheel.usescase

import org.app.rewheel.models.Friendship
import org.app.rewheel.models.User
import org.app.rewheel.service.FriendshipService

class FriendshipUseCase(
    private val friendshipService: FriendshipService,
    private val authUseCase: AuthUseCase
) {
    suspend fun getAllFriendships(): List<Friendship> {
        return friendshipService.getAllFriendships()
    }

    suspend fun getAllMyFriendships(): List<Friendship> {
        val user: User = authUseCase.me()
        return friendshipService.getAllMyFriendships(user.uuid)
    }

    suspend fun getMyPendingFriendships(): List<Friendship> {
        val user: User = authUseCase.me()
        return friendshipService.getMyPendingFriendships(user.uuid)
    }

    suspend fun friendshipRequest(friendUUID: String, status: String): Friendship {
        val user: User = authUseCase.me()
        return friendshipService.friendshipRequest(user.uuid, friendUUID, status)
    }

    suspend fun sendFriendshipRequest(friendUUID: String): Friendship {
        val user: User = authUseCase.me()
        return friendshipService.sendFriendshipRequest(user.uuid, friendUUID)
    }
    suspend fun friendshipAccept(friendUUID: String): Friendship {
        val user: User = authUseCase.me()
        return friendshipService.acceptFriendshipRequest(user.uuid, friendUUID)
    }
    suspend fun friendshipReject(friendUUID: String): Boolean {
        val user: User = authUseCase.me()
        return friendshipService.rejectFriendshipRequest(user.uuid, friendUUID)
    }
    suspend fun friendshipDelete(friendUUID: String): Boolean{
        val user: User = authUseCase.me()
        return friendshipService.deleteFriendship(user.uuid, friendUUID)
    }

    suspend fun leaderboardFriendship(): List<User> {
        val user: User = authUseCase.me()
        return friendshipService.leaderboardFriendship(user.uuid)
    }
    suspend fun getUnknownUsers(): List<User> {
        val user: User = authUseCase.me()
        return friendshipService.getUnknownUsers(user.uuid)
    }

}