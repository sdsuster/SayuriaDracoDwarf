package com.startdown.driver.datastores.local

import com.startdown.driver.datastores.interfaces.ISampleDataStore
import com.startdown.driver.models.Sample

class SampleLocalDataStore : ISampleDataStore {
    private var caches = mutableListOf<Sample>()
    override suspend fun getSets(): MutableList<Sample>? =
        if (caches.isNotEmpty()) caches else null


    override suspend fun addAll(sets: MutableList<Sample>?) {
        sets?.let { caches = it }
    }
}