package com.amar.banktest.models

import androidx.annotation.Keep

@Keep
data class TransactionDetails(
    val id: String,
    val name: String,
    val street: String,
    val city: String,
    val phone: String,
    val amount: String,
    val transactionId: String,
    val transactionDate: String,
    val createdAt: String
)