package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Route

interface RouteService {
    fun getAllRoutes(): List<Route>
    fun getRouteByUUID(uuid: String): Route?

    fun getRoutesByUser(uuid_user: String): List<Route>
    fun getRouteByUserPoints(uuid_user: String, points: BigInteger): Route?
    fun getRouteByUserCreatedAt(uuid_user: String): Route?
    fun getRouteByUserDistance(uuid_user: String): Route?
    fun getRouteByUserDuration(uuid_user: String): Route?
    fun getRouteByUserName(uuid_user: String): Route?

    fun createRoute(uuid_user: String, route: Route): Boolean
    fun updateRoute(uuid_user: String): Boolean
    fun deleteRoute(uuid_user: String): Boolean

}