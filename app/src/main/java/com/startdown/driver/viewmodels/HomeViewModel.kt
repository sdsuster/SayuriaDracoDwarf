package com.startdown.driver.viewmodels

import androidx.lifecycle.*
import com.startdown.generalnetwork.model.Auth
import com.startdown.driver.repositories.DriverRepository
import kotlinx.coroutines.launch
import java.lang.Exception
import java.lang.IllegalArgumentException

class HomeViewModel (val driverRepository: DriverRepository): ViewModel(){
    private val mViewState = MutableLiveData(HomeViewState())
    val viewState: LiveData<HomeViewState> get() = mViewState

    fun getDriver() = viewModelScope.launch {
        try {
            val res = driverRepository.getDriver()
            mViewState.value = mViewState.value?.apply {
                loading = false
                driver = res
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                loading = false
                exception = e
            }
        }
    }
    fun setStatus() = viewModelScope.launch {
        try {
            mViewState.value = mViewState.value?.apply {
                loading = true
            }
            mViewState.value?.driver?.active?.let {
                val driver = driverRepository.setStatus(!it)
                driver?.let {
                    mViewState.value = mViewState.value?.apply {
                        loading = false
                        this.driver = it
                    }
                }
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                loading = false
                exception = e
            }
            e.printStackTrace()
        }
    }
}

data class HomeViewState(
    var loading: Boolean = false,
    var driver: Auth.Driver? = null,
    var exception: Exception? = null
)

class HomeViewFactory(val driverRepository: DriverRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(HomeViewModel::class.java)){
            return HomeViewModel(driverRepository) as T
        }else{
            throw IllegalArgumentException()
        }
    }

}