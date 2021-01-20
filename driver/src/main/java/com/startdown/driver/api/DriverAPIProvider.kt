package com.startdown.driver.api

import com.startdown.generalnetwork.utils.RetrofitApp

object DriverAPIProvider {
    val DRIVER_SERVICE = RetrofitApp.client.create(IDriverAPI::class.java)
}