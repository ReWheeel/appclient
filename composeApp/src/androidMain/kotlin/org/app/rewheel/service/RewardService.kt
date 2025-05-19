package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Reward
import java.util.UUID

interface RewardService {
    suspend fun getAllRewards(): List<Reward>

    suspend fun filterTransactionsByUser(uuid: String): List<Reward>

    suspend fun getAllRewardsByStatus(status: Boolean): List<Reward>

    suspend fun getAllRewardsByPoints(points: BigInteger): List<Reward>

    suspend fun getRewardByUUID(uuid: String): Reward

    suspend fun getAllMyRewards(uuid: String): Reward

    suspend fun createReward(reward: Reward): Boolean

    suspend fun updateReward(uuid: String, reward: Reward): Boolean

    suspend fun deleteReward(uuid: String): Boolean
}