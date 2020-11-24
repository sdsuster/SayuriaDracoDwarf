package com.startdown.sayuria.datastores.repositories

import com.startdown.sayuria.datastores.interfaces.ISampleDataStore
import com.startdown.sayuria.datastores.local.SampleLocalDataStore
import com.startdown.sayuria.datastores.remote.SampleRemoteDataStore
import com.startdown.sayuria.models.Sample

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