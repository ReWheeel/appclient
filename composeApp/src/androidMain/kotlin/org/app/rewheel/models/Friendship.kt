package org.app.rewheel.models

import kotlinx.serialization.Serializable

/** The API always returns the other person as "friend". */
@Serializable
data class Friendship(
    val friend: User,
)
