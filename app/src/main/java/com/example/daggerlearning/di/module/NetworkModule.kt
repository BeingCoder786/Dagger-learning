package com.example.daggerlearning.di.module
import com.example.daggerlearning.data.remote.UserApi
import com.example.daggerlearning.di.BaseUrl
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
class NetworkModule {

    @Provides
    @Singleton
    @BaseUrl
    fun provideBaseUrl(): String {

        return "https://jsonplaceholder.typicode.com/"
    }

    @Provides
    @Singleton
    fun provideRetrofit(
        @BaseUrl baseUrl: String
    ): Retrofit {

        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideUserApi(
        retrofit: Retrofit
    ): UserApi {

        return retrofit.create(UserApi::class.java)
    }
}