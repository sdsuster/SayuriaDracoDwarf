package com.startdown.sayuria.datastores.local

import android.content.SharedPreferences
import com.startdown.sayuria.datastores.interfaces.IAuthDataStore
import com.startdown.sayuria.models.Auth

class AuthLocalDataStore(var sharedPreference: SharedPreferences): IAuthDataStore {
    private val AUTH_TOKEN_PREFERENCE_KEY = "token"
    private val NOTIFICATION_TOKEN_PREFERENCE_KEY = "notif_token"

    private var authToken:String? = null
    private var notificationToken:String? = null

    override suspend fun login(email: String, password: String): Auth? {
        TODO("Not yet implemented")
    }

    override suspend fun refresh(): Auth? {
        TODO("Not yet implemented")
    }

    override suspend fun getAuthToken(): String? {
        if(authToken == null)
            authToken = sharedPreference.getString(AUTH_TOKEN_PREFERENCE_KEY, null)

        return authToken
    }

    override suspend fun getNotificationToken(): String? {
        if(notificationToken == null)
            notificationToken = sharedPreference.getString(NOTIFICATION_TOKEN_PREFERENCE_KEY, null)

        return notificationToken
    }

    override suspend fun setAuthToken(token: String) {
//        authToken = token
//        sharedPreference.edit().putString(AUTH_TOKEN_PREFERENCE_KEY, authToken).apply()
    }

    override suspend fun setNotificationToken(token: String) {
        notificationToken = token
        sharedPreference.edit().putString(NOTIFICATION_TOKEN_PREFERENCE_KEY, notificationToken).apply()
    }
}