package com.trevor.financetracker.repository

import android.content.Context
import androidx.room.Room
import com.trevor.financetracker.database.FinanceDatabase
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.util.UUID

class TransactionRepository(context: Context) {

    private val database = Room.databaseBuilder(
        context.applicationContext,
        FinanceDatabase::class.java,
        "finance-database"
    ).build()

    private val transactionDao = database.transactionDao()

    val transactions: Flow<List<Transaction>> =
        transactionDao.getTransactions()

    suspend fun addTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction)
    }

    suspend fun updateTransaction(transaction: Transaction) {
        transactionDao.updateTransaction(transaction)
    }

    suspend fun deleteTransaction(transaction: Transaction) {
        transactionDao.deleteTransaction(transaction)
    }

    suspend fun getTransaction(id: String): Transaction? {
        return transactionDao.getTransaction(UUID.fromString(id))
    }

    suspend fun getTotalIncome(): Double {
        return transactions.first()
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }
    }

    suspend fun getTotalExpenses(): Double {
        return transactions.first()
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }
    }

    suspend fun getBalance(): Double {
        return getTotalIncome() - getTotalExpenses()
    }
}