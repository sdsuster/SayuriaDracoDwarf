package com.startdown.sayuria.datastores.local

import com.startdown.sayuria.datastores.interfaces.ICategoryDataStore
import com.startdown.sayuria.models.Category

class CategoryLocalDataStore: ICategoryDataStore {
    private var caches = mutableListOf<Category>()
    override suspend fun getAll(): MutableList<Category>? =
        if (caches.isNotEmpty()) caches else null

    override suspend fun addAll(sets: MutableList<Category>?) {
        sets?.let { caches = it }
    }

}