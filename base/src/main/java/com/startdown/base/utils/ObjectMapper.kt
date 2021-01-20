package com.startdown.base.utils

import com.google.gson.Gson
import com.google.gson.JsonElement
import java.util.*

object ObjectMapper {
    val gson: Gson = Gson()

    fun <T> mapToObject(map: Map<String, Any>, clazz: Class<T>): T{
        val jsonElement: JsonElement = gson.toJsonTree(map)
        return gson.fromJson(jsonElement, clazz)
    }
}