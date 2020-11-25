package com.startdown.sayuria.api

import com.startdown.sayuria.models.Auth
import com.startdown.sayuria.models.BaseResponse
import com.startdown.sayuria.models.Category
import retrofit2.Response
import retrofit2.http.GET

interface ICategoryService {
    @GET(APIConstant.CATEGORY_ENDPOINT)
    suspend fun all(): Response<BaseResponse<MutableList<Category>>>
}