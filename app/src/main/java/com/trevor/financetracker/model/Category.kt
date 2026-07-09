package com.trevor.financetracker.model

enum class Category(val displayName: String) {

    // Income Categories
    SALARY("Salary"),
    BONUS("Bonus"),
    GIFT("Gift"),
    REFUND("Refund"),
    INVESTMENT("Investment"),
    SIDE_HUSTLE("Side Hustle"),

    // Expense Categories
    FOOD("Food"),
    TRANSPORTATION("Transportation"),
    SHOPPING("Shopping"),
    BILLS("Bills"),
    HOUSING("Housing"),
    ENTERTAINMENT("Entertainment"),
    HEALTH("Health"),
    EDUCATION("Education"),
    INSURANCE("Insurance"),
    TRAVEL("Travel"),
    SUBSCRIPTIONS("Subscriptions"),

    OTHER("Other")
}