package com.trevor.financetracker.viewmodel

import androidx.lifecycle.ViewModel
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.repository.TransactionRepository
import kotlinx.coroutines.flow.StateFlow

class TransactionViewModel : ViewModel() {

    val transactions: StateFlow<List<Transaction>> =
        TransactionRepository.transactions

    val balance: Double
        get() = TransactionRepository.getBalance()

    val totalIncome: Double
        get() = TransactionRepository.getTotalIncome()

    val totalExpenses: Double
        get() = TransactionRepository.getTotalExpenses()

    fun addTransaction(transaction: Transaction) {
        TransactionRepository.addTransaction(transaction)
    }

    fun updateTransaction(transaction: Transaction) {
        TransactionRepository.updateTransaction(transaction)
    }

    fun deleteTransaction(transaction: Transaction) {
        TransactionRepository.deleteTransaction(transaction)
    }

    fun getTransaction(id: String): Transaction? {
        return TransactionRepository.getTransaction(id)
    }
}