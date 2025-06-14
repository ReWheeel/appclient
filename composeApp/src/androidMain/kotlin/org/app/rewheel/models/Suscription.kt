package org.app.rewheel.models

import kotlinx.serialization.Serializable
import org.app.rewheel.enums.TypePlan

@Serializable
data class Suscription(
    val uuid: String,
    val plan: TypePlan,
    val name: String,
    val period: String,
    val benefits: List<String>,
    val price: String,
)
