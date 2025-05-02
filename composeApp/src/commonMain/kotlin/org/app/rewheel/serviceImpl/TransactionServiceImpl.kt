package org.app.rewheel.serviceImpl

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.app.rewheel.models.Transaction
import org.app.rewheel.service.TransactionService

class TransactionServiceImpl : TransactionService {
    override suspend fun getTransactionByUUID(uuid: String): Transaction {
        TODO("Not yet implemented")
    }

    override suspend fun allTransactions(): List<Transaction> {
        TODO("Not yet implemented")
    }

    override suspend fun getTransactionsByPoints(points: BigInteger): List<Transaction> {
        TODO("Not yet implemented")
    }

    override suspend fun createTransaction(transaction: Transaction): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun updateTransaction(transaction: Transaction): Boolean {
        TODO("Not yet implemented")
    }

    override suspend fun deleteTransaction(uuid: String): Boolean {
        TODO("Not yet implemented")
    }
}