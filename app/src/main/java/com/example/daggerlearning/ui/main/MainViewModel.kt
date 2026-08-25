package com.example.daggerlearning.ui.main

import androidx.lifecycle.ViewModel
import com.example.daggerlearning.data.local.DatabaseService
import com.example.daggerlearning.data.remote.UserApi
import com.example.daggerlearning.di.ActivityScope
import javax.inject.Inject

@ActivityScope
class MainViewModel @Inject constructor(
    private var databaseService: DatabaseService,
    private var networkService: UserApi
) : ViewModel() {

}