package com.startdown.base.utils

import android.text.TextUtils
import android.util.Patterns
import java.lang.Exception

object Validator {
    fun isValidEmail(target: CharSequence?): Boolean {
        return !TextUtils.isEmpty(target) && Patterns.EMAIL_ADDRESS.matcher(target).matches()
    }

    fun notEmpty(target: CharSequence?): Boolean {
        return TextUtils.isEmpty(target)
    }
    fun isPositiveNotZero(target: CharSequence?): Boolean {
        return try {
            !TextUtils.isEmpty(target) && target.toString().toFloat() > 0
        }catch (e: Exception){
            false
        }
    }
    fun isPositiveOrZero(target: CharSequence?): Boolean {
        return try {
            !TextUtils.isEmpty(target) && target.toString().toFloat() >= 0
        }catch (e: Exception){
            false
        }
    }
    fun isLessThan(target: CharSequence?, max: Float): Boolean {
        return try {
            !TextUtils.isEmpty(target) && target.toString().toFloat() < max
        }catch (e: Exception){
            false
        }
    }
}