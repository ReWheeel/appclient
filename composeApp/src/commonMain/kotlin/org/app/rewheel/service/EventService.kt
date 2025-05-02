package org.app.rewheel.service

import org.app.rewheel.models.Event

interface EventService {
    fun getEventByUUID(uuid: String): Event?
}