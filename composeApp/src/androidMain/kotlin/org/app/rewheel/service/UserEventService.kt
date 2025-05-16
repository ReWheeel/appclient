package org.app.rewheel.service

import org.app.rewheel.models.UserEvent


interface UserEventService {
    suspend fun joinEvent(eventUser: UserEvent): Boolean
    suspend fun leaveEvent(eventUser: UserEvent): Boolean
}