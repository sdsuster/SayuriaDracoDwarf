package com.startdown.driver.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.utils.exceptions.ResponseException
import com.startdown.base.repositories.AuthRepository
import kotlinx.coroutines.launch

class SplashViewModel(private val authRepository: AuthRepository):ViewModel(){
    private val mViewState = MutableLiveData<SplashViewState>().apply {
        value = SplashViewState(loading = true)
    }

    val viewState: LiveData<SplashViewState>
        get() = mViewState

    init {
        refresh()
    }

    fun refresh() = viewModelScope.launch {
        try {
            val data = authRepository.refresh()
            mViewState.value = mViewState.value?.copy(loading = false, error = null, data = data)
        } catch (ex: ResponseException) {
            mViewState.value = mViewState.value?.copy(loading = false, error = ex, data = null)
        }
    }

}


data class SplashViewState (
    var loading: Boolean = false,
    var error: ResponseException? = null,
    var data: Auth? = null
)