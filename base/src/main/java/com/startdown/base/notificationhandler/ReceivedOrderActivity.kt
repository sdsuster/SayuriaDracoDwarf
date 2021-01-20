package com.startdown.base.notificationhandler

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.startdown.base.R
import com.startdown.base.databinding.ActivityReceivedOrderBinding
import com.startdown.base.notificationhandler.viewmodels.ReceivedOrderViewFactory
import com.startdown.base.notificationhandler.viewmodels.ReceivedOrderViewModel
import com.startdown.base.notificationhandler.viewmodels.ReceivedOrderViewState
import com.startdown.base.utils.ProgressDialogAlert
import com.startdown.generalnetwork.repository.DriverOrderRepository

class ReceivedOrderActivity : AppCompatActivity() {
    companion object{
        val ORDER_DATA_STRING = "ORDER"
    }
    lateinit var vm: ReceivedOrderViewModel
    lateinit var loadingBar: AlertDialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = DataBindingUtil.setContentView<ActivityReceivedOrderBinding>(this, R.layout.activity_received_order)

        vm = ViewModelProvider(this, ReceivedOrderViewFactory(DriverOrderRepository.instance))
            .get(ReceivedOrderViewModel::class.java)
            .apply {
                setReceivedNotificationData(intent.getParcelableExtra(ORDER_DATA_STRING))
                viewState.observe(this@ReceivedOrderActivity, this@ReceivedOrderActivity::handleState)
            }
        binding.vm = vm
        binding.lifecycleOwner = this

        initView()
    }

    fun initView(){
        loadingBar = ProgressDialogAlert.create(this)
    }

    fun handleState(receivedOrderViewState: ReceivedOrderViewState){
        if (receivedOrderViewState.loading){
            loadingBar.show()
        }else{
            loadingBar.hide()
        }
        receivedOrderViewState.exception?.let {
            Toast.makeText(this, it.message, Toast.LENGTH_SHORT).show()
        }
        if(receivedOrderViewState.time < 0 || receivedOrderViewState.done){
            finish()
        }
    }

    override fun onBackPressed() {

    }
}