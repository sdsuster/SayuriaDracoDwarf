package com.startdown.sayuria.datastores.interfaces

import com.startdown.sayuria.models.Auth

interface IAuthDataStore {
    suspend fun login(email: String, password: String): Auth?
    suspend fun refresh(): Auth?
    suspend fun getAuthToken():String?
    suspend fun getNotificationToken():String?
    suspend fun setAuthToken(token: String)
    suspend fun setNotificationToken(token: String)
}