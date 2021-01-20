package com.startdown.generalnetwork.model
import com.google.gson.annotations.Expose
import java.io.Serializable

data class Product(
    var name:String? = null,
    var price: Price? = null,
    var stock: Stock? = null,
    var images:  MutableList<String>? = null,
    var merchant: Merchant? = null,
    var rating: Rating? = null,
    var description: String? = null,
    @Expose var deleting: Boolean = false
): BaseEntity(), Serializable {

    data class Stock(
        var value: Int = 0,
        var unit: String? = null
    ): Serializable

    data class Rating(
        var value: Float? = 0f,
        var max: Float? = 0f
    ): Serializable
}