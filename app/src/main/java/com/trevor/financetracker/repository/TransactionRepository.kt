package com.trevor.financetracker.repository

import com.trevor.financetracker.data.SampleData
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.model.TransactionType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object TransactionRepository {

    private val _transactions =
        MutableStateFlow(SampleData.transactions.toList())

    val transactions: StateFlow<List<Transaction>> =
        _transactions.asStateFlow()

    fun addTransaction(transaction: Transaction) {
        _transactions.value = _transactions.value + transaction
    }

    fun updateTransaction(updatedTransaction: Transaction) {
        _transactions.value =
            _transactions.value.map {
                if (it.id == updatedTransaction.id)
                    updatedTransaction
                else
                    it
            }
    }

    fun deleteTransaction(transaction: Transaction) {
        _transactions.value =
            _transactions.value.filter {
                it.id != transaction.id
            }
    }

    fun getTotalIncome(): Double =
        _transactions.value
            .filter { it.type == TransactionType.INCOME }
            .sumOf { it.amount }

    fun getTotalExpenses(): Double =
        _transactions.value
            .filter { it.type == TransactionType.EXPENSE }
            .sumOf { it.amount }

    fun getBalance(): Double =
        getTotalIncome() - getTotalExpenses()

    fun getTransaction(id: String): Transaction? {
        return _transactions.value.find {
            it.id.toString() == id
        }
    }

}