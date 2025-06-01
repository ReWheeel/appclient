package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Transaction(
    val uuid: String,
    val points: Long,
    val reward: Reward,
)
