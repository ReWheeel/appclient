package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Route
import org.app.rewheel.models.User
import org.app.rewheel.service.RouteService

class RouteUseCase(
    private val routeService: RouteService,
    private val authUseCase: AuthUseCase
) {

    suspend fun getAllRoutes(): List<Route> {
        return routeService.getAllRoutes()
    }

    suspend fun getRouteByUUID(uuid: String): Route? {
        return routeService.getRouteByUUID(uuid)
    }

    suspend fun getRoutesByUser(): List<Route> {
        val user: User = authUseCase.me()
        return routeService.getRoutesByUser(user.uuid)
    }

    suspend fun getRouteByUserPoints(uuidUser: String, points: BigInteger): Route? {
        return routeService.getRouteByUserPoints(uuidUser, points)
    }

    suspend fun getRouteByUserCreatedAt(uuidUser: String): Route? {
        return routeService.getRouteByUserCreatedAt(uuidUser)
    }

    suspend fun getRouteByUserDistance(uuidUser: String): Route? {
        return routeService.getRouteByUserDistance(uuidUser)
    }

    suspend fun getRouteByUserDuration(uuidUser: String): Route? {
        return routeService.getRouteByUserDuration(uuidUser)
    }

    suspend fun getRouteByUserName(uuidUser: String): Route? {
        return routeService.getRouteByUserName(uuidUser)
    }

    suspend fun createRoute(route: Route): Boolean {
        val user: User = authUseCase.me()
        return routeService.createRoute(user.uuid, route)
    }

    suspend fun updateRoute(uuidUser: String): Boolean {
        return routeService.updateRoute(uuidUser)
    }

    suspend fun deleteRoute(uuidUser: String): Boolean {
        return routeService.deleteRoute(uuidUser)
    }
}