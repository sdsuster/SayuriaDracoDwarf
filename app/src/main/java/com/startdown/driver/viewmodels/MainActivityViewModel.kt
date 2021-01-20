package com.startdown.driver.viewmodels

import androidx.lifecycle.*
import com.startdown.generalnetwork.model.Auth
import com.startdown.generalnetwork.utils.Session
import com.startdown.base.repositories.AuthRepository
import com.startdown.generalnetwork.model.Transaction
import com.startdown.generalnetwork.repository.DriverOrderRepository
import kotlinx.coroutines.launch
import java.lang.Exception
import java.lang.IllegalArgumentException

class MainActivityViewModel(val driverOrderRepository: DriverOrderRepository): ViewModel() {
    private val mViewState = MutableLiveData(MainActivityViewState())
    val viewState: LiveData<MainActivityViewState> get() = mViewState

    fun getCurrentOrder() = viewModelScope.launch{
        try {
            val res = driverOrderRepository.getCurrentOrder()
            mViewState.value = mViewState.value?.apply {
                data =res
            }
        }catch (e: Exception){

            mViewState.value = mViewState.value?.apply {
                data = null
                error = e
            }
        }
    }
}

data class MainActivityViewState(
    var loading: Boolean = false,
    var driver: Auth.Driver? = Session.driver,
    var authError: Boolean = false,
    var data:Transaction? = null,
    var error: Exception? = null
)

class MainActivityViewFactory(val driverOrderRepository: DriverOrderRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(MainActivityViewModel::class.java)){
            return MainActivityViewModel(driverOrderRepository) as T
        }else{
            throw IllegalArgumentException()
        }
    }

}