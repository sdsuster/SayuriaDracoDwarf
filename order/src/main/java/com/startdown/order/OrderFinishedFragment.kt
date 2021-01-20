package com.startdown.order

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.databinding.DataBindingUtil
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.NavHostController
import androidx.navigation.findNavController
import com.startdown.order.databinding.FragmentOrderFinishedBinding
import com.startdown.order.databinding.FragmentOrderFinishedBindingImpl
import com.startdown.order.vm.CurrentOrderViewModel
import kotlinx.android.synthetic.main.fragment_order_finished.*


class OrderFinishedFragment : Fragment() {
    internal val vm: CurrentOrderViewModel by activityViewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun initView(){
        buttonOk.setOnClickListener { requireActivity().finish() }

        val callback: OnBackPressedCallback =
            object : OnBackPressedCallback(true /* enabled by default */) {
                override fun handleOnBackPressed() {
                    requireActivity().finish()
                }
            }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val binding = DataBindingUtil.inflate<FragmentOrderFinishedBinding>(inflater, R.layout.fragment_order_finished, container, false)
        binding.lifecycleOwner = this
        binding.vm = vm
        return binding.root
    }

}