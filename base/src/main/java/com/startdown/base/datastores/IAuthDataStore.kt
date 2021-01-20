package com.startdown.base.datastores

import com.startdown.generalnetwork.model.Auth


interface IAuthDataStore {
    suspend fun login(email: String, password: String, notificationToken: String): Auth?
    suspend fun refresh(): Auth?
    suspend fun getAuthToken():String?
    suspend fun getNotificationToken():String?
    suspend fun setAuthToken(token: String)
    suspend fun setNotificationToken(token: String)
}