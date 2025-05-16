package org.app.rewheel.models

import kotlinx.serialization.Serializable
import org.app.rewheel.enums.FriendshipStatus

@Serializable
data class Friendship(
    val status: FriendshipStatus,
    val user: User,
    val friend: User
)
