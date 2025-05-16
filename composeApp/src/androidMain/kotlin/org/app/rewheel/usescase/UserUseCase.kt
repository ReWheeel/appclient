package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.User
import org.app.rewheel.service.UserService

class UserUseCase(
    private val userService: UserService
) {

    suspend fun getUserByUUID(uuid: String): User {
        return userService.getUserByUUID(uuid)
    }

    suspend fun allUsers(): List<User> {
        return userService.allUsers()
    }

    suspend fun updateUser(user: User): Boolean {
        return userService.updateUser(user)
    }

    suspend fun deleteUser(uuid: String): Boolean {
        return userService.deleteUser(uuid)
    }

    suspend fun pointsUpdate(uuid: String, points: BigInteger): Boolean {
        return userService.pointsUpdate(uuid, points)
    }

    suspend fun getUserByEmail(email: String): User {
        return userService.getUserByEmail(email)
    }
    suspend fun getUserForSearch(): List<User> {
        return userService.getUserForSearch()
    }
}