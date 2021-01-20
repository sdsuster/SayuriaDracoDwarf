package com.startdown.driver.datastores

import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.utils.ErrorBodyPojo
import com.startdown.generalnetwork.utils.exceptions.ResponseException
import com.startdown.driver.api.IDriverAPI

class DriverRemoteDataStore(val driverService: IDriverAPI): IDriverDataStore {
    override suspend fun setStatus(status: Boolean): Auth.Driver? {
        val response = driverService.setStatus(status)
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = ErrorBodyPojo.create(response.errorBody())
        baseResponse.let{
            throw ResponseException(
                it.code,
                it.status,
                it.errors
            )
        }
    }
}