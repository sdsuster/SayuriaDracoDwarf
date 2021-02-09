package com.startdown.generalnetwork.model

import java.io.Serializable

data class Price (
    var original: Float? = 0f,
    var discount: Discount? = null,
    var finalPrice: Float? = 0f,
): Serializable {
    data class Discount(
        var value: Float? = 0f,
        var unit: String? = "percentage"
    ):  Serializable
}

data class PriceRequest(
    var original: Float? = 1f,
    var discount: Float? = 0f
)