package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Reward
import org.app.rewheel.service.RewardService

class RewardServiceImpl : RewardService {
    override suspend fun getAllRewards(): List<Reward> {
        TODO("Not yet implemented")
    }

    override suspend fun getAllRewardsByStatus(status: Boolean): List<Reward> {
        TODO("Not yet implemented")
    }

    override suspend fun getAllRewardsByPoints(points: BigInteger): List<Reward> {
        TODO("Not yet implemented")
    }

    override suspend fun getRewardByUUID(uuid: String): Reward {
        TODO("Not yet implemented")
    }

    override suspend fun createReward(reward: Reward): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun updateReward(uuid: String, reward: Reward): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun deleteReward(uuid: String): Boolean {
        TODO("Not yet implemented")
    }
}