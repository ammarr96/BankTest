package com.amar.banktest.viewmodels

import androidx.lifecycle.ViewModel
import com.amar.banktest.models.Resource
import androidx.lifecycle.viewModelScope
import com.amar.banktest.models.User
import com.amar.banktest.repository.DataRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repository: DataRepository
) : ViewModel() {

    private val _users = MutableStateFlow<Resource<List<User>>>(Resource.Loading)
    val users: StateFlow<Resource<List<User>>> = _users.asStateFlow()

    fun fetchUsers() {
        viewModelScope.launch {
            _users.value = Resource.Loading
            _users.value = repository.getUsers()
        }
    }

    fun logOutUser() {
        repository.setUserLogged(false)
    }
}