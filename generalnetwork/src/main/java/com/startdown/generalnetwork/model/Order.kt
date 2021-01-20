package com.startdown.generalnetwork.model

import java.io.Serializable

data class Order(
    var product: Product? = null,
    var totalItems: Int = 0,
    var checked: Boolean = true
): BaseEntity(), Serializable {
    fun toRequest(): OrderRequest = OrderRequest(product?.id, totalItems)
}
data class OrderRequest(
    var productId: String? = null,
    var totalItems: Int = 0,
): BaseEntity()