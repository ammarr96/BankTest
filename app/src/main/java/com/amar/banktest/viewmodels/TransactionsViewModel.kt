package com.amar.banktest.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amar.banktest.models.Card
import com.amar.banktest.models.Resource
import com.amar.banktest.models.TransactionDetails
import com.amar.banktest.models.TransactionItem
import com.amar.banktest.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _transactions = MutableStateFlow<Resource<List<TransactionItem>>>(Resource.Loading)
    val transactions: StateFlow<Resource<List<TransactionItem>>> = _transactions.asStateFlow()

    private val _transactionDetails = MutableStateFlow<Resource<List<TransactionDetails>>>(Resource.Loading)
    val transactionDetails: StateFlow<Resource<List<TransactionDetails>>> = _transactionDetails.asStateFlow()

    fun fetchTransactions() {
        viewModelScope.launch {
            _transactions.value = Resource.Loading
            _transactions.value = repository.getTransactions()
        }
    }

    fun fetchTransactionDetails() {
        viewModelScope.launch {
            _transactionDetails.value = Resource.Loading
            _transactionDetails.value = repository.getTransactionDetails()
        }
    }
}