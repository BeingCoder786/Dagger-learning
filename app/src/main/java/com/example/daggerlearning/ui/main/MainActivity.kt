package com.example.daggerlearning.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.daggerlearning.MyAPplication
import com.example.daggerlearning.data.local.DatabaseService
import com.example.daggerlearning.data.remote.UserApi
import com.example.daggerlearning.di.component.DaggerActivityComponent
import com.example.daggerlearning.di.module.ActivityModule
import com.example.daggerlearning.ui.theme.DaggerLearningTheme
import javax.inject.Inject
import javax.inject.Provider

class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory

   // @Inject
   // lateinit var viewModel: MainViewModel



    private val viewModel: MainViewModel by viewModels { viewModelFactory}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getDependencies()
        println("viewModel $viewModel")
        enableEdgeToEdge()
        setContent {
            DaggerLearningTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    private fun getDependencies() {

        val appComponent = (application as MyAPplication)
            .appComponent

        DaggerActivityComponent.builder()
            .appComponent(appComponent)
            .activityModule(ActivityModule(this))
            .build()
            .inject(this)
    }


}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DaggerLearningTheme {
        Greeting("Android")
    }
}
 //oneway by dagger Providers
/*

class ViewModelFactory @Inject constructor(
    private val mainViewModelProvider: Provider<MainViewModel>
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return mainViewModelProvider.get() as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}*/

//secondway
class ViewModelFactory @Inject constructor(
    private val databaseService: DatabaseService,
    private val userApi: UserApi
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            return MainViewModel(
                databaseService,
                userApi
            ) as T
        }

        throw IllegalArgumentException()
    }
}