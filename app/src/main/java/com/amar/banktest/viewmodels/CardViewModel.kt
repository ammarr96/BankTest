package com.amar.banktest.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amar.banktest.models.Card
import com.amar.banktest.models.Resource
import com.amar.banktest.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _cards = MutableStateFlow<Resource<List<Card>>>(Resource.Loading)
    val cards: StateFlow<Resource<List<Card>>> = _cards.asStateFlow()

    fun fetchCards() {
        viewModelScope.launch {
            _cards.value = Resource.Loading
            _cards.value = repository.getCards()
        }
    }
}