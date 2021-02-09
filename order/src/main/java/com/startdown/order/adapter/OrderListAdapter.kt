package com.startdown.order.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.startdown.base.utils.CurrencyID
import com.startdown.generalnetwork.model.Order
import com.startdown.order.R

class OrderListAdapter: RecyclerView.Adapter<OrderListAdapter.ViewHolder>() {
    private val items = mutableListOf<Order>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        return ViewHolder(
            LayoutInflater.from(parent.context).inflate(R.layout.card_order, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindItem(items[position])
    }

    override fun getItemCount() = items.size

    fun setItem(mutableList: MutableList<Order>?){
        items.clear()
        mutableList?.let {
            items.addAll(it)
        }
        notifyDataSetChanged()
    }


    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val name: TextView = view.findViewById(R.id.name)
        val photo: ImageView = view.findViewById(R.id.image)
        val price: TextView = view.findViewById(R.id.price)
        val totalOrder: TextView = view.findViewById(R.id.totalOrder)
        val unit: TextView = view.findViewById(R.id.unit)


        fun bindItem(order: Order){
            val product = order.product!!
            name.text = product.name
            totalOrder.text = order.totalItems.toString()
            unit.text = product.stock?.unit
            Glide.with(itemView).load(product.images?.get(0)).into(photo)

            price.text = itemView.resources.getString(R.string.price_per_unit,
                CurrencyID.format(product.price?.finalPrice), product.stock?.unit)

        }
    }
}