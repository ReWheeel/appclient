package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Event
import org.app.rewheel.models.User

interface EventService {
    suspend fun getEventByUUID(uuid: String): Event?
    suspend fun createEvent(event: Event): Event
    suspend fun updateEvent(event: Event, uuid: String): Event
    suspend fun deleteEvent(uuid: String): String
    suspend fun getEventByName(name: String): Event?
    suspend fun getAllEventsByLocation(location: String): List<Event>
    suspend fun getAllEventsByPointsReward(pointsReward: BigInteger): List<Event>
    suspend fun getAllEventsByStartDate(startDate: String): List<Event>
    suspend fun getAllEventsByEndDate(endDate: String): List<Event>
    suspend fun getEventBySubscriptionUUID(uuid: String): List<Event>
    suspend fun searchEvent(search: String): List<Event>
    suspend fun getAllEvents(page: Int): List<Event>

    suspend fun getUserByEvent(uuid: String): List<User>
}