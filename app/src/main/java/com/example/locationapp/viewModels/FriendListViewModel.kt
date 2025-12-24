package com.example.locationapp.viewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.locationapp.Model.AppUsers
import com.example.locationapp.repo.UserRepository

class FriendListViewModel(private val repo: UserRepository) : ViewModel() {

    val usersList = MutableLiveData<List<AppUsers>>()

    fun fetchUsers() {
        repo.getAllUsers { list ->
            usersList.value = list
        }
    }

    fun logout() {
        repo.logout()
    }
}