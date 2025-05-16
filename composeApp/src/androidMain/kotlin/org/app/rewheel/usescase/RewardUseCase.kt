package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Reward
import org.app.rewheel.service.RewardService

class RewardUseCase(
    private val rewardService: RewardService,
) {
    suspend fun getAllRewards() = rewardService.getAllRewards()

    suspend fun getAllRewardsByStatus(status: Boolean) = rewardService.getAllRewardsByStatus(status)

    suspend fun getAllRewardsByPoints(points: BigInteger) = rewardService.getAllRewardsByPoints(points)

    suspend fun getRewardByUUID(uuid: String) = rewardService.getRewardByUUID(uuid)

    suspend fun createReward(reward: Reward) = rewardService.createReward(reward)

    suspend fun updateReward(uuid: String, reward: Reward) = rewardService.updateReward(uuid, reward)

    suspend fun deleteReward(uuid: String) = rewardService.deleteReward(uuid)

}