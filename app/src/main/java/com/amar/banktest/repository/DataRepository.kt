package com.amar.banktest.repository

import android.content.SharedPreferences
import com.amar.banktest.api.ApiService
import com.amar.banktest.api.TransactionApiService
import com.amar.banktest.models.Card
import com.amar.banktest.models.Resource
import com.amar.banktest.models.TransactionDetails
import com.amar.banktest.models.TransactionItem
import com.amar.banktest.models.User
import okio.IOException
import retrofit2.Response
import javax.inject.Inject

class DataRepository @Inject constructor(
    private val apiService: ApiService,
    private val transactionsApiService: TransactionApiService,
    private val prefs: SharedPreferences
) {

    suspend fun getUsers(): Resource<List<User>> = safeApiCall {
        apiService.getUsers()
    }

    suspend fun getCards(): Resource<List<Card>> = safeApiCall {
        apiService.getCards()
    }

    suspend fun getTransactions(): Resource<List<TransactionItem>> = safeApiCall {
        transactionsApiService.getTransactions()
    }

    suspend fun getTransactionDetails(): Resource<List<TransactionDetails>> = safeApiCall {
        transactionsApiService.getTransactionDetails()
    }

    fun getUserLogged(): Boolean {
        return prefs.getBoolean("logged", false)
    }

    fun setUserLogged(logged: Boolean) {
        prefs.edit().putBoolean("logged",logged).apply()
    }

    private suspend fun <T> safeApiCall(call: suspend () -> Response<T>): Resource<T> {
        return try {
            val response = call()
            if (response.isSuccessful) {
                // Return Success with body, handle null body case if necessary
                Resource.Success(response.body()!!)
            } else {
                when (response.code()) {
                    400 -> Resource.Error("Bad Request (400)")
                    403 -> Resource.Error("Forbidden (403) - Access Denied")
                    404 -> Resource.Error("Not Found (404)")
                    else -> Resource.Error("Server Error: ${response.code()}")
                }
            }
        } catch (e: IOException) {
            Resource.Error("Network Failure: Please check your internet connection.")
        } catch (e: Exception) {
            Resource.Error("Unexpected Error: ${e.localizedMessage}")
        }
    }
}