package com.startdown.sayuria.views.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.startdown.sayuria.R
import com.startdown.sayuria.factories.CategoryFragmentFactory
import com.startdown.sayuria.repositories.CategoryRepository
import com.startdown.sayuria.viewmodels.CategoryListViewModel
import com.startdown.sayuria.viewmodels.CategoryListViewState
import com.startdown.sayuria.views.adapters.CategoryListAdapter
import kotlinx.android.synthetic.main.fragment_category.*


/**
 * A simple [Fragment] subclass.
 * Use the [CategoryFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class CategoryFragment : Fragment() {

    lateinit var vm: CategoryListViewModel
    lateinit var adapter: CategoryListAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_category, container, false)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val factory = CategoryFragmentFactory(CategoryRepository.instance)

        initView()

        vm = ViewModelProvider(this, factory)
            .get(CategoryListViewModel::class.java)
            .apply {
                viewState.observe(this@CategoryFragment, Observer(this@CategoryFragment::handleState))
            }

    }

    private fun handleState(viewState: CategoryListViewState){
        viewState.data?.let {
            adapter.setItem(it)
        }
    }

    private fun initView(){
        rcView.layoutManager = LinearLayoutManager(context)
        adapter = CategoryListAdapter()
        rcView.adapter = adapter

    }

    companion object {
        @JvmStatic
        fun newInstance() =
            CategoryFragment().apply {
                arguments = Bundle().apply {}
            }
    }
}