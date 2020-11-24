package com.startdown.sayuria.models

import BaseEntity
import com.google.gson.annotations.SerializedName

class Sample(
    var name: String,
    @SerializedName("logoUrl") var logo: String
): BaseEntity() {
    data class SampleSet(
        var sets: MutableList<Sample>
    )
}