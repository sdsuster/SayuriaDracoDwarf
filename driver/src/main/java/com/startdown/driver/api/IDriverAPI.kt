package com.startdown.driver.api

import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.model.BaseResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface IDriverAPI {
    @POST(APIConstant.DRIVER_STATUS_ENDPOINT)
    suspend fun setStatus(@Query("status") status: Boolean): Response<BaseResponse<Auth.Driver>>
    @GET(APIConstant.AUTH_ENDPOINT)
    suspend fun refresh(): Response<BaseResponse<Auth>>
}