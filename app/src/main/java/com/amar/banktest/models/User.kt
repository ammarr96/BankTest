package com.amar.banktest.models

import androidx.annotation.Keep

@Keep
data class User(
    val name: String,
    val avatar: String,
    val country: String,
    val street: String,
    val id: String
)
