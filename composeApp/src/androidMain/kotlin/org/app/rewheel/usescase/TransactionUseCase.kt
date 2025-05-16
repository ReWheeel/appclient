package org.app.rewheel.usescase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Transaction
import org.app.rewheel.service.TransactionService

class TransactionUseCase(
    private val transactionService: TransactionService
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

    suspend fun createTransaction(transaction: Transaction): Boolean {
        return transactionService.createTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: Transaction): Boolean {
        return transactionService.updateTransaction(transaction)
    }

    suspend fun deleteTransaction(uuid: String): Boolean {
        return transactionService.deleteTransaction(uuid)
    }

    suspend fun getTransactionByUserUUID(uuid: String): Transaction {
        return transactionService.getTransactionByUserUUID(uuid)
    }
    suspend fun getTransactionByRewardUUID(uuid: String): Transaction {
        return transactionService.getTransactionByRewardUUID(uuid)
    }
}