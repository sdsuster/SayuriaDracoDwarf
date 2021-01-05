package com.startdown.driver.datastores.remote

import com.startdown.base.models.Auth
import com.startdown.base.models.AuthRequest
import com.startdown.driver.api.IAuthService
import com.startdown.driver.datastores.interfaces.IAuthDataStore
import com.startdown.driver.utils.exceptions.ResponseException

class AuthRemoteDataStore(private val sampleService: IAuthService): IAuthDataStore {
    override suspend fun login(email: String, password: String): Auth? {

        val response = sampleService.login(AuthRequest(email, password))
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = response.body()
        throw ResponseException(baseResponse?.code, baseResponse?.status, baseResponse?.errors)
    }

    override suspend fun refresh(): Auth? {
        val response = sampleService.refresh()
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = response.body()
        throw ResponseException(baseResponse?.code, baseResponse?.status, baseResponse?.errors)

    }

    override suspend fun getAuthToken(): String? {
        TODO("Not yet implemented")
    }

    override suspend fun getNotificationToken(): String? {
        TODO("Not yet implemented")
    }

    override suspend fun setAuthToken(token: String) {
        TODO("Not yet implemented")
    }

    override suspend fun setNotificationToken(token: String) {
        TODO("Not yet implemented")
    }

}