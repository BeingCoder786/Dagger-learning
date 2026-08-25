package com.example.daggerlearning.di.module

import com.example.daggerlearning.di.ActivityScope
import com.example.daggerlearning.ui.main.MainActivity
import dagger.Module
import dagger.Provides

@Module
class ActivityModule(
    private val activity: MainActivity
) {

    @Provides
    @ActivityScope
    fun provideActivity(): MainActivity {

        return activity
    }
}