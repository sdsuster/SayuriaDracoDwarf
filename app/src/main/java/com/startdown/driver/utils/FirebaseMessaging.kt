package com.startdown.driver.utils

import android.app.*
import android.app.ActivityManager.RunningAppProcessInfo
import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.LifecycleObserver
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.startdown.base.utils.MessagingObserver
import com.startdown.base.repositories.AuthRepository
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch


class FirebaseMessaging: FirebaseMessagingService() {
    companion object{
        val DRIVER_CHANNEL_ID = "driver"
    }


    override fun onNewToken(p0: String) {
        super.onNewToken(p0)
        GlobalScope.launch {
            try {
                AuthRepository.instance.updateNotificationToken(p0)
            }catch (e: Exception){

            }
        }
        Log.d("Notif", p0)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun createNotificationChannel(id: String){

        val channel = NotificationChannel(DRIVER_CHANNEL_ID, "name", NotificationManager.IMPORTANCE_HIGH)
        channel.description = "Notifikasi untuk order masuk"
        channel.setShowBadge(true)
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel)
    }
    private fun applicationInForeground(): Boolean {
        val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val services = activityManager.runningAppProcesses
        var isActivityFound = false
        if (services[0].processName
                .equals(
                    packageName,
                    ignoreCase = true
                ) && services[0].importance == RunningAppProcessInfo.IMPORTANCE_FOREGROUND
        ) {
            isActivityFound = true
        }
        return isActivityFound
    }

    override fun onMessageReceived(p0: RemoteMessage) {

        super.onMessageReceived(p0)


        val messageFetcher = MessageFetcher.with(this, p0)


        if(!applicationInForeground()){
            if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
                val notificationManager = getSystemService(NotificationManager::class.java)
                if(notificationManager.getNotificationChannel(DRIVER_CHANNEL_ID) == null){
                    createNotificationChannel(DRIVER_CHANNEL_ID)
                }
            }

            NotificationManagerCompat.from(this).notify(2, messageFetcher.notification())
        }
        Log.d("Notif", "Notif baru")
    }
}