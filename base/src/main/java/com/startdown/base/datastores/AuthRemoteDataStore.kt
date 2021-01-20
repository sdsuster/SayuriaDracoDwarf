package com.startdown.base.datastores

import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.model.AuthRequest
import com.startdown.generalnetwork.utils.ErrorBodyPojo
import com.startdown.generalnetwork.utils.exceptions.ResponseException
import com.startdown.base.api.IAuthService

class AuthRemoteDataStore(private val sampleService: IAuthService): IAuthDataStore {
    override suspend fun login(email: String, password: String, notificationToken: String): Auth? {
        val response = sampleService.login(AuthRequest(email, password, notificationToken))
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = ErrorBodyPojo.create(response.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }

    override suspend fun refresh(): Auth? {
        val response = sampleService.refresh()
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = ErrorBodyPojo.create(response.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }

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
        sampleService.setToken(token)
    }

}