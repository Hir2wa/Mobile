package com.example.e_commerce

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class WelcomeActivity : AppCompatActivity() {
    
    private lateinit var rvProducts: RecyclerView
    private lateinit var btnCart: MaterialButton
    private lateinit var productAdapter: ProductAdapter
    private val cartItems = mutableListOf<CartItem>()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)
        
        initViews()
        setupRecyclerView()
        setupClickListeners()
    }
    
    private fun initViews() {
        rvProducts = findViewById(R.id.rvProducts)
        btnCart = findViewById(R.id.btnCart)
    }
    
    private fun setupRecyclerView() {
        val products = getSampleProducts()
        productAdapter = ProductAdapter(products) { product ->
            addToCart(product)
        }
        
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = productAdapter
    }
    
    private fun setupClickListeners() {
        btnCart.setOnClickListener {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, CartActivity::class.java)
                intent.putParcelableArrayListExtra("cart_items", ArrayList(cartItems))
                startActivity(intent)
            }
        }
    }
    
    private fun addToCart(product: Product) {
        val existingItem = cartItems.find { it.product.id == product.id }
        
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(CartItem(product, 1))
        }
        
        updateCartButton()
        Toast.makeText(this, "${product.name} added to cart!", Toast.LENGTH_SHORT).show()
    }
    
    private fun updateCartButton() {
        val totalItems = cartItems.sumOf { it.quantity }
        btnCart.text = "Cart ($totalItems)"
    }
    
    private fun getSampleProducts(): List<Product> {
        return listOf(
            Product(
                id = 1,
                name = "Wireless Headphones",
                price = 99.99,
                description = "High-quality wireless headphones with noise cancellation",
                imageResId = R.drawable.item0001
            ),
            Product(
                id = 2,
                name = "Smart Watch",
                price = 199.99,
                description = "Advanced smartwatch with fitness tracking and notifications",
                imageResId = R.drawable.item0002
            ),
            Product(
                id = 3,
                name = "Bluetooth Speaker",
                price = 79.99,
                description = "Portable Bluetooth speaker with excellent sound quality",
                imageResId = R.drawable.item0003
            )
        )
    }
}
