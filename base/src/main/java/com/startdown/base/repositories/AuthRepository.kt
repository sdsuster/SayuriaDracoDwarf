package com.startdown.base.repositories

import android.util.Log
import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.utils.Session
import com.startdown.base.datastores.IAuthDataStore
import com.startdown.generalnetwork.repository.BaseRepository

class AuthRepository private constructor(): BaseRepository<IAuthDataStore>() {

    suspend fun login(email:String, password: String, notificationToken: String): Auth? {

        val response = remoteDataStore?.login(email, password, notificationToken)

        fetchResponse(response!!)

        return response
    }

    suspend fun getAuthToken() = localDataStore?.getAuthToken()

    suspend fun updateNotificationToken(token: String){
        val tkn = getAuthToken()
        tkn?.let {
            remoteDataStore?.setAuthToken(token)
        }
    }

    suspend fun refresh(): Auth?{
        val authToken = localDataStore?.getAuthToken() ?: return null
        Session.authToken = authToken
        Log.d("Notif", authToken)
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