package org.app.rewheel.serviceImpl

import org.app.rewheel.models.Suscription
import org.app.rewheel.service.SuscriptionService

class SuscriptionServiceImpl : SuscriptionService {
    override suspend fun getAllSuscriptions(): List<Suscription> {
        TODO("Not yet implemented")
    }

    override suspend fun createSuscription(suscription: Suscription): Suscription {
        TODO("Not yet implemented")
    }

    override suspend fun updateSuscription(suscription: Suscription): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun deleteSuscription(uuid: String): String {
        TODO("Not yet implemented")
    }
}