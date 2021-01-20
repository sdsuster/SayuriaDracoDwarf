package com.startdown.order.vm

import androidx.lifecycle.*
import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction
import com.startdown.generalnetwork.repository.DriverOrderRepository
import kotlinx.coroutines.launch
import java.lang.IllegalArgumentException

class CurrentOrderViewModel(val orderRepository: DriverOrderRepository): ViewModel() {
    private val mViewState = MutableLiveData(CurrentOrderViewState())
    val viewState: LiveData<CurrentOrderViewState> get() = mViewState

    fun setTransaction(data: Transaction?){
        mViewState.value = mViewState.value?.apply {
            transaction = data
        }
    }
    fun updateLocation(latLng: LatLng) = viewModelScope.launch{
        try {
            viewState.value?.transaction?.let {
                it.id?.let { it1 -> orderRepository.updateDriverLocation(latLng) }
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                error = e
                loading = false
            }
            e.printStackTrace()
        }
    }

    fun arrived() = viewModelScope.launch{
        try {
            mViewState.value = mViewState.value?.apply {
                loading = true
            }
            viewState.value?.transaction?.let {
                val res = it.id?.let { it1 -> orderRepository.setStatus(it1, Transaction.ShippingDetail.Status.WAITING_ORDERS) }
                mViewState.value = mViewState.value?.apply {
                    transaction = res
                    loading = false
                }
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                error = e
                loading = false
            }
            e.printStackTrace()
        }
    }

    fun delivery() = viewModelScope.launch{
        try {
            mViewState.value = mViewState.value?.apply {
                loading = true
            }
            viewState.value?.transaction?.let {
                val res = it.id?.let { it1 -> orderRepository.setStatus(it1, Transaction.ShippingDetail.Status.DELIVERY) }
                mViewState.value = mViewState.value?.apply {
                    transaction = res
                    loading = false
                }
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                error = e
                loading = false
            }
            e.printStackTrace()
        }
    }

    fun delivered() = viewModelScope.launch{
        try {
            mViewState.value = mViewState.value?.apply {
                loading = true
            }
            viewState.value?.transaction?.let {
                val res = it.id?.let { it1 -> orderRepository.setStatus(it1, Transaction.ShippingDetail.Status.DELIVERED) }
                mViewState.value = mViewState.value?.apply {
                    transaction = res
                    loading = false
                }
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                error = e
                loading = false
            }
            e.printStackTrace()
        }
    }
}

data class CurrentOrderViewState(
    var loading:Boolean = false,
    var error: Exception? = null,
    var transaction: Transaction? = null
)
class CurrentOrderVMFactory(val orderRepository: DriverOrderRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(CurrentOrderViewModel::class.java))
            return CurrentOrderViewModel(orderRepository) as T
        else throw IllegalArgumentException()
    }
}