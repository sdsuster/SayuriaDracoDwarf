package com.startdown.sayuria.utils

import com.startdown.sayuria.models.Auth

class Session private constructor(){
    companion object{
        var authToken: String? = null
        var notifToken: String? = null
        var user: Auth.User? = null

        fun setSession(auth: Auth){
            authToken = auth.token
            notifToken = auth.notificationToken
            user = auth.user
        }
    }
}