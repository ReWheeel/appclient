package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Reward(
    val uuid: String,
    val title: String,
    val description: String,
    val points: Long,
    val image_url: String? = null,
    val business: Business? = null,
)
