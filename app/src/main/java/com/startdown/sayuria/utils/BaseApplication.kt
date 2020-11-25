package com.startdown.sayuria.utils

import android.app.Application
import android.content.Context
import com.startdown.sayuria.R
import com.startdown.sayuria.datastores.local.AuthLocalDataStore
import com.startdown.sayuria.datastores.local.CategoryLocalDataStore
import com.startdown.sayuria.datastores.local.SampleLocalDataStore
import com.startdown.sayuria.datastores.remote.AuthRemoteDataStore
import com.startdown.sayuria.datastores.remote.CategoryRemoteDataStore
import com.startdown.sayuria.datastores.remote.SampleRemoteDataStore
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.repositories.CategoryRepository
import com.startdown.sayuria.repositories.SampleRepository

class BaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val sampleService = RetrofitApp.SAMPLE_SERVICE
        SampleRepository.instance.apply {
            init(SampleLocalDataStore(), SampleRemoteDataStore(sampleService))
        }

        val authService = RetrofitApp.AUTH_SERVICE
        AuthRepository.instance.apply {
            init(AuthLocalDataStore(
                baseContext.getSharedPreferences(getString(R.string.PREFERENCE_KEY), Context.MODE_PRIVATE)
            ), AuthRemoteDataStore(authService))
        }


        val categoryService = RetrofitApp.CATEGORY_SERVICE
        CategoryRepository.instance.apply {
            init(CategoryLocalDataStore(), CategoryRemoteDataStore(categoryService))
        }

    }
}