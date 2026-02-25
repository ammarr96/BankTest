package com.amar.banktest.models

import androidx.annotation.Keep

@Keep
data class TransactionItem(
    val id: String,
    val amount: String,
    val currency: String,
    val description: String,
    val type: String,
    val createdAt: String
)