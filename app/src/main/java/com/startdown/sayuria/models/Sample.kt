package com.startdown.sayuria.models

import com.google.gson.annotations.SerializedName

data class Sample(
    var name: String,
    @SerializedName("logoUrl") var logo: String
) {
    data class SampleResponse(
        var sets: MutableList<Sample>
    )
}