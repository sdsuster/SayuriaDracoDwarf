package com.startdown.generalnetwork.datastore

import com.startdown.generalnetwork.api.IDriverOrderAPI
import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction
import com.startdown.generalnetwork.utils.ErrorBodyPojo
import com.startdown.generalnetwork.utils.exceptions.ResponseException

class RemoteDriverOrderDataStore(val orderService: IDriverOrderAPI): IDriverOrderDataStore {
    override suspend fun confirm() {
        orderService.confirm()
    }

    override suspend fun currentOrder(): Transaction? {
        val res = orderService.get()
        if(res != null)
            return res.body()?.data

        val baseResponse = ErrorBodyPojo.create(res?.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }

    override suspend fun setStatus(
        id: String,
        status: Transaction.ShippingDetail.Status
    ): Transaction? {
        val res = orderService.setStatus(id, status)
        if(res != null)
            return res.body()?.data

        val baseResponse = ErrorBodyPojo.create(res?.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }

    override suspend fun updateDriverLocation(latLng: LatLng) {
        val res = orderService.updateDriverLocation(latLng)
        if(res != null)
            return

        val baseResponse = ErrorBodyPojo.create(res?.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }

    override suspend fun getHistory(): MutableList<Transaction>? {
        val res = orderService.getHistory()
        if(res != null)
            return res.body()?.data

        val baseResponse = ErrorBodyPojo.create(res?.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }
}