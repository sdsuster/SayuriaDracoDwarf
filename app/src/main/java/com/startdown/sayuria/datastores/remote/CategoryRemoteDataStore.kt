package com.startdown.sayuria.datastores.remote

import com.startdown.sayuria.api.ICategoryService
import com.startdown.sayuria.datastores.interfaces.ICategoryDataStore
import com.startdown.sayuria.models.AuthRequest
import com.startdown.sayuria.models.Category
import com.startdown.sayuria.utils.exceptions.ResponseException

class CategoryRemoteDataStore(private val categoryService: ICategoryService): ICategoryDataStore {
    override suspend fun getAll(): MutableList<Category>? {

        val response = categoryService.all()
        if (response.isSuccessful) return response.body()?.data

        val baseResponse = response.body()
        throw ResponseException(baseResponse?.code, baseResponse?.status, baseResponse?.errors)
    }

    override suspend fun addAll(sets: MutableList<Category>?) {
        TODO("Not yet implemented")
    }
}