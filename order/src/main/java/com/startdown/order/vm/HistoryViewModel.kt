package com.startdown.order.vm

import androidx.lifecycle.*
import com.startdown.generalnetwork.model.Transaction
import com.startdown.generalnetwork.repository.DriverOrderRepository
import kotlinx.coroutines.launch

class HistoryViewModel(val transactionRepository: DriverOrderRepository): ViewModel() {

    private val mViewState = MutableLiveData(HistoryViewState())
    val viewState: LiveData<HistoryViewState> get() = mViewState

    init {
        getData()
    }

    fun getData() = viewModelScope.launch{
        try {
            val res = transactionRepository.getHistory()
            mViewState.value = mViewState.value?.apply {
                data = res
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

data class HistoryViewState(
    var loading: Boolean = true,
    var data: MutableList<Transaction>? = null,
    var error: Exception? = null
)
class HistoryViewModelFactory(val orderRepository: DriverOrderRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(HistoryViewModel::class.java))
            return HistoryViewModel(orderRepository) as T
        else
            throw IllegalArgumentException()
    }
}