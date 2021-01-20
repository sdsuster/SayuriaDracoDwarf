package com.startdown.driver.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import com.startdown.generalnetwork.model.Auth
import com.startdown.base.utils.Validator
import com.startdown.base.repositories.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val authRepository: AuthRepository): ViewModel() {
    private val mViewState = MutableLiveData<LoginViewState>().apply {
        value = LoginViewState(false)
    }

    val viewState : LiveData<LoginViewState>
        get() = mViewState
    fun loginAction()=
        try {
            val messagingInstance = FirebaseMessaging.getInstance()
            messagingInstance.deleteToken().addOnCompleteListener {
                messagingInstance.token.addOnCompleteListener {
                    viewModelScope.launch {
                        if(it.isSuccessful){
                            mViewState.value = mViewState.value?.copy(loading = true)
                            val data = authRepository.login(mViewState.value?.email!!, mViewState.value?.password!!, it.result)
                            mViewState.value = mViewState.value?.copy(loading = false, error = null, data = data, email = data?.user?.email)
                        }else
                            throw Exception("Failed to retrieve notification token!")
                    }
                }
            }
        }
        catch (ex: Exception){
            mViewState.value = mViewState.value?.copy(loading = false, error = ex, data = null)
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
    var error: Exception? = null,
    var data: Auth? = null,
    var email:String? = "",
    var password:String? = "",
    var emailError: String? = null,
    var passwordError: String? = null,
)