package com.example.daggerlearning


import com.example.daggerlearning.data.User
import com.example.daggerlearning.data.remote.UserApi
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val userApi: UserApi
) {

    suspend fun getUsers(): List<User> {

        return userApi.getUsers()
    }
}