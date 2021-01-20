package com.startdown.generalnetwork.model

import java.io.Serializable


class Transaction: BaseEntity(), Serializable {

    var orders: MutableList<Order>? = null
    var shippingDetail: ShippingDetail? = null
    var status: Status? = null
    var totalPrice = 0f
    var ordersPrice = 0f
    var shippingPrice = 0f
    var merchant: Merchant? = null
    var driver: Auth.Driver? = null

    enum class Status(name: String): Serializable {
        AWAITING_CONFIRMATION("AWAITING CONFIRMATION"),
        AWAITING_DRIVER("AWAITING DRIVER"),
        ON_DELIVERY("ON DELIVERY"),
        DELIVERED("DELIVERED"),
        COMPLETED("COMPLETED"),
        CANCELED("CANCELED")
    }
    data class ShippingDetail(
        var origin: LatLng,
        var destination: LatLng,
        var address: String,
        var status: Status?

    ): Serializable{

        enum class Status(name: String) {
            GOING_TO_MERCHANT("GOING TO MERCHANT"),
            WAITING_ORDERS("WAITING ORDERS"),
            DELIVERY("DELIVERY"),
            DELIVERED("DELIVERED")
        }
    }
    data class DistancePrice(
        var distance: Long = 0,
        var price: Double = 0.0
    )
}