package com.startdown.driver.datastores

import com.startdown.generalnetwork.model.Auth

interface IDriverDataStore {
    suspend fun setStatus(status: Boolean): Auth.Driver?
}