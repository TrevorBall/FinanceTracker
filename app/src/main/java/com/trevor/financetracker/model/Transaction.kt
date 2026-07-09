package com.trevor.financetracker.model

import java.time.LocalDate
import java.util.UUID

data class Transaction(
    val id: UUID = UUID.randomUUID(),

    var merchant: String,

    var note: String = "",

    var amount: Double,

    var category: Category,

    var type: TransactionType,

    var date: LocalDate
)