package com.startdown.driver.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AlertDialog
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.startdown.base.utils.ProgressDialogAlert
import com.startdown.driver.R
import com.startdown.driver.databinding.ActivityLoginBinding
import com.startdown.driver.factories.LoginFactory
import com.startdown.driver.factories.SplashFactory
import com.startdown.driver.repositories.AuthRepository
import com.startdown.driver.viewmodels.LoginViewModel
import com.startdown.driver.viewmodels.LoginViewState
import kotlinx.android.synthetic.main.activity_login.*

class LoginActivity : AppCompatActivity() {

    private lateinit var vm: LoginViewModel
    private lateinit var loadingDialog: AlertDialog
    private lateinit var errorDialog: AlertDialog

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
        errorDialog = MaterialAlertDialogBuilder(this)
            .setPositiveButton(R.string.button_ok, null)
            .create()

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
            it.error?.let {

                errorDialog.setTitle(R.string.title_login_error)
                errorDialog.setMessage(it.message)
                errorDialog.show()

            }
            it.error = null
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
