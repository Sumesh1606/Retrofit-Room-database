package com.example.usersyncapp.viewmodel

import com.example.usersyncapp.data.local.UserDao
import com.example.usersyncapp.data.network.APIService

class UserRepository(
    private val api: APIService,
    private val dao: UserDao
) {

    val users = dao.getAllUsers()

    suspend fun refreshUser(){
        val remoteUser = api.getUsers()
        remoteUser.forEach { dao.insertUser(it) }
    }
}