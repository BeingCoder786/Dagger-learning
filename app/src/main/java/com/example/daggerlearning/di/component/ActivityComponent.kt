package com.example.daggerlearning.di.component


import com.example.daggerlearning.di.ActivityScope
import com.example.daggerlearning.di.module.ActivityModule
import com.example.daggerlearning.ui.main.MainActivity
import com.example.daggerlearning.ui.main.ViewModelFactory
import dagger.Component

@ActivityScope
@Component(dependencies = [AppComponent::class], modules = [ActivityModule::class]
)
interface ActivityComponent {
    fun inject(activity: MainActivity)

   // fun viewModelFactory(): ViewModelFactory

}