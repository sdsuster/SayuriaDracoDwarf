package com.startdown.product

import android.graphics.Paint
import android.view.*
import android.widget.Filter
import android.widget.Filterable
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.material.chip.Chip
import com.startdown.base.utils.CurrencyID
import com.startdown.generalnetwork.model.Product
import java.lang.Exception
import java.util.*

class ProductsListAdapter: RecyclerView.Adapter<ProductsListAdapter.ProductViewHolder>(), Filterable {
    val products: MutableList<Product> = mutableListOf()
    var originalProducts: MutableList<Product>? = null

    fun setProducts(products: MutableList<Product>?){
//        this.products.clear()
        originalProducts = products
//        products?.let {
//            this.products.addAll(it)
//        }
//        notifyDataSetChanged()
    }

    fun deleteProduct(product: Product){
        val idx = products.indexOf(product)
        notifyItemRemoved(idx)
        this.products.removeAt(idx)
    }
    fun addProduct(product: Product){
        this.products.add(0, product)
        notifyItemInserted(0)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.product_card, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.setView(products[position])
    }

    override fun getItemCount(): Int = products.size
    class ProductViewHolder(view: View): RecyclerView.ViewHolder(view){
        val image = view.findViewById<ImageView>(R.id.image)
        val name = view.findViewById<TextView>(R.id.name)
        val price = view.findViewById<TextView>(R.id.price)
        val moreButton = view.findViewById<TextView>(R.id.moreButton)
        val originalPrice: TextView = view.findViewById(R.id.originalPrice)
        val discount: Chip = view.findViewById(R.id.percentDiscount)

        fun setView(product: Product){
            Glide.with(itemView).load(product.images?.get(0)).into(image)
            name.text = product.name

            product.price?.discount?.value?.let {

                if( it > 0 ){
                    originalPrice.text = CurrencyID.format(product.price?.original)
                    originalPrice.paintFlags = Paint.STRIKE_THRU_TEXT_FLAG

                    discount.text = itemView.context.getString(R.string.percent_off, product.price?.discount?.value)
                    price.text = CurrencyID.format(product.price?.finalPrice)
                }else{
                    originalPrice.visibility = View.GONE
                    discount.visibility = View.GONE
                    price.text = CurrencyID.format(product.price?.original)
                }
            }

            if(product.deleting){
                itemView.isEnabled = false
                moreButton.isEnabled = false
                itemView.alpha = 0.5f
            }else{
                itemView.isEnabled = true
                moreButton.isEnabled = true
                itemView.alpha = 1f
            }
        }
    }

    override fun getFilter(): Filter = mFilter

    val mFilter =  object :Filter(){
        override fun performFiltering(constraint: CharSequence?): FilterResults {

            val filtered = originalProducts?.filter {
                return@filter try {
                    it.name!!.toLowerCase().contains(constraint.toString().toLowerCase())
                }catch (e: Exception){
                    false
                }
            }
            if(filtered.isNullOrEmpty())
                return FilterResults()
            else{
                return FilterResults().apply {
                    count = filtered.size
                    values = filtered
                }
            }

        }

        override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
            try {
                products.clear()
                products.addAll(results?.values as List<Product>)
                notifyDataSetChanged()
            }catch (e: Exception){
            }
        }

    }
}