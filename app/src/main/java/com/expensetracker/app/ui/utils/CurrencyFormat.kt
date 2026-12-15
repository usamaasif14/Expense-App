package com.expensetracker.app.ui.utils

import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

fun pakistaniRupeeFormat(): NumberFormat = NumberFormat.getCurrencyInstance(Locale("en", "PK")).apply {
    currency = Currency.getInstance("PKR")
}