package com.example.e_commerce

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import android.widget.TextView

class CartActivity : AppCompatActivity() {
    
    private lateinit var rvCartItems: RecyclerView
    private lateinit var tvTotal: TextView
    private lateinit var btnCheckout: MaterialButton
    private lateinit var btnBack: MaterialButton
    private lateinit var cartAdapter: CartAdapter
    private val cartItems = mutableListOf<CartItem>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)
        
        initViews()
        loadCartItems()
        setupRecyclerView()
        setupClickListeners()
        updateTotal()
    }
    
    private fun initViews() {
        rvCartItems = findViewById(R.id.rvCartItems)
        tvTotal = findViewById(R.id.tvTotal)
        btnCheckout = findViewById(R.id.btnCheckout)
        btnBack = findViewById(R.id.btnBack)
    }
    
    private fun loadCartItems() {
        val cartItemsList = intent.getParcelableArrayListExtra<CartItem>("cart_items")
        cartItemsList?.let {
            cartItems.addAll(it)
        }
    }
    
    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(
            cartItems = cartItems,
            onQuantityChanged = { updateTotal() },
            onItemRemoved = { position ->
                cartItems.removeAt(position)
                cartAdapter.notifyItemRemoved(position)
                updateTotal()
                
                if (cartItems.isEmpty()) {
                    Toast.makeText(this, "Cart is now empty", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        )
        
        rvCartItems.layoutManager = LinearLayoutManager(this)
        rvCartItems.adapter = cartAdapter
    }
    
    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }
        
        btnCheckout.setOnClickListener {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                val total = cartItems.sumOf { it.product.price * it.quantity }
                Toast.makeText(this, "Checkout completed! Total: $${String.format("%.2f", total)}", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
    
    private fun updateTotal() {
        val total = cartItems.sumOf { it.product.price * it.quantity }
        tvTotal.text = "$${String.format("%.2f", total)}"
    }
}
