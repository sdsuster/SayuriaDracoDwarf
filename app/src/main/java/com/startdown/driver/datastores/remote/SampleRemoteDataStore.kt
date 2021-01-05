package com.startdown.driver.datastores.remote

import com.startdown.driver.api.ISampleService
import com.startdown.driver.datastores.interfaces.ISampleDataStore
import com.startdown.driver.models.Sample

class SampleRemoteDataStore(private val sampleService: ISampleService): ISampleDataStore {
    override suspend fun getSets(): MutableList<Sample>? {
        val response = sampleService.getSets()
        if (response.isSuccessful) return response.body()?.sets

        throw Exception("Terjadi kesalahan saat melakukan request data, status error ${response.code()}")

    }

    override suspend fun addAll(sets: MutableList<Sample>?) {
        TODO("Not yet implemented")
    }

}