package com.startdown.base.api

import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.model.AuthRequest
import com.startdown.generalnetwork.model.BaseResponse
import retrofit2.Response
import retrofit2.http.*

interface IAuthService {
    @POST(APIConstant.AUTH_ENDPOINT)
    suspend fun login(@Body authRequest: AuthRequest): Response<BaseResponse<Auth>>

    @POST(APIConstant.NOTIFICATION_TOKEN)
    suspend fun setToken(@Query("token") token: String)

    @GET(APIConstant.AUTH_ENDPOINT)
    suspend fun refresh(): Response<BaseResponse<Auth>>

    @DELETE(APIConstant.AUTH_ENDPOINT)
    suspend fun logout(): Response<BaseResponse<Auth>>
}