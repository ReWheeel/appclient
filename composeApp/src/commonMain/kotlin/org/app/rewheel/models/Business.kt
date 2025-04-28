package org.app.rewheel.models

import kotlinx.serialization.Serializable

@Serializable
data class Business (
    val uuid: String,
    val name: String,
    val email: String,
    val category: String,
    val location: String,
    val phone: String,
    val website: String,
    val boolean: Boolean,
    val rewards: List<String>)