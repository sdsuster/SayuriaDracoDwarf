package com.startdown.sayuria.viewmodels

import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.startdown.sayuria.models.Auth
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.utils.Validator
import com.startdown.sayuria.utils.exceptions.ResponseException
import kotlinx.coroutines.launch

class LoginViewModel(private val authRepository: AuthRepository): ViewModel() {
    private val mViewState = MutableLiveData<LoginViewState>().apply {
        value = LoginViewState(false)
    }

    val viewState : LiveData<LoginViewState>
        get() = mViewState
    fun loginAction()=viewModelScope.launch {
        try {
            mViewState.value = mViewState.value?.copy(loading = true)
            val data = authRepository.login(mViewState.value?.email!!, mViewState.value?.password!!)
            mViewState.value = mViewState.value?.copy(loading = false, error = null, data = data, email = data?.user?.email)
        }
        catch (ex: ResponseException){
            mViewState.value = mViewState.value?.copy(loading = false, error = ex, data = null)
        }
    }

    fun login(){
        if(validation())
            loginAction()
    }

    fun validation(): Boolean{
        var state = mViewState.value!!
        var valid = true

        if(!Validator.isValidEmail(state.email)){
           state.emailError = "Email tidak valid"
            valid = false
        }else state.emailError = null

        if(Validator.notEmpty(state.password)){
            state.passwordError = "Password tidak boleh kosong"
            valid = false
        }else state.passwordError = null
        
        mViewState.value = state.copy()

        return valid

    }

}

data class LoginViewState(
    var loading: Boolean = false,
    var error: ResponseException? = null,
    var data: Auth? = null,
    var email:String? = "sssss",
    var password:String? = "",
    var emailError: String? = null,
    var passwordError: String? = null,
)