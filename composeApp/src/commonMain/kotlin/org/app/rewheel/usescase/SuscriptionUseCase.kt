package org.app.rewheel.usescase

import org.app.rewheel.models.Suscription
import org.app.rewheel.service.SuscriptionService

class SuscriptionUseCase(
    private val suscriptionService: SuscriptionService
) {

    suspend fun getAllSuscriptions(): List<Suscription> {
        return suscriptionService.getAllSuscriptions()
    }

    suspend fun createSuscription(suscription: Suscription): Suscription {
        return suscriptionService.createSuscription(suscription)
    }

    suspend fun updateSuscription(suscription: Suscription): Boolean {
        return suscriptionService.updateSuscription(suscription)
    }

    suspend fun deleteSuscription(uuid: String): String {
        return suscriptionService.deleteSuscription(uuid)
    }
}