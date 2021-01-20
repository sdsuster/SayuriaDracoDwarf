package com.startdown.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.NavHostController
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.startdown.generalnetwork.model.Order
import com.startdown.generalnetwork.model.Transaction
import com.startdown.order.adapter.OrderListAdapter
import com.startdown.order.databinding.ActivityDetailTransactionBinding
import com.startdown.order.databinding.FragmentDetailTransactionBinding
import com.startdown.order.vm.DetailTransactionVMFactory
import com.startdown.order.vm.DetailTransactionViewModel
import com.startdown.order.vm.DetailTransactionViewState
import kotlinx.android.synthetic.main.activity_detail_transaction.*
import java.io.Serializable

class DetailTransactionFragment : Fragment() {

    lateinit var vm: DetailTransactionViewModel
    lateinit var transaction: Transaction
    val adapter = OrderListAdapter()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments.let {
            transaction = it?.getSerializable(DETAIL_TRANSACTION_STRING) as Transaction
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val binding = DataBindingUtil
            .inflate<FragmentDetailTransactionBinding>(inflater, R.layout.fragment_detail_transaction, container, false)
        vm = ViewModelProvider(this, DetailTransactionVMFactory())
            .get(DetailTransactionViewModel::class.java)
            .apply {
                setData(transaction)
                viewState.observe(this@DetailTransactionFragment, this@DetailTransactionFragment::handleState)
            }
        binding
            .apply {
                this.vm = this@DetailTransactionFragment.vm
                lifecycleOwner = this@DetailTransactionFragment
            }
        return binding.root
    }
    fun handleState(detailTransactionViewState: DetailTransactionViewState){
        detailTransactionViewState.data?.let {
            adapter.setItem(it.orders)
        }
    }


    fun initView(){
        rcView.adapter = adapter
        rcView.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val navHostController = view.findNavController() as NavHostController?
        toolbar.setNavigationOnClickListener { navHostController?.popBackStack() }
//
        initView()
    }

    companion object {
        const val DETAIL_TRANSACTION_STRING = "detail_transaction"
    }
}