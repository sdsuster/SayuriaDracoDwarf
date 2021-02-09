package com.startdown.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.startdown.generalnetwork.repository.DriverOrderRepository
import com.startdown.order.adapter.OrderHistoryAdapter
import com.startdown.order.vm.HistoryViewModel
import com.startdown.order.vm.HistoryViewModelFactory
import com.startdown.order.vm.HistoryViewState
import kotlinx.android.synthetic.main.fragment_history.*

class HistoryFragment : Fragment() {

    internal val vm by viewModels<HistoryViewModel>{ HistoryViewModelFactory(DriverOrderRepository.instance) }
    lateinit var adapter:OrderHistoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        vm.viewState.observe(viewLifecycleOwner, this::handleState)
        initView()
    }
    fun handleState(historyViewState: HistoryViewState){
        historyViewState.data?.let { adapter.setData(it) }
    }

    fun initView(){
        toolbar.setNavigationOnClickListener { findNavController().popBackStack() }
        adapter = OrderHistoryAdapter()

        rcView.adapter = adapter
        rcView.layoutManager = LinearLayoutManager(requireContext())
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_history, container, false)
    }
}