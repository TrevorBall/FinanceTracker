package com.trevor.financetracker.model

import java.time.LocalDate
import java.util.UUID
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(

    @PrimaryKey
    val id: UUID = UUID.randomUUID(),

    val merchant: String,
    val note: String,
    val amount: Double,
    val category: Category,
    val type: TransactionType,
    val date: LocalDate
)