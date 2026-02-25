package com.amar.banktest.models

import androidx.annotation.Keep
import org.intellij.lang.annotations.Language

@Keep
data class Card(
    val id: String,
    val name: String,
    val clientName: String,
    val account: String,
    val iban: String,
    val currency: String,
    val avaliable: String, // Matches the typo in your JSON source
    val createdAt: String
)