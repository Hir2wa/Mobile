package com.example.e_commerce

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onQuantityChanged: () -> Unit,
    private val onItemRemoved: (Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProduct: ImageView = itemView.findViewById(R.id.ivProduct)
        val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvProductPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val btnDecrease: MaterialButton = itemView.findViewById(R.id.btnDecrease)
        val btnIncrease: MaterialButton = itemView.findViewById(R.id.btnIncrease)
        val btnRemove: MaterialButton = itemView.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val product = cartItem.product
        
        holder.ivProduct.setImageResource(product.imageResId)
        holder.tvProductName.text = product.name
        holder.tvProductPrice.text = "$${String.format("%.2f", product.price)}"
        holder.tvQuantity.text = cartItem.quantity.toString()
        
        holder.btnDecrease.setOnClickListener {
            if (cartItem.quantity > 1) {
                cartItem.quantity--
                holder.tvQuantity.text = cartItem.quantity.toString()
                onQuantityChanged()
            }
        }
        
        holder.btnIncrease.setOnClickListener {
            cartItem.quantity++
            holder.tvQuantity.text = cartItem.quantity.toString()
            onQuantityChanged()
        }
        
        holder.btnRemove.setOnClickListener {
            onItemRemoved(position)
        }
    }

    override fun getItemCount(): Int = cartItems.size
}
