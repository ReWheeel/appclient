package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Event(
    val uuid: String,
    val name: String,
    val description: String,
    val location: String,

    val star_date: String,
    val end_date: String,
    val image_url: String,

)