package org.app.rewheel.models

import kotlinx.serialization.Serializable
import org.app.rewheel.enums.FriendshipStatus

@Serializable
data class Friendship(
    val uuid: String,
    val friendshipStatus: FriendshipStatus,
    val user: User,
    val friend: User
)
