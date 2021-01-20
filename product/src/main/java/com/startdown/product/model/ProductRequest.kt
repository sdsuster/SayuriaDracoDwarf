package com.startdown.product.model

data class ProductRequest(

    var name: String? = null,

    var price: Float? = 0f,

    var discount: Float? = 0f,

    var stock: Int? = 0,

    var unit: String? = null,

    var description: String? = null,

    var categoryId: String? = null
)