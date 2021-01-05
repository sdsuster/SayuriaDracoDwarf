package com.startdown.base.utils

import android.view.View

interface CardOnClickListener <T>{
    fun onClicked(view: View, data: T)
}