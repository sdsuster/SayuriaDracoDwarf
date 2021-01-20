package com.startdown.driver.utils

import android.app.Notification
import android.app.PendingIntent
import android.app.TaskStackBuilder
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.RemoteMessage
import com.startdown.base.notificationhandler.ReceivedOrderActivity.Companion.ORDER_DATA_STRING
import com.startdown.base.notificationhandler.model.OrderReceivedNotificationData
import com.startdown.base.utils.MessagingObserver
import com.startdown.base.utils.ObjectMapper
import com.startdown.driver.R
import com.startdown.driver.views.SplashActivity
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class MessageFetcher private constructor(val factory: Factory){

    fun get() = factory.get()
    fun <T>getData(clazz: Class<T>): T = factory.data as T
    fun notification() = factory.notification
    companion object{
        fun with(context: Context, remoteMessage: RemoteMessage): MessageFetcher{
            return MessageFetcher(Factory(context, remoteMessage))
        }
    }
    class Factory(context: Context, remoteMessage: RemoteMessage){
        lateinit var intent: Intent
        lateinit var notification: Notification
        lateinit var data: Any
        fun get() = intent
        init {
            val type = remoteMessage.data["type"]
            type?.let {
                val notifType = NotificationType.valueOf(it)

                when(notifType){
                    NotificationType.DRIVER_NEW_ORDER->{
                        intent = Intent(context, SplashActivity::class.java)
                        val obj = ObjectMapper.mapToObject(remoteMessage.data,
                            OrderReceivedNotificationData::class.java)
                        data = obj
                        intent.putExtra(ORDER_DATA_STRING, obj)
                        val resultPendingIntent: PendingIntent? = TaskStackBuilder.create(context).run {
                            // Add the intent, which inflates the back stack
                            addNextIntentWithParentStack(intent)
                            // Get the PendingIntent containing the entire back stack
                            getPendingIntent(0, PendingIntent.FLAG_UPDATE_CURRENT)
                        }

                        GlobalScope.launch {
                            MessagingObserver.job.postValue(obj)
                        }
                        notification = NotificationCompat.Builder(context, FirebaseMessaging.DRIVER_CHANNEL_ID)
                            .setContentTitle("Order Baru")
                            .setContentIntent(resultPendingIntent)
                            .setContentText("")
                            .setAutoCancel(true)
                            .setStyle(NotificationCompat.BigTextStyle()
                                .bigText("Order Berjarak %s m\nDari: %s\nTujuan: %s".format(obj.distance, obj.merchantAddress, obj.address)))
                            .setPriority(NotificationCompat.PRIORITY_HIGH)
                            .setSmallIcon(R.drawable.ic_baseline_menu_24).build()
                    }
                }
            }
        }
    }
    enum class NotificationType(name: String) {
        DRIVER_NEW_ORDER("DRIVER_NEW_ORDER");
    }
}