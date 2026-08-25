package com.example.daggerlearning

import android.app.Application
import com.example.daggerlearning.di.component.AppComponent
import com.example.daggerlearning.di.component.DaggerAppComponent

class MyAPplication: Application() {


    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()

        appComponent =
            DaggerAppComponent.builder()
                .build()
    }
}