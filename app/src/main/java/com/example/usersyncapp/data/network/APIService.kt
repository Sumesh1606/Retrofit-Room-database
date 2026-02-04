package com.example.usersyncapp.data.network

import com.example.usersyncapp.data.model.User
import retrofit2.http.GET

interface APIService {
    @GET("users")
    suspend fun getUsers() : List<User>

}