package com.startdown.sayuria.api

import com.startdown.sayuria.models.Auth
import com.startdown.sayuria.models.AuthRequest
import com.startdown.sayuria.models.BaseResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST

interface IAuthService {
    @POST(APIConstant.AUTH_ENDPOINT)
    suspend fun login(@Body authRequest: AuthRequest): Response<BaseResponse<Auth>>

    @GET(APIConstant.AUTH_ENDPOINT)
    suspend fun refresh(): Response<BaseResponse<Auth>>

    @DELETE(APIConstant.AUTH_ENDPOINT)
    suspend fun logout(): Response<BaseResponse<Auth>>
}