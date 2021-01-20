package com.startdown.base.utils

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.startdown.base.notificationhandler.ReceivedOrderActivity
import com.startdown.base.notificationhandler.model.OrderReceivedNotificationData

abstract class BaseActivity: AppCompatActivity() {
    override fun onResume() {
        super.onResume()
        MessagingObserver.job.observe(this, this::handleMessage)
    }

    override fun onStop() {
        super.onStop()
        MessagingObserver.job.removeObservers(this)
    }
    fun handleMessage(obj: OrderReceivedNotificationData?){
        obj?.let {
            val intent = Intent(this, ReceivedOrderActivity::class.java)
            intent.putExtra(ReceivedOrderActivity.ORDER_DATA_STRING, obj)
            startActivity(intent)
            MessagingObserver.job.value = null
        }
    }
}