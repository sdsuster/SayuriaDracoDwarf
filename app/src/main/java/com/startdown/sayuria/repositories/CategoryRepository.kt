package com.startdown.sayuria.repositories

import com.startdown.sayuria.datastores.interfaces.ICategoryDataStore
import com.startdown.sayuria.models.Category

class CategoryRepository private constructor(): BaseRepository<ICategoryDataStore>() {
    suspend fun getAll(): MutableList<Category>?{
        val cache = localDataStore?.getAll()
        if (cache != null) return cache
        val response = remoteDataStore?.getAll()
        localDataStore?.addAll(response)
        return response
    }

    companion object{
        val instance by lazy { CategoryRepository() }
    }
}