package org.app.rewheel.viewmodels

import androidx.lifecycle.ViewModel
import org.app.rewheel.config.HttpClientProvider
import org.app.rewheel.models.Business
import org.app.rewheel.models.Reward
import org.app.rewheel.models.Transaction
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

    private val businessUseCase = BusinessUseCase(businessService)
    private val rewardUseCase = RewardUseCase(rewardService)
    private val transactionUseCase = TransactionUseCase(transactionService, AuthUseCase(authService))

    suspend fun getAllBusiness(): List<Business> {
        return businessUseCase.getAll()
    }
    suspend fun getAllRewards(): List<Reward> {
        return rewardUseCase.getAllRewards()
    }
    suspend fun getRewardByUUID(uuid: String): Reward {
        return rewardUseCase.getRewardByUUID(uuid)
    }
    suspend fun getMyTransactionByUUID(): Transaction {
        return transactionUseCase.getTransactionByUserUUID()
    }

}