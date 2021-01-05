package com.startdown.base.utils

import com.google.gson.GsonBuilder
import com.startdown.base.models.BaseResponse
import okhttp3.ResponseBody
import java.lang.Exception


object ErrorBodyPojo {
    val gson = GsonBuilder().create()
    fun create(res: ResponseBody?): BaseResponse<*> {
        return try {
            gson.fromJson(res?.string(), BaseResponse::class.java)
        }catch (e: Exception){
            BaseResponse(null, null, null, null)
        }
    }
}