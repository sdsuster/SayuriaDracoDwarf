package com.startdown.sayuria.datastores.remote

import android.util.Log
import com.startdown.sayuria.api.IAuthService
import com.startdown.sayuria.datastores.interfaces.IAuthDataStore
import com.startdown.sayuria.models.Auth
import com.startdown.sayuria.models.AuthRequest
import com.startdown.sayuria.utils.exceptions.ResponseException

class AuthRemoteDataStore(private val sampleService: IAuthService): IAuthDataStore {
    override suspend fun login(email: String, password: String): Auth? {

        val response = sampleService.login(AuthRequest(email, password))
        if (response.isSuccessful) return response.body()?.data

        Log.d("DEBUG",response.code().toString())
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