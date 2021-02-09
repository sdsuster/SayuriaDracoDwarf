package com.startdown.generalnetwork.api

import com.startdown.generalnetwork.model.BaseResponse
import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface IDriverOrderAPI {
    @POST(APIConstant.DRIVER_ORDER)
    suspend fun confirm(): Response<BaseResponse<Any>>?
    @GET(APIConstant.DRIVER_ORDER)
    suspend fun get(): Response<BaseResponse<Transaction>>?
    @POST(APIConstant.DRIVER_ORDER+"/shipping/{id}/{status}")
    suspend fun setStatus(@Path("id") id: String,@Path("status") status: Transaction.ShippingDetail.Status): Response<BaseResponse<Transaction>>?
    @POST(APIConstant.DRIVER_ORDER+"/position")
    suspend fun updateDriverLocation(@Body latLng: LatLng): Response<BaseResponse<Any>>?
    @GET(APIConstant.DRIVER_ORDER+"/history")
    suspend fun getHistory(): Response<BaseResponse<MutableList<Transaction>>>?
}