package com.startdown.sayuria.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.R
import com.startdown.sayuria.factories.SplashFactory
import com.startdown.sayuria.repositories.AuthRepository
import com.startdown.sayuria.viewmodels.SplashViewModel
import com.startdown.sayuria.viewmodels.SplashViewState

class SplashActivity : AppCompatActivity() {


    private lateinit var vm: SplashViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val factory = SplashFactory(AuthRepository.instance)
        vm = ViewModelProvider(this, factory)
            .get(SplashViewModel::class.java)
            .apply {

                viewState.observe(this@SplashActivity, this@SplashActivity::handleState)
            }

    }
    fun handleState(splashViewState: SplashViewState) {
        if(!splashViewState.loading){
            if(splashViewState.data == null){
                startActivity(Intent(this, LoginActivity::class.java))
            }else{
                startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }
    }


}
