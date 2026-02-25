package com.amar.banktest.models

import androidx.annotation.Keep

@Keep
data class CategoryItem(
    var title: String,
    var is_selected: Boolean
)