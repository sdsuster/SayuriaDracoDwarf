package com.startdown.driver.factories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.startdown.driver.repositories.AuthRepository
import com.startdown.driver.viewmodels.LoginViewModel

class LoginFactory (
    private val setRepository: AuthRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel?> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java))
            return LoginViewModel(setRepository) as T
        throw IllegalArgumentException()
    }
}