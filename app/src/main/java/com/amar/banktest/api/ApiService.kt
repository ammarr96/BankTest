package com.amar.banktest.api

import com.amar.banktest.models.Card
import com.amar.banktest.models.TransactionItem
import com.amar.banktest.models.User
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("Dashboard")
    suspend fun getUsers(): Response<List<User>>

    @GET("Cards")
    suspend fun getCards(): Response<List<Card>>

}