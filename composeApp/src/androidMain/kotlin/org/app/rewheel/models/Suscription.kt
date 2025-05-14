package org.app.rewheel.models

import kotlinx.serialization.Serializable
import org.app.rewheel.enums.PaymentMethod
import org.app.rewheel.enums.TypePlan
import kotlin.uuid.ExperimentalUuidApi

@Serializable
data class Suscription(
    val uuid: String,
    val plan: TypePlan,
    val description: String,
    val payment: PaymentMethod,
    val price: String,

    val start_date: String,
    val end_date: String
)
