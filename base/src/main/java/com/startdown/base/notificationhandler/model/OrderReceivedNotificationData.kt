package com.startdown.base.notificationhandler.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class OrderReceivedNotificationData(
    var address: String? = null,
    var merchantAddress: String? = null,
    var distance: Long? = null,
    var price: Double? = null,
    var merchantName: String? = null,
    var ttl: Long? = null,
): Parcelable