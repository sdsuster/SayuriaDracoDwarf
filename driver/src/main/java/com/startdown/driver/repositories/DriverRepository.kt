package com.startdown.driver.repositories

import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.utils.Session
import com.startdown.driver.datastores.IDriverDataStore
import com.startdown.generalnetwork.repository.BaseRepository

class DriverRepository private constructor(): BaseRepository<IDriverDataStore>() {
    suspend fun setStatus(status: Boolean): Auth.Driver?{
        val res =  remoteDataStore?.setStatus(status)
        res?.let {
            Session.driver = it
        }
        return res
    }
    fun getDriver() : Auth.Driver? = Session.driver

    companion object{
        val instance by lazy { DriverRepository() }
    }
}