package com.startdown.driver.api

import com.startdown.base.utils.BaseAPIConstant

class APIConstant {
    companion object{
        const val DRIVER_STATUS_ENDPOINT= "${BaseAPIConstant.DRIVER_API}/status"
        const val AUTH_ENDPOINT = "${BaseAPIConstant.API}/driver-auth"
    }
}