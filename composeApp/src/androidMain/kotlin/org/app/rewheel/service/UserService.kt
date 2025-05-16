package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.User

interface UserService {
    suspend fun getUserByUUID(uuid:String): User
    suspend fun allUsers(): List<User>
    suspend fun updateUser(user: User): Boolean
    suspend fun deleteUser(uuid: String): Boolean
    suspend fun pointsUpdate(uuid: String, points: BigInteger): Boolean
    suspend fun getUserByEmail(email: String): User

    suspend fun getUserForSearch(): List<User>
}