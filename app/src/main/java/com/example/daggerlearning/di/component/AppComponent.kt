package com.example.daggerlearning.di.component

import com.example.daggerlearning.data.remote.UserApi
import com.example.daggerlearning.di.module.NetworkModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        NetworkModule::class
    ]
)
interface AppComponent {

    fun userApi(): UserApi
}