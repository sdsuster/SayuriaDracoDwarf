package com.startdown.driver.repositories

import com.startdown.base.repositories.BaseRepository
import com.startdown.driver.datastores.interfaces.ISampleDataStore
import com.startdown.driver.models.Sample

class SampleRepository private constructor() : BaseRepository<ISampleDataStore>() {


    suspend fun getSets(): MutableList<Sample>? {
        val cache = localDataStore?.getSets()
        if (cache != null) return cache
        val response = remoteDataStore?.getSets()
        localDataStore?.addAll(response)
        return response
    }


    companion object {
        val instance by lazy { SampleRepository() }
    }
}