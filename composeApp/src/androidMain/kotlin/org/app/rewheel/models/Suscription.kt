package org.app.rewheel.models

import kotlinx.serialization.Serializable
import org.app.rewheel.enums.TypePlan

@Serializable
data class Suscription(
    val uuid: String,
    val plan: TypePlan,
    val price: String,
)
