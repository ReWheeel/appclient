package org.app.rewheel.models

import com.ionspin.kotlin.bignum.integer.BigInteger
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import org.app.rewheel.utils.BigIntegerSerializer

@Serializable
data class Event(
    val uuid: String,
    val name: String ,
    val description: String,
    val location: String,

    val points: Long,
    val start_date: String,
    val end_date: String,
    val image_url: String? = null,
    val suscription_uuid: String,
    val suscription: Suscription? = null,
    val place_name: String? = null,

)