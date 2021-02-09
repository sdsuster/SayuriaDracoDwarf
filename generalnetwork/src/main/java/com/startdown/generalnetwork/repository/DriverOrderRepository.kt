package com.startdown.generalnetwork.repository

import com.startdown.generalnetwork.datastore.IDriverOrderDataStore
import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction

class DriverOrderRepository private constructor(): BaseRepository<IDriverOrderDataStore>() {
    suspend fun confirm(){
        remoteDataStore?.confirm()
    }
    suspend fun getCurrentOrder() = remoteDataStore?.currentOrder()
    suspend fun setStatus(id: String, status: Transaction.ShippingDetail.Status) = remoteDataStore?.setStatus(id, status)
    suspend fun updateDriverLocation(latLng: LatLng) = remoteDataStore?.updateDriverLocation(latLng)
    suspend fun getHistory() = remoteDataStore?.getHistory()

    companion object{
        val instance by lazy { DriverOrderRepository() }
    }
}