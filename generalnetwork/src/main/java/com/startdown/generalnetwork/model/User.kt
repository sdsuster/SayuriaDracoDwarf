package com.startdown.generalnetwork.model

import java.util.*

data class Auth(
    var token:String?,
    var notificationToken:String?,
    var user: User?,
    var driver: Driver?
): BaseEntity() {
    data class User(
        var name: String?,
        var photoUrl: String?,
        var email: String?,
        var telephone: String?,
        var gender: Boolean?,
        var birthDay: Date?
    ): BaseEntity()
    data class Driver(
        var name: String?,
        var photoUrl: String?,
        var telephone: String?,
        var plat: String?,
        var active: Boolean?,
        var wallet: Double?
    ): BaseEntity()
}

data class AuthRequest(
    var email: String?,
    var password: String?,
    var notificationToken: String?
)