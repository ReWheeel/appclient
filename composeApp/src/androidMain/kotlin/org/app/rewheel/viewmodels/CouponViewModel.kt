package org.app.rewheel.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward
import org.app.rewheel.models.Transaction
import org.app.rewheel.models.User
import org.app.rewheel.serviceImpl.AuthServiceImpl
import org.app.rewheel.serviceImpl.BusinessServiceImpl
import org.app.rewheel.serviceImpl.RewardServiceImpl
import org.app.rewheel.serviceImpl.SuscriptionServiceImpl
import org.app.rewheel.serviceImpl.TransactionServiceImpl
import org.app.rewheel.storage.TokenStorage
import org.app.rewheel.usescase.AuthUseCase
import org.app.rewheel.usescase.BusinessUseCase
import org.app.rewheel.usescase.RewardUseCase
import org.app.rewheel.usescase.TransactionUseCase

class CouponViewModel: ViewModel() {
    private val businessService = BusinessServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val rewardService = RewardServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val transactionService = TransactionServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )

    private val suscriptionService = SuscriptionServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )
    private val authService = AuthServiceImpl(
        client = HttpClientProvider.client,
        tokenStorage = TokenStorage
    )

    val _rewardSelected = mutableStateOf<Reward?>(null)
    val _currentUser = mutableStateOf<User?>(null)
    
    private val businessUseCase = BusinessUseCase(businessService)
    private val authUseCase = AuthUseCase(authService)
    private val rewardUseCase = RewardUseCase(rewardService, authUseCase)
    private val transactionUseCase = TransactionUseCase(transactionService, authUseCase)

    suspend fun getAllBusiness(): List<Business> {
        return businessUseCase.getAll()
    }
    suspend fun getAllRewards(): List<Reward> {
        return rewardUseCase.getAllRewards()
    }
    suspend fun getFilterRewardsForUser(): List<Reward> {
        return rewardUseCase.filterTransactionsByUser()
    }
    suspend fun getRewardByUUID(uuid: String): Reward {
        val reward = rewardUseCase.getRewardByUUID(uuid)
        _rewardSelected.value = reward        
        _currentUser.value = getCurrentUser()
        
        return reward
    }
    suspend fun getMyRewards(): List<Reward> {
        val transactions: List<Transaction> = transactionUseCase.getTransactionByUserUUID()
        val rewards: List<Reward> = transactions.map { it.reward }
        _currentUser.value = getCurrentUser()
        return rewards
    }
    suspend fun createTransaction(): Boolean {
        val reward = _rewardSelected.value ?: return false
        return transactionUseCase.createTransaction(reward)
    }
    suspend fun getCurrentUser(): User? {
        return try {
            authUseCase.me()
        } catch (e: Exception) {
            null
        }
    }



    fun hasEnoughPoints(): Boolean {
        val user = _currentUser.value ?: return false
        val reward = _rewardSelected.value ?: return false

        return user.points != null && reward.points != null &&
                user.points!!.compareTo(reward.points!!) >= 0
    }

    fun getPointsDifference(): Long {
        val user = _currentUser.value ?: return 0L
        val reward = _rewardSelected.value ?: return 0L

        val userPoints = user.points ?: BigInteger.ZERO
        val rewardPoints = reward.points ?: BigInteger.ZERO

        val difference = rewardPoints - userPoints

        return difference.longValue()
    }



}