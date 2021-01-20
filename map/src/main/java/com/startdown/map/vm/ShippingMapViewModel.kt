package com.startdown.map.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.generalnetwork.model.Transaction
import java.lang.IllegalArgumentException

class ShippingMapViewModel: ViewModel() {
    private val mTransaction = MutableLiveData<Transaction?>()
    val transaction: LiveData<Transaction?> get() = mTransaction
    fun setTransaction(transaction: Transaction?){
        mTransaction.postValue(transaction)
    }
}

class ShippingMapVMFactory : ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        return if (modelClass.isAssignableFrom(ShippingMapViewModel::class.java))
            ShippingMapViewModel() as T
        else throw IllegalArgumentException()
    }

}