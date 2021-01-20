package com.startdown.generalnetwork.utils

import com.startdown.generalnetwork.model.Auth

class Session private constructor(){
    companion object{
        var authToken: String? = null
        var notifToken: String? = null
        var user: Auth.User? = null
        var driver: Auth.Driver? = null

        fun setSession(auth: Auth){
            authToken = auth.token
            notifToken = auth.notificationToken
            user = auth.user
            driver = auth.driver
        }
    }
}