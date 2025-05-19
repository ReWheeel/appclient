package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Reward
import org.app.rewheel.models.Transaction
import org.app.rewheel.models.User
import org.app.rewheel.service.TransactionService

class TransactionUseCase(
    private val transactionService: TransactionService,
    private val authUseCase: AuthUseCase
) {
    suspend fun getTransactionByUUID(uuid: String): Transaction {
        return transactionService.getTransactionByUUID(uuid)
    }

    suspend fun allTransactions(): List<Transaction> {
        return transactionService.allTransactions()
    }

    suspend fun getTransactionsByPoints(points: BigInteger): List<Transaction> {
        return transactionService.getTransactionsByPoints(points)
    }

    suspend fun createTransaction(reward: Reward): Boolean {
        val user: User = authUseCase.me()
        val transaction = Transaction(
            user = user,
            reward = reward,
            points = reward.points,
        )
        return transactionService.createTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: Transaction): Boolean {
        return transactionService.updateTransaction(transaction)
    }

    suspend fun deleteTransaction(uuid: String): Boolean {
        return transactionService.deleteTransaction(uuid)
    }

    suspend fun getTransactionByUserUUID(): List<Transaction> {
        val user = authUseCase.me()
        return transactionService.getTransactionByUserUUID(user.uuid)
    }
    suspend fun getTransactionByRewardUUID(uuid: String): Transaction {
        return transactionService.getTransactionByRewardUUID(uuid)
    }
}