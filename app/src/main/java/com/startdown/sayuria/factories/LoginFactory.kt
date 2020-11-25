package com.startdown.sayuria.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.repositories.SampleRepository
import com.startdown.sayuria.viewmodels.LoginViewModel
import com.startdown.sayuria.viewmodels.SampleViewModel
import com.startdown.sayuria.viewmodels.SplashViewModel

class LoginFactory (
    private val setRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java))
            return LoginViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}