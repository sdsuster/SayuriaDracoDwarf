package com.startdown.driver.datastores.interfaces

import com.startdown.driver.models.Sample

interface ISampleDataStore {
    suspend fun getSets(): MutableList<Sample>?
    suspend fun addAll(sets: MutableList<Sample>?)
}