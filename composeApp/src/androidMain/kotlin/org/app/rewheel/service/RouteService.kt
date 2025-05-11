package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Route

interface RouteService {
    suspend fun getAllRoutes(): List<Route>
    suspend fun getRouteByUUID(uuid: String): Route?

    suspend fun getRoutesByUser(uuid_user: String): List<Route>
    suspend fun getRouteByUserPoints(uuid_user: String, points: BigInteger): Route?
    suspend fun getRouteByUserCreatedAt(uuid_user: String): Route?
    suspend fun getRouteByUserDistance(uuid_user: String): Route?
    suspend fun getRouteByUserDuration(uuid_user: String): Route?
    suspend fun getRouteByUserName(uuid_user: String): Route?

    suspend fun createRoute(uuid_user: String, route: Route): Boolean
    suspend fun updateRoute(uuid_user: String): Boolean
    suspend fun deleteRoute(uuid_user: String): Boolean

}