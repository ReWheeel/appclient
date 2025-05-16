package org.app.rewheel.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class PageResponse<T>(
    val content: List<T>,
    val totalPages: Int,
    val pageable: JsonElement? = null,
    val totalElements: Int,
    val last: Boolean,
    val size: Int,
    val number: Int,
    val sort: JsonElement? = null,
    val first: Boolean,
    val numberOfElements: Int,
    val empty: Boolean
)
