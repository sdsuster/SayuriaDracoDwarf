package com.startdown.sayuria.datastores.interfaces

import com.startdown.sayuria.models.Sample

interface ISampleDataStore {
    suspend fun getSets(): MutableList<Sample>?
    suspend fun addAll(sets: MutableList<Sample>?)
}