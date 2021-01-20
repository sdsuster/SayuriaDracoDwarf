package com.startdown.order.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.generalnetwork.model.Transaction
import java.lang.IllegalArgumentException

class DetailTransactionViewModel: ViewModel() {
    private val mViewState = MutableLiveData(DetailTransactionViewState())
    val viewState: LiveData<DetailTransactionViewState> get() = mViewState

    fun setData(transaction: Transaction){
        mViewState.value?.apply {
            data = transaction
        }
    }
}

data class DetailTransactionViewState(
    var loading: Boolean = false,
    var data: Transaction? = null
)

class DetailTransactionVMFactory: ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(DetailTransactionViewModel::class.java))
            return DetailTransactionViewModel() as T
        else throw IllegalArgumentException()
    }

}