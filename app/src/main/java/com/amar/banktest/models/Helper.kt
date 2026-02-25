package com.amar.banktest.models

import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class Helper {

    companion object {

        fun getMonthNameFromDateString(dateString: String): String {
            val zonedDateTime = ZonedDateTime.parse(dateString)
            return zonedDateTime.month.getDisplayName(java.time.format.TextStyle.FULL, Locale.ENGLISH)
        }

        fun formatDate(dateString: String): String {
            val zonedDateTime = ZonedDateTime.parse(dateString)
            // 2. Define your desired pattern
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            // 3. Format and return
            return zonedDateTime.format(formatter)
        }

    }
}