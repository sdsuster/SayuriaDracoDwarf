package com.startdown.driver.views

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.startdown.driver.factories.SplashFactory
import com.startdown.base.repositories.AuthRepository
import com.startdown.driver.viewmodels.SplashViewModel
import com.startdown.driver.viewmodels.SplashViewState

class SplashActivity : AppCompatActivity() {


    private lateinit var vm: SplashViewModel

    companion object{
        const val MANAGE_OVERLAY_PERMISSION_REQUEST_CODE = 2222
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_splash)

        val factory = SplashFactory(AuthRepository.instance)

        vm = ViewModelProvider(this, factory)
            .get(SplashViewModel::class.java)
            .apply {

                viewState.observe(this@SplashActivity, this@SplashActivity::handleState)
            }

    }

    override fun onBackPressed() {

    }

//
//    private fun requestPermission(requestCode: Int): Boolean {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            if (!Settings.canDrawOverlays(this)) {
//                val alert = AlertDialog.Builder(this).setTitle("Permission Required")
//                    .setMessage("Izin tampil diatas layar diperlukan")
//                    .setPositiveButton("Ok"
//                    ) { dialog, which ->
//                        val intent = Intent(
//                            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
//                            Uri.parse("package:$packageName")
//                        )
//                        startActivityForResult(intent, requestCode)
//
//                    }
//                    .setNegativeButton("No"){
//                        _,_ -> finish()
//                    }
//                    .setCancelable(false)
//                    .show()
//                return true
//            }
//        }
//        return false
//    }
//    @RequiresApi(Build.VERSION_CODES.M)
//    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
//        super.onActivityResult(requestCode, resultCode, data)
//        if (requestCode == MANAGE_OVERLAY_PERMISSION_REQUEST_CODE) {
//            Handler().postDelayed({
//                if (!Settings.canDrawOverlays(this)) {
//                    requestPermission(MANAGE_OVERLAY_PERMISSION_REQUEST_CODE)
//                }else{
//                    val factory = SplashFactory(AuthRepository.instance)
//                    vm = ViewModelProvider(this, factory)
//                        .get(SplashViewModel::class.java)
//                        .apply {
//
//                            viewState.observe(this@SplashActivity, this@SplashActivity::handleState)
//                        }
//                }
//            }, 500)
//        }
//    }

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
