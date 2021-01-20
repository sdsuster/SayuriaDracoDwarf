package com.startdown.generalnetwork.api

import com.startdown.generalnetwork.utils.RetrofitApp

object DriverOrderAPIProvider {
    val DRIVER_API_INSTANCE = RetrofitApp.client.create(IDriverOrderAPI::class.java)
}