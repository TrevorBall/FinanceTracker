package com.trevor.financetracker.formatters

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object DateFormatter {

    private val formatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

    fun format(date: LocalDate): String {
        return date.format(formatter)
    }
}