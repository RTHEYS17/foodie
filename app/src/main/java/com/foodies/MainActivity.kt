package com.foodies

import MenuItem
import android.animation.ValueAnimator
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.view.animation.AccelerateDecelerateInterpolator
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val menuItems = mutableListOf<MenuItem>()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MenuAdapter
    private lateinit var totalItemsText: TextView

    companion object {
        private const val TAG = "MainActivity"
        const val ADD_ITEM_REQUEST = 1
        const val QUICK_ADD_REQUEST = 2
        const val VIEW_CART_REQUEST = 3
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d(TAG, "MainActivity created")

        initializeViews()
        setupRecyclerView()
        addSampleData()
        updateTotalItems()
    }

    private fun initializeViews() {
        totalItemsText = findViewById(R.id.totalItemsText)
        recyclerView = findViewById(R.id.recyclerView)

        val addButton: Button = findViewById(R.id.addButton)
        val addAllButton: Button = findViewById(R.id.addAllButton)
        val quickAddButton: Button = findViewById(R.id.quickAddButton)
        val viewCartButton: Button = findViewById(R.id.viewCartButton)

        // NEW: Choose Dish Button
        val chooseDishButton: Button = findViewById(R.id.chooseDishButton)
        chooseDishButton.setOnClickListener {
            Log.d(TAG, "Choose Dish button clicked")
            val intent = Intent(this, ChooseDishActivity::class.java)
            intent.putParcelableArrayListExtra("menuItems", ArrayList(menuItems))
            startActivity(intent)
        }

        addButton.setOnClickListener {
            Log.d(TAG, "Add button clicked")
            openAddItemActivity()
        }

        addAllButton.setOnClickListener {
            Log.d(TAG, "Add All button clicked")
            addAllItemsToCart()
        }

        quickAddButton.setOnClickListener {
            Log.d(TAG, "Quick Add button clicked")
            openQuickAddActivity()
        }

        viewCartButton.setOnClickListener {
            Log.d(TAG, "View Cart button clicked")
            openCartActivity()
        }
    }

    private fun setupRecyclerView() {
        adapter = MenuAdapter(menuItems)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun addSampleData() {
        if (menuItems.isEmpty()) {
            val sampleDishes = listOf(
                MenuItem("1", "Garlic Bread", "Freshly baked bread", "Starters", "5.99"),
                MenuItem("2", "Caesar Salad", "Crisp romaine lettuce", "Starters", "8.99"),
                MenuItem("6", "Grilled Salmon", "Atlantic salmon", "Mains", "22.99"),
                MenuItem("11", "Chocolate Lava Cake", "Molten cake", "Desserts", "7.99"),
                MenuItem("16", "Fresh Orange Juice", "Squeezed orange juice", "Beverages", "4.99")
            )

            menuItems.addAll(sampleDishes)
            adapter.notifyDataSetChanged()
        }
    }

    private fun MenuItem(id: String, dishName: String, dishDescription: String, menuItemCategory: String, price: String) {

    }

    private fun openAddItemActivity() {
        try {
            val intent = Intent(this, AddItemActivity::class.java)
            startActivityForResult(intent, ADD_ITEM_REQUEST)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening add item screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openQuickAddActivity() {
        try {
            val intent = Intent(this, QuickAddActivity::class.java)
            startActivityForResult(intent, QUICK_ADD_REQUEST)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening quick add screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openCartActivity() {
        try {
            val intent = Intent(this, CartActivity::class.java)
            val cartItems = menuItems.map { CartItem(it, 1) }
            intent.putExtra("cartItems", ArrayList(cartItems))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Error opening cart", Toast.LENGTH_SHORT).show()
        }
    }

    private fun addAllItemsToCart() {
        if (menuItems.isNotEmpty()) {
            val animator = ValueAnimator.ofFloat(1f, 1.2f, 1f)
            animator.duration = 400
            animator.interpolator = AccelerateDecelerateInterpolator()
            animator.addUpdateListener {
                totalItemsText.scaleX = it.animatedValue as Float
                totalItemsText.scaleY = it.animatedValue as Float
            }
            animator.start()

            Toast.makeText(this, "Added all items to cart!", Toast.LENGTH_SHORT).show()
            openCartActivity()
        } else {
            Toast.makeText(this, "No items to add!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
    }

    private fun updateTotalItems() {
        totalItemsText.text = "Total Menu Items: ${menuItems.size}"
    }
}

private fun <E> MutableList<E>.addAll(elements: List<Unit>) {

}
