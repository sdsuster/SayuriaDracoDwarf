package com.startdown.sayuria.datastores.local

import com.startdown.sayuria.datastores.interfaces.ISampleDataStore
import com.startdown.sayuria.models.Sample

class SampleLocalDataStore : ISampleDataStore {
    private var caches = mutableListOf<Sample>()
    override suspend fun getSets(): MutableList<Sample>? =
        if (caches.isNotEmpty()) caches else null


    override suspend fun addAll(sets: MutableList<Sample>?) {
        sets?.let { caches = it }
    }
}