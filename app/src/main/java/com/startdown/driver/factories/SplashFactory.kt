package com.startdown.driver.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.driver.repositories.AuthRepository
import com.startdown.driver.viewmodels.SplashViewModel

class SplashFactory (
    private val setRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SplashViewModel::class.java))
            return SplashViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}