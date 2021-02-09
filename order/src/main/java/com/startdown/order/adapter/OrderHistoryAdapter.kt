package com.startdown.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.startdown.base.utils.CurrencyID
import com.startdown.generalnetwork.model.Transaction
import com.startdown.order.R

class OrderHistoryAdapter: RecyclerView.Adapter<OrderHistoryAdapter.ViewHolder>() {
    val list = mutableListOf<Transaction>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.transaction_card, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.setView(list[position])
    }

    override fun getItemCount(): Int = list.size

    fun setData(mutableList: MutableList<Transaction>){
        list.clear()
        list.addAll(mutableList)
        notifyDataSetChanged()
    }

    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val uuid = view.findViewById<TextView>(R.id.uuid)
        val merchant = view.findViewById<TextView>(R.id.merchant)
        val address = view.findViewById<TextView>(R.id.address)
        val price = view.findViewById<TextView>(R.id.price)

        fun setView(transaction: Transaction){
            uuid.text = transaction.id
            merchant.text = transaction.merchant?.name
            address.text = transaction.shippingDetail?.address
            price.text = "+ "+CurrencyID.format(transaction.shippingPrice)
        }
    }
}