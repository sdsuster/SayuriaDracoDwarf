package com.startdown.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.activityViewModels
import androidx.navigation.NavHostController
import androidx.navigation.findNavController
import com.startdown.generalnetwork.model.LatLng
import com.startdown.generalnetwork.model.Transaction
import com.startdown.map.ShippingMap
import com.startdown.order.vm.CurrentOrderViewModel
import com.startdown.order.vm.CurrentOrderViewState
import kotlinx.android.synthetic.main.fragment_current_order.*
import java.util.*

class CurrentOrderFragment : Fragment() {

    internal val vm: CurrentOrderViewModel by activityViewModels()
    lateinit var navHostController: NavHostController
    lateinit var timer: TimerTask


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_current_order, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm.viewState.observe(viewLifecycleOwner, this::handleState)
        initView()
    }
    fun handleState(currentOrderViewState: CurrentOrderViewState){
        when(currentOrderViewState.transaction?.shippingDetail?.status){
            null->{
                buttonAction.text = resources.getString(R.string.arrived)
                buttonAction.setOnClickListener {
                    vm.arrived()
                }
            }
            Transaction.ShippingDetail.Status.GOING_TO_MERCHANT ->{
                buttonAction.text = resources.getString(R.string.arrived)
                buttonAction.setOnClickListener {
                    vm.arrived()
                }
            }
            Transaction.ShippingDetail.Status.WAITING_ORDERS ->{
                buttonAction.text = resources.getString(R.string.order_grabbed)
                buttonAction.setOnClickListener {
                    vm.delivery()
                }
            }
            Transaction.ShippingDetail.Status.DELIVERY ->{
                buttonAction.text = resources.getString(R.string.delivered)
                buttonAction.setOnClickListener {
                    vm.delivered()
                }
                step_2_label.isEnabled = true
                delivery.isEnabled = true
                step_1_label.isEnabled = false
                grab_orders_label.isEnabled = false
            }
            Transaction.ShippingDetail.Status.DELIVERED->{
                navHostController.navigate(R.id.action_currentOrderFragment_to_orderFinishedFragment)
            }
        }
    }

    fun initView(){
        navHostController = view?.findNavController() as NavHostController
        buttonDetailOrder.setOnClickListener {
//            val navHostFragment = parentFragmentManager.findFragmentById(R.id.nav_host_fragment_container) as NavHostFragment
//            val navController = navHostFragment.navController
            val bundle = bundleOf(DetailTransactionFragment.DETAIL_TRANSACTION_STRING to
                    requireActivity().intent.getSerializableExtra(CurrentOrderActivity.DETAIL_TRANSACTION_STRING))
            navHostController.navigate(R.id.action_currentOrderFragment_to_detailTransactionFragment, bundle)
        }

        val shippingMap = childFragmentManager.findFragmentById(R.id.mapFragment) as ShippingMap


        timer = object: TimerTask(){
            override fun run() {
//                mViewState.postValue(mViewState.value?.apply {
//                    time = ((orderReceivedNotificationData?.ttl?.minus(Date().time)?.minus(3000))?.div(1000))?.toInt()
//                        ?: 0
//                    if(time<0){
//                        cancel()
//                    }
//                    Log.d("Notif",time.toString())
//                })
                shippingMap.getLastLocation().addOnSuccessListener {
                    if(it != null){
                        vm.updateLocation(LatLng(it.latitude, it.longitude))
                    }
                }
            }
        }

        val tm = Timer(false)

        tm.scheduleAtFixedRate(timer, 0, 5000)
    }

    override fun onDestroy() {
        super.onDestroy()
        timer.cancel()
    }
}