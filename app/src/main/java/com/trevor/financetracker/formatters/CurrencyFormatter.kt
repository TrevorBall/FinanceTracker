package com.trevor.financetracker.formatters

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {

    private val currencyFormat = NumberFormat.getCurrencyInstance(Locale.US)

    fun format(amount: Double): String {
        return currencyFormat.format(amount)
    }
}