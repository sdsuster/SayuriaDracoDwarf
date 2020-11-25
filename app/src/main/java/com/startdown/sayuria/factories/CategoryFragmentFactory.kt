package com.startdown.sayuria.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.repositories.CategoryRepository
import com.startdown.sayuria.viewmodels.CategoryListViewModel
import com.startdown.sayuria.viewmodels.SampleViewModel

class CategoryFragmentFactory(private val categoryRepository: CategoryRepository) : ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CategoryListViewModel::class.java))
            return CategoryListViewModel(categoryRepository) as T
        throw IllegalArgumentException()
    }

}