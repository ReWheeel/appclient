package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.User
import org.app.rewheel.service.UserService

class UserServiceImpl : UserService {
    override suspend fun getUserByUUID(uuid: String): User {
        TODO("Not yet implemented")
    }

    override suspend fun allUsers(): List<User> {
        TODO("Not yet implemented")
    }

    override suspend fun updateUser(user: User): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun deleteUser(uuid: String): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun pointsUpdate(
        uuid: String,
        points: BigInteger
    ): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun getUserByEmail(email: String): User {
        TODO("Not yet implemented")
    }
}