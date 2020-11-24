package com.startdown.sayuria.models

import BaseEntity
import com.google.gson.annotations.SerializedName

data class Sample(
    var name: String,
    @SerializedName("logoUrl") var logo: String
): BaseEntity() {
    data class SampleResponse(
        var sets: MutableList<Sample>
    )
}