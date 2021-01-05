package com.startdown.driver.repositories

import com.startdown.base.models.Auth
import com.startdown.base.repositories.BaseRepository
import com.startdown.driver.datastores.interfaces.IAuthDataStore
import com.startdown.driver.utils.Session

class AuthRepository private constructor(): BaseRepository<IAuthDataStore>() {

    suspend fun login(email:String, password: String): Auth? {

        val response = remoteDataStore?.login(email, password)

        fetchResponse(response!!)

        return response
    }

    suspend fun refresh(): Auth?{
        val authToken = localDataStore?.getAuthToken() ?: return null
        Session.authToken = authToken

        val response = remoteDataStore?.refresh()

        fetchResponse(response!!)
        return response

    }

    suspend fun fetchResponse(auth: Auth){
        auth.token?.let { localDataStore?.setAuthToken(it) }
        auth.notificationToken?.let { localDataStore?.setNotificationToken(it) }
        auth.let { Session.setSession(auth) }
    }


    companion object {
        val instance by lazy { AuthRepository() }
    }
}