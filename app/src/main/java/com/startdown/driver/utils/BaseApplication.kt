package com.startdown.driver.utils

import android.app.Application
import com.startdown.driver.R
import com.startdown.driver.api.APIProvider
import com.startdown.base.datastores.AuthLocalDataStore
import com.startdown.base.datastores.AuthRemoteDataStore
import com.startdown.base.repositories.AuthRepository
import com.startdown.driver.api.DriverAPIProvider.DRIVER_SERVICE
import com.startdown.driver.datastores.DriverRemoteDataStore
import com.startdown.driver.repositories.DriverRepository
import com.startdown.generalnetwork.api.DriverOrderAPIProvider.DRIVER_API_INSTANCE
import com.startdown.generalnetwork.datastore.RemoteDriverOrderDataStore
import com.startdown.generalnetwork.repository.DriverOrderRepository

class BaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()


        val authService = APIProvider.AuthService
        AuthRepository.instance.apply {
            init(
                AuthLocalDataStore(
                baseContext.getSharedPreferences(getString(R.string.PREFERENCE_KEY), MODE_PRIVATE)
            ), AuthRemoteDataStore(authService)
            )
        }

        DriverRepository.instance.apply {
            init(null, DriverRemoteDataStore(DRIVER_SERVICE))
        }
        DriverOrderRepository.instance.apply {
            init(null, RemoteDriverOrderDataStore(DRIVER_API_INSTANCE))
        }
    }
}