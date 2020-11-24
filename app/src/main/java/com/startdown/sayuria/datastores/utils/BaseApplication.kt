package com.startdown.sayuria.datastores.utils

import android.app.Application
import com.startdown.sayuria.datastores.local.SampleLocalDataStore
import com.startdown.sayuria.datastores.remote.SampleRemoteDataStore
import com.startdown.sayuria.datastores.repositories.SampleRepository

class BaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val sampleService = RetrofitApp.SAMPLE_SERVICE
        SampleRepository.instance.apply {
            init(SampleLocalDataStore(), SampleRemoteDataStore(sampleService))
        }

    }
}