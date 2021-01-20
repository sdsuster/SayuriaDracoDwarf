package com.startdown.base.api

import com.startdown.base.utils.BaseAPIConstant.Companion.API

class APIConstant {
    companion object{
        const val AUTH_ENDPOINT = "$API/driver-auth"
        const val NOTIFICATION_TOKEN = "$AUTH_ENDPOINT/notification-token"
        const val CATEGORY_ENDPOINT = "$API/categories"
    }
}