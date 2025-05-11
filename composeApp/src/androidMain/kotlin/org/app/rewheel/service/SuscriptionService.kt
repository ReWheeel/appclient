package org.app.rewheel.service

import org.app.rewheel.models.Suscription

interface SuscriptionService {
    suspend fun getAllSuscriptions(): List<Suscription>
    suspend fun createSuscription(suscription: Suscription): Suscription
    suspend fun updateSuscription(suscription: Suscription): Boolean
    suspend fun deleteSuscription(uuid: String): String

}