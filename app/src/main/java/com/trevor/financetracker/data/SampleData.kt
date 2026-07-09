package com.trevor.financetracker.data

import com.trevor.financetracker.model.Category
import com.trevor.financetracker.model.Transaction
import com.trevor.financetracker.model.TransactionType
import java.time.LocalDate

object SampleData {

    val transactions = listOf(

        Transaction(
            merchant = "SCC Payroll",
            note = "Weekly paycheck",
            amount = 850.00,
            category = Category.SALARY,
            type = TransactionType.INCOME,
            date = LocalDate.of(2026, 7, 6)
        ),

        Transaction(
            merchant = "Starbucks",
            note = "Coffee before class",
            amount = 5.29,
            category = Category.FOOD,
            type = TransactionType.EXPENSE,
            date = LocalDate.of(2026, 7, 6)
        ),

        Transaction(
            merchant = "Shell",
            note = "Filled up the truck",
            amount = 42.17,
            category = Category.TRANSPORTATION,
            type = TransactionType.EXPENSE,
            date = LocalDate.of(2026, 7, 5)
        ),

        Transaction(
            merchant = "Walmart",
            note = "Groceries",
            amount = 95.61,
            category = Category.SHOPPING,
            type = TransactionType.EXPENSE,
            date = LocalDate.of(2026, 7, 4)
        )
    )
}