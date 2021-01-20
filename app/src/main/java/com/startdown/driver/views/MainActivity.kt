package com.startdown.driver.views

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.startdown.base.notificationhandler.ReceivedOrderActivity
import com.startdown.base.notificationhandler.model.OrderReceivedNotificationData
import com.startdown.driver.R
import com.startdown.base.repositories.AuthRepository
import com.startdown.base.utils.BaseActivity
import com.startdown.driver.viewmodels.*
import com.startdown.generalnetwork.repository.DriverOrderRepository
import com.startdown.order.CurrentOrderActivity
import com.startdown.order.DetailTransactionActivity
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : BaseActivity() {

    private lateinit var vm: MainActivityViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        val factory = MainActivityViewFactory(DriverOrderRepository.instance)
            vm = ViewModelProvider(this, factory)
                .get(MainActivityViewModel::class.java).apply {
                viewState.observe(this@MainActivity, Observer(this@MainActivity::handleState))
            }
        initView()
    }

    override fun onResume() {
        super.onResume()
        vm.getCurrentOrder()
    }
    private fun initView(){
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
//        botNav.setupWithNavController(navController)
//        botNav.setOnNavigationItemReselectedListener { _ -> }
    }


    private fun handleState(viewState: MainActivityViewState?) {
        viewState?.authError?.let {

        }
        viewState?.let {
            if(it.authError){
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
            it.data?.let {
                val intent = Intent(this, CurrentOrderActivity::class.java)
                intent.putExtra(CurrentOrderActivity.DETAIL_TRANSACTION_STRING, it)
                startActivity(intent)
            }
        }
    }
}
