package com.foodies

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartActivity : AppCompatActivity() {

    private val cartItems = mutableListOf<CartItem>()
    private lateinit var adapter: CartAdapter
    private lateinit var totalPriceText: TextView
    private lateinit var totalItemsText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        // Get cart items from intent
        val items = intent.getParcelableArrayListExtra<CartItem>("cartItems")
        if (items != null) {
            cartItems.addAll(items)
        }

        setupRecyclerView()
        setupViews()
        updateTotals()
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.cartRecyclerView)
        adapter = CartAdapter(cartItems) { item, quantity ->
            updateItemQuantity(item, quantity)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupViews() {
        totalPriceText = findViewById(R.id.totalPriceText)
        totalItemsText = findViewById(R.id.totalItemsText)

        val checkoutButton = findViewById<Button>(R.id.checkoutButton)
        val backButton = findViewById<Button>(R.id.cartBackButton)

        checkoutButton.setOnClickListener {
            checkout()
        }

        backButton.setOnClickListener {
            finish()
        }
    }

    private fun updateItemQuantity(item: CartItem, quantity: Int) {
        if (quantity <= 0) {
            cartItems.remove(item)
        } else {
            item.quantity = quantity
        }
        adapter.notifyDataSetChanged()
        updateTotals()
    }

    private fun updateTotals() {
        val totalItems = cartItems.sumOf { it.quantity }
        val totalPrice = cartItems.sumOf { it.menuItem.price.toDouble() * it.quantity }

        totalItemsText.text = "Total Items: $totalItems"
        totalPriceText.text = "Total Price: $${"%.2f".format(totalPrice)}"
    }

    private fun checkout() {
        if (cartItems.isNotEmpty()) {
            Toast.makeText(this, "Order placed successfully! Total: $${"%.2f".format(cartItems.sumOf { it.menuItem.price.toDouble() * it.quantity })}", Toast.LENGTH_LONG).show()
            cartItems.clear()
            adapter.notifyDataSetChanged()
            updateTotals()
        } else {
            Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show()
        }
    }
}