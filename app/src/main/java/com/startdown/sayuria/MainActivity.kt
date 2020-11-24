package com.startdown.sayuria

import BaseEntity
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.startdown.sayuria.datastores.factories.SampleFactory
import com.startdown.sayuria.datastores.repositories.SampleRepository
import com.startdown.sayuria.datastores.viewmodels.MainViewState
import com.startdown.sayuria.datastores.viewmodels.SampleViewModel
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
            textbox.text = it.name
        }
    }



}
