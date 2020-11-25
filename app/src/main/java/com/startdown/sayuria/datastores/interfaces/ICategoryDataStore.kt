package com.startdown.sayuria.datastores.interfaces

import com.startdown.sayuria.models.Category

interface ICategoryDataStore {
    suspend fun getAll(): MutableList<Category>?
    suspend fun addAll(sets: MutableList<Category>?)
}