package com.startdown.generalnetwork.model

import java.io.Serializable
import java.util.*


open class BaseEntity: Serializable{
    var id: String? = null
    var deletedDate: Date? = null
    var updatedDate: Date? = null
    var updatedBy: String? = null
    var createdDate: Date? = null
    var createdBy: String? = null
}