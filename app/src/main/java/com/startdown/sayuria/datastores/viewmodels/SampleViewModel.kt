package com.startdown.sayuria.datastores.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.startdown.sayuria.datastores.repositories.SampleRepository
import com.startdown.sayuria.models.Sample
import kotlinx.coroutines.launch

class SampleViewModel(private val sampleSets: SampleRepository): ViewModel() {
    private val mViewState = MutableLiveData<MainViewState>().apply {
        value = MainViewState(loading = true)
    }
    val viewState: LiveData<MainViewState>
        get() = mViewState

    init {
        getSets()
    }

    fun getSets() = viewModelScope.launch {
        try {
            val data = sampleSets.getSets()
            mViewState.value = mViewState.value?.copy(loading = false, error = null, data = data)
        } catch (ex: Exception) {
            mViewState.value = mViewState.value?.copy(loading = false, error = ex, data = null)
        }
    }
}
data class MainViewState (
    var loading: Boolean = false,
    var error: Exception? = null,
    var data: MutableList<Sample>? = null
)