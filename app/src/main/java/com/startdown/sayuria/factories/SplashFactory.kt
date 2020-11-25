package com.startdown.sayuria.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.repositories.SampleRepository
import com.startdown.sayuria.viewmodels.SampleViewModel
import com.startdown.sayuria.viewmodels.SplashViewModel

class SplashFactory (
    private val setRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SplashViewModel::class.java))
            return SplashViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}