package com.startdown.base.models

import com.startdown.base.models.BaseEntity
import java.util.*

data class Auth(
    var token:String?,
    var notificationToken:String?,
    var user: User?
): BaseEntity() {
    data class User(
        var name: String?,
        var photoUrl: String?,
        var email: String?,
        var telephone: String?,
        var gender: Boolean?,
        var birthDay: Date?
    ): BaseEntity()
}

data class AuthRequest(
    var email: String?,
    var password: String?
)