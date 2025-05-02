package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Route
import org.app.rewheel.service.RouteService

class RouteServiceImpl : RouteService {
    override fun getAllRoutes(): List<Route> {
        TODO("Not yet implemented")
    }

    override fun getRouteByUUID(uuid: String): Route? {
        TODO("Not yet implemented")
    }

    override fun getRoutesByUser(uuid_user: String): List<Route> {
        TODO("Not yet implemented")
    }

    override fun getRouteByUserPoints(
        uuid_user: String,
        points: BigInteger
    ): Route? {
        TODO("Not yet implemented")
    }

    override fun getRouteByUserCreatedAt(uuid_user: String): Route? {
        TODO("Not yet implemented")
    }

    override fun getRouteByUserDistance(uuid_user: String): Route? {
        TODO("Not yet implemented")
    }

    override fun getRouteByUserDuration(uuid_user: String): Route? {
        TODO("Not yet implemented")
    }

    override fun getRouteByUserName(uuid_user: String): Route? {
        TODO("Not yet implemented")
    }

    override fun createRoute(uuid_user: String, route: Route): Boolean {
        TODO("Not yet implemented")
    }

    override fun updateRoute(uuid_user: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun deleteRoute(uuid_user: String): Boolean {
        TODO("Not yet implemented")
    }
}