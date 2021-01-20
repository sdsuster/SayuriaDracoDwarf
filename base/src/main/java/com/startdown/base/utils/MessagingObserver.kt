package com.startdown.base.utils

import androidx.lifecycle.MutableLiveData
import com.startdown.base.notificationhandler.model.OrderReceivedNotificationData

object MessagingObserver {
    val job = MutableLiveData<OrderReceivedNotificationData?>(null)
}