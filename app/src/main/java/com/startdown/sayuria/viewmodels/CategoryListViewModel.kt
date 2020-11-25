package com.startdown.sayuria.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.startdown.sayuria.models.Auth
import com.startdown.sayuria.models.Category
import com.startdown.sayuria.repositories.CategoryRepository
import com.startdown.sayuria.utils.exceptions.ResponseException
import kotlinx.coroutines.launch

class CategoryListViewModel(val categoryRepository: CategoryRepository): ViewModel() {
    private val mViewState = MutableLiveData<CategoryListViewState>().apply {
        value = CategoryListViewState(
            loading = true
        )
    }

    val viewState: LiveData<CategoryListViewState>
        get() = mViewState

    init {
        getAll()
    }
    fun getAll() = viewModelScope.launch {
        try {
            val data = categoryRepository.getAll()
            mViewState.value = mViewState.value?.copy(loading = false, error = null, data = data)
        }catch (ex: ResponseException){
            mViewState.value = mViewState.value?.copy(loading = false, error = ex, data = null)
        }
    }
}

data class CategoryListViewState(
    var loading: Boolean = false,
    var error: ResponseException? = null,
    var data: MutableList<Category>? = null
)