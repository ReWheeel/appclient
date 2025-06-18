package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Business(
    val uuid: String,
    val name: String,
    val category: String? = null,
    val location: String? = null,
    val phone: String? = null,
    val website: String? = null,
)
