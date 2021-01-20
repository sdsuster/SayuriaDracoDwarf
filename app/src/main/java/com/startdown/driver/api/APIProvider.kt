package com.startdown.driver.api

import com.startdown.base.api.IAuthService
import com.startdown.generalnetwork.utils.RetrofitApp

object APIProvider {
    val AuthService = RetrofitApp.client.create(IAuthService::class.java)
    val SampleService = RetrofitApp.client.create(ISampleService::class.java)
}