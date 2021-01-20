package com.startdown.order

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.fragment.NavHostFragment
import com.startdown.base.utils.ProgressDialogAlert
import com.startdown.generalnetwork.model.Transaction
import com.startdown.generalnetwork.repository.DriverOrderRepository
import com.startdown.map.vm.ShippingMapViewModel
import com.startdown.order.databinding.ActivityCurrentOrderBinding
import com.startdown.order.vm.CurrentOrderVMFactory
import com.startdown.order.vm.CurrentOrderViewModel
import com.startdown.order.vm.CurrentOrderViewState

class CurrentOrderActivity : AppCompatActivity() {
    lateinit var navController: NavHostController
    internal val shippingMapViewModel: ShippingMapViewModel by viewModels()
    lateinit var loadingBar: AlertDialog
    internal val vm: CurrentOrderViewModel by viewModels { CurrentOrderVMFactory(
        DriverOrderRepository.instance
    ) }
    companion object{
        const val DETAIL_TRANSACTION_STRING = "detail_transaction"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = DataBindingUtil.setContentView<ActivityCurrentOrderBinding>(this, R.layout.activity_current_order)
//        val vm = ViewModelProvider(this, CurrentOrderVMFactory())
//            .get(CurrentOrderViewModel::class.java)
//            .apply {
//                setTransaction(intent.getSerializableExtra(DETAIL_TRANSACTION_STRING) as Transaction)
//                viewState.observe(this@CurrentOrderActivity, this@CurrentOrderActivity::handleState)
//            }
//

        vm.apply {
            setTransaction(intent.getSerializableExtra(DETAIL_TRANSACTION_STRING) as Transaction)
            viewState.observe(this@CurrentOrderActivity, this@CurrentOrderActivity::handleState)
        }
        shippingMapViewModel.apply {
            setTransaction(intent.getSerializableExtra(DETAIL_TRANSACTION_STRING) as Transaction)
        }
        binding.vm = vm

        initView()
    }
    fun initView(){
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment_container) as NavHostFragment
        navController = navHostFragment.navController as NavHostController
        loadingBar = ProgressDialogAlert.create(this)
    }

    fun handleState(currentOrderViewState: CurrentOrderViewState){

        if(currentOrderViewState.loading)
            loadingBar.show()
        else
            loadingBar.hide()
    }

    override fun onBackPressed() {
        if(navController.graph.startDestination != navController.currentDestination?.id)
            super.onBackPressed()
    }
}