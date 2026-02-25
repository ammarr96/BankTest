package com.amar.banktest.api

import com.amar.banktest.models.Card
import com.amar.banktest.models.TransactionDetails
import com.amar.banktest.models.TransactionItem
import com.amar.banktest.models.User
import retrofit2.Response
import retrofit2.http.GET

interface TransactionApiService {

    @GET("Transactions")
    suspend fun getTransactions(): Response<List<TransactionItem>>

    @GET("TransactionDetail")
    suspend fun getTransactionDetails(): Response<List<TransactionDetails>>

}