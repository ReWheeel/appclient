package org.app.rewheel.service

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Transaction

interface TransactionService {
    suspend fun getTransactionByUUID(uuid: String): Transaction
    suspend fun allTransactions(): List<Transaction>
    suspend fun getTransactionsByPoints(points: BigInteger): List<Transaction>

    suspend fun createTransaction(transaction: Transaction): Boolean
    suspend fun updateTransaction(transaction: Transaction): Boolean
    suspend fun deleteTransaction(uuid: String): Boolean

    suspend fun getTransactionByUserUUID(uuid: String): List<Transaction>
    suspend fun getTransactionByRewardUUID(uuid: String): Transaction


}