package com.startdown.base.models

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
import java.io.Serializable

data class Merchant(
    var name: String?
): BaseEntity(), Serializable {
}