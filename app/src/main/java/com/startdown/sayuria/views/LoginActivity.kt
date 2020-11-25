package com.startdown.sayuria.views

import android.app.AlertDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.R
import com.startdown.sayuria.databinding.ActivityLoginBinding
import com.startdown.sayuria.factories.LoginFactory
import com.startdown.sayuria.factories.SplashFactory
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.utils.ProgressDialogAlert
import com.startdown.sayuria.viewmodels.LoginViewModel
import com.startdown.sayuria.viewmodels.LoginViewState
import kotlinx.android.synthetic.main.activity_login.*

class LoginActivity : AppCompatActivity() {

    private lateinit var vm: LoginViewModel
    private lateinit var loadingDialog: AlertDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val factory = LoginFactory(AuthRepository.instance)
        vm = ViewModelProvider(this, factory)
            .get(LoginViewModel::class.java)
            .apply {
                viewState.observe(this@LoginActivity, this@LoginActivity::handleState)
            }

        val binding: ActivityLoginBinding = DataBindingUtil.setContentView(this, R.layout.activity_login)
        binding.lifecycleOwner = this
        binding.viewmodel = vm


        initView()

    }

    private fun initView(){
        loadingDialog = ProgressDialogAlert.create(this)

        passwordTextField.setOnEditorActionListener { _, i, _ ->
            if(i == EditorInfo.IME_ACTION_DONE){
                vm.login()
            }

            true
        }
    }

    private fun handleState(viewState: LoginViewState?) {
        viewState?.let {
            if(it.loading){
                loadingDialog.show()
            }else{
                loadingDialog.dismiss()
            }
            it.data?.let {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
            showValidationError(it)

//            toggleLoading(it.loading)
//            it.data?.let { data -> showData(data) }
//            it.error?.let { error -> showError(error) }
        }
    }

    fun login(view: View) {
//        vm.login(emailTextField.text.toString(), passwordTextField.text.toString())
    }

    fun showValidationError(viewState: LoginViewState){
        emailTextFieldLayout.setError(viewState.emailError)
        passwordTextFieldLayout.setError(viewState.passwordError)
    }


}
