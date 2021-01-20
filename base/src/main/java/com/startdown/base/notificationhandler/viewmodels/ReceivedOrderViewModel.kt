package com.startdown.base.notificationhandler.viewmodels

import android.util.Log
import androidx.lifecycle.*
import com.startdown.base.notificationhandler.model.OrderReceivedNotificationData
import com.startdown.generalnetwork.repository.DriverOrderRepository
import kotlinx.coroutines.launch
import java.lang.Exception
import java.lang.IllegalArgumentException
import java.util.*

class ReceivedOrderViewModel(val orderRepository: DriverOrderRepository): ViewModel() {
    private val mViewState = MutableLiveData(ReceivedOrderViewState())
    val viewState: LiveData<ReceivedOrderViewState> get() = mViewState
    init {
        countDown()
    }
    fun setReceivedNotificationData(orderReceivedNotificationData: OrderReceivedNotificationData?){
        mViewState.value?.apply {
            this.orderReceivedNotificationData = orderReceivedNotificationData
        }
    }
    fun confirm() = viewModelScope.launch {
        try {
            mViewState.value = mViewState.value?.apply {
                loading = true
            }
            orderRepository.confirm()

            mViewState.value = mViewState.value?.apply {
                loading = false
                done = true
            }
        }
        catch (e: Exception){
            mViewState.value = mViewState.value?.apply {
                exception = e
            }
        }
    }
    fun countDown(){
        val timer = object: TimerTask(){
            override fun run() {
                mViewState.postValue(mViewState.value?.apply {
                    time = ((orderReceivedNotificationData?.ttl?.minus(Date().time)?.minus(3000))?.div(1000))?.toInt()
                        ?: 0
                    if(time<0){
                        cancel()
                    }
                    Log.d("Notif",time.toString())
                })
            }
        }

        val tm = Timer(false)

        tm.scheduleAtFixedRate(timer, 0, 1000)

    }
}

data class ReceivedOrderViewState(
    var loading: Boolean = false,
    var orderReceivedNotificationData: OrderReceivedNotificationData? = null,
    var time: Int = 30,
    var exception: Exception? = null,
    var done: Boolean = false,
)

class ReceivedOrderViewFactory(val orderRepository: DriverOrderRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(ReceivedOrderViewModel::class.java)){
            return ReceivedOrderViewModel(orderRepository) as T
        }else{
            throw IllegalArgumentException()
        }
    }
}