package com.startdown.driver.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.startdown.driver.R
import com.startdown.driver.factories.SplashFactory
import com.startdown.driver.repositories.AuthRepository
import com.startdown.driver.viewmodels.SplashViewModel
import com.startdown.driver.viewmodels.SplashViewState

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
