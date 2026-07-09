package com.trevor.financetracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.repository.TransactionRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {

    private val transactionRepository =
        TransactionRepository(application)

    val transactions: StateFlow<List<Transaction>> =
        transactionRepository.transactions.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    val balance: Double
        get() = transactions.value
            .filter { it.type == com.trevor.financetracker.model.TransactionType.INCOME }
            .sumOf { it.amount } -
                transactions.value
                    .filter { it.type == com.trevor.financetracker.model.TransactionType.EXPENSE }
                    .sumOf { it.amount }

    val totalIncome: Double
        get() = transactions.value
            .filter { it.type == com.trevor.financetracker.model.TransactionType.INCOME }
            .sumOf { it.amount }

    val totalExpenses: Double
        get() = transactions.value
            .filter { it.type == com.trevor.financetracker.model.TransactionType.EXPENSE }
            .sumOf { it.amount }

    fun getTransaction(id: String): Transaction? {
        return transactions.value.find {
            it.id.toString() == id
        }
    }

    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionRepository.addTransaction(transaction)
        }
    }

    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionRepository.updateTransaction(transaction)
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionRepository.deleteTransaction(transaction)
        }
    }
}