package org.app.rewheel.viewmodels

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.Event
import org.app.rewheel.serviceImpl.EventServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase
import org.app.rewheel.usescase.EventUseCase

class EventsViewModel : ViewModel() {
    private val eventService = EventServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val eventUseCase = EventUseCase(eventService = eventService)

    private val _events = mutableStateOf<List<Event>?>(null)
    val events = _events as State<List<Event>?>

    suspend fun fetchEvents(page: Int = 0): List<Event> {
        val result = eventUseCase.getAll(page)
        _events.value = result
        return result
    }

    suspend fun createEvent(event: Event): Event {
        return eventUseCase.create(event)
    }

    suspend fun getEventByUUID(uuid: String): Event? {
        return eventUseCase.getByUUID(uuid)
    }

    suspend fun updateEvent(event: Event, uuid: String): Event {
        return eventUseCase.update(event, uuid)
    }

    suspend fun deleteEvent(uuid: String): String {
        return eventUseCase.delete(uuid)
    }

    suspend fun getEventByName(name: String): Event? {
        return eventUseCase.getByName(name)
    }

    suspend fun getEventsByLocation(location: String): List<Event> {
        return eventUseCase.getAllByLocation(location)
    }

    suspend fun getEventsByPointsReward(pointsReward: BigInteger): List<Event> {
        return eventUseCase.getAllByPointsReward(pointsReward)
    }

    suspend fun getEventsByStartDate(startDate: String): List<Event> {
        return eventUseCase.getAllByStartDate(startDate)
    }

    suspend fun getEventsByEndDate(endDate: String): List<Event> {
        return eventUseCase.getAllByEndDate(endDate)
    }

    suspend fun getEventsBySubscriptionUUID(uuid: String): List<Event> {
        return eventUseCase.getBySubscriptionUUID(uuid)
    }

    suspend fun searchEvents(search: String): List<Event> {
        return eventUseCase.searchEvent(search)
    }
}
