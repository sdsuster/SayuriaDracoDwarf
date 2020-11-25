package com.startdown.sayuria.models

import java.util.*


open class BaseEntity{
    var id: String? = null
    var deleted: Date? = null
    var deletedBy: String? = null
    var created: Date? = null
    var createdBy: String? = null
}