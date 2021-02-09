package com.startdown.generalnetwork.datastore

import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction

interface IDriverOrderDataStore {
    suspend fun confirm()
    suspend fun currentOrder(): Transaction?
    suspend fun setStatus(id: String, status: Transaction.ShippingDetail.Status): Transaction?
    suspend fun updateDriverLocation(latLng: LatLng)
    suspend fun getHistory(): MutableList<Transaction>?
}