package com.amar.banktest.models

import androidx.annotation.Keep

@Keep
data class MenuItem (
    var id: Int,
    var title: String,
    var resource: Int
)
