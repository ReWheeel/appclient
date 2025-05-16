package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger

import org.app.rewheel.models.Event
import org.app.rewheel.models.EventWithUsers
import org.app.rewheel.models.User
import org.app.rewheel.models.UserEvent
import org.app.rewheel.service.EventService
import org.app.rewheel.service.UserEventService

class EventUseCase(
    private val eventService: EventService,
     private val userEventService: UserEventService
) {
    suspend fun getAll(page: Int = 0): List<Event> {
        return eventService.getAllEvents(page)
    }

    suspend fun create(event: Event): Event {
        return eventService.createEvent(event)
    }

    suspend fun getByUUID(uuid: String): Event? {
        return eventService.getEventByUUID(uuid)
    }

    suspend fun update(event: Event, uuid: String): Event {
        return eventService.updateEvent(event, uuid)
    }

    suspend fun delete(uuid: String): String {
        return eventService.deleteEvent(uuid)
    }

    suspend fun getByName(name: String): Event? {
        return eventService.getEventByName(name)
    }

    suspend fun getAllByLocation(location: String): List<Event> {
        return eventService.getAllEventsByLocation(location)
    }

    suspend fun getAllByPointsReward(pointsReward: BigInteger): List<Event> {
        return eventService.getAllEventsByPointsReward(pointsReward)
    }

    suspend fun getAllByStartDate(startDate: String): List<Event> {
        return eventService.getAllEventsByStartDate(startDate)
    }

    suspend fun getAllByEndDate(endDate: String): List<Event> {
        return eventService.getAllEventsByEndDate(endDate)
    }

    suspend fun getBySubscriptionUUID(uuid: String): List<Event> {
        return eventService.getEventBySubscriptionUUID(uuid)
    }

    suspend fun searchEvent(search: String): List<Event> {
        return eventService.searchEvent(search)
    }
    suspend fun getUserByEvent(uuid: String): List<User> {
        return eventService.getUserByEvent(uuid)
    }

    suspend fun joinEvent(eventUser: UserEvent): Boolean {
        return userEventService.joinEvent(eventUser)
    }

    suspend fun leaveEvent(eventUser: UserEvent): Boolean {
        return userEventService.leaveEvent(eventUser)
    }
}
