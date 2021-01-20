package com.startdown.generalnetwork.model

class BaseResponse<T>(
    val code: Int?,
    val status: String?,
    val errors: MutableMap<String, MutableList<String>>?,
    val data: T?
)