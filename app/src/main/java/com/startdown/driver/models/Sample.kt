package com.startdown.driver.models

import com.google.gson.annotations.SerializedName
import com.startdown.base.models.BaseEntity

data class Sample(
    var name: String,
    @SerializedName("logoUrl") var logo: String
): BaseEntity() {
    data class SampleResponse(
        var sets: MutableList<Sample>
    )
}