package com.startdown.generalnetwork.model

import com.startdown.generalnetwork.model.BaseEntity
import java.io.Serializable

data class Merchant(
    var name: String?
): BaseEntity(), Serializable {
}