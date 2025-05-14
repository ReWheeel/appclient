package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable

@Serializable
data class Event(
    val uuid: String? ,
    val name: String ,
    val description: String,
    val location: String,
    @Contextual
    val points: BigInteger,
    val star_date: String,
    val end_date: String,
    val image_url: String? = null,
    val suscription_uuid: String,
    val event_type: String
)