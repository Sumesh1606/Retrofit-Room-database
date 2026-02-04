package com.example.usersyncapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.usersyncapp.data.model.User
import kotlinx.coroutines.launch

class UserViewModel(private val repository: UserRepository) : ViewModel(){

    val user: LiveData<List<User>> = repository.users

    fun fetchUsers(){
        viewModelScope.launch {
            repository.refreshUser()
        }
    }
}

