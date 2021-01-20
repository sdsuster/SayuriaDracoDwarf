package com.startdown.order

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.startdown.order.databinding.ActivityDetailTransactionBinding
import com.startdown.generalnetwork.model.Transaction
import com.startdown.order.vm.DetailTransactionVMFactory
import com.startdown.order.vm.DetailTransactionViewModel
import kotlinx.android.synthetic.main.activity_detail_transaction.*

class DetailTransactionActivity : AppCompatActivity() {
    companion object{
        const val DETAIL_TRANSACTION_STRING = "detail_transaction"
    }

    lateinit var vm: DetailTransactionViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vm = ViewModelProvider(this, DetailTransactionVMFactory())
            .get(DetailTransactionViewModel::class.java)
            .apply { setData(intent.getSerializableExtra(DETAIL_TRANSACTION_STRING) as Transaction) }
        DataBindingUtil.setContentView<ActivityDetailTransactionBinding>(this, R.layout.activity_detail_transaction)
            .apply {
                this.vm = this@DetailTransactionActivity.vm
                lifecycleOwner = this@DetailTransactionActivity
            }

        toolbar.setNavigationOnClickListener { finish() }
    }

}