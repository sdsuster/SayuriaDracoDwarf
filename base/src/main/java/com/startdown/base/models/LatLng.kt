package com.startdown.base.models

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize
import java.io.Serializable

data class LatLng (
    var lat: Double,
    var lng: Double
): Serializable{
    fun toGmapLatLng() = LatLng(lat, lng)
}