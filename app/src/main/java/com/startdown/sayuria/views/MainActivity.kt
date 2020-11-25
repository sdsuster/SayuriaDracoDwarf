package com.startdown.sayuria.views

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.startdown.sayuria.R
import com.startdown.sayuria.factories.SampleFactory
import com.startdown.sayuria.repositories.SampleRepository
import com.startdown.sayuria.viewmodels.MainViewState
import com.startdown.sayuria.viewmodels.SampleViewModel
import com.startdown.sayuria.models.Sample
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

    private lateinit var vm: SampleViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val factory = SampleFactory(SampleRepository.instance)
            vm = ViewModelProvider(this, factory)
                .get(SampleViewModel::class.java).apply {
                viewState.observe(this@MainActivity, Observer(this@MainActivity::handleState))
            }

        initView()
    }

    private fun initView(){
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        botnav.setupWithNavController(navController)

    }

    private fun handleState(viewState: MainViewState?) {
        viewState?.let {
//            toggleLoading(it.loading)
            it.data?.let { data -> showData(data) }
//            it.error?.let { error -> showError(error) }
        }
    }


    private fun showData(data: MutableList<Sample>) {
        data.first().let {
        }
    }



}
