package com.example.daggerlearning.data.remote

import com.example.daggerlearning.data.User
import retrofit2.http.GET


interface UserApi {

    @GET("users")
    suspend fun getUsers(): List<User>
}