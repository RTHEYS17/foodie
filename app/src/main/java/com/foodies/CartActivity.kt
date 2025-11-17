package com.foodies

import android.content.DialogInterface
import com.foodies.MenuItem
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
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

        // Retrieve cart items from intent
        intent.getParcelableArrayListExtra<CartItem>("cartItems")?.let {
            cartItems.addAll(it)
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

        findViewById<Button>(R.id.checkoutButton).setOnClickListener {
            checkout()
        }

        findViewById<Button>(R.id.cartBackButton).setOnClickListener {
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
            AlertDialog.Builder(this)
                .setTitle("Confirm Checkout")
                .setMessage("Place order for ${cartItems.sumOf { it.quantity }} items totaling $${"%.2f".format(cartItems.sumOf { it.menuItem.price.toDouble() * it.quantity })}?")
                .setPositiveButton("Yes") { _: DialogInterface, _: Int ->
                    Toast.makeText(
                        this,
                        "Order placed successfully! Total: $${"%.2f".format(cartItems.sumOf { it.menuItem.price.toDouble() * it.quantity })}",
                        Toast.LENGTH_LONG
                    ).show()
                    cartItems.clear()
                    adapter.notifyDataSetChanged()
                    updateTotals()
                }
                .setNegativeButton("No", null)
                .show()
        } else {
            Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show()
        }
    }
}
