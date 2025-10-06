package com.foodies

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
                MenuItem("1", "Garlic Bread", "Freshly baked bread with garlic butter and herbs", "Starters", "5.99"),
                MenuItem("2", "Caesar Salad", "Crisp romaine lettuce with Caesar dressing and croutons", "Starters", "8.99"),
                MenuItem("3", "Bruschetta", "Toasted bread topped with tomatoes, garlic, and basil", "Starters", "7.99"),
                MenuItem("4", "Spring Rolls", "Crispy vegetable spring rolls with sweet chili sauce", "Starters", "6.99"),
                MenuItem("5", "Soup of the Day", "Chef's special soup served with bread", "Starters", "6.49"),

                MenuItem("6", "Grilled Salmon", "Atlantic salmon with lemon butter sauce and vegetables", "Mains", "22.99"),
                MenuItem("7", "Beef Burger", "Angus beef patty with cheese, lettuce, and special sauce", "Mains", "16.99"),
                MenuItem("8", "Chicken Parmesan", "Breaded chicken with tomato sauce and melted cheese", "Mains", "18.99"),
                MenuItem("9", "Vegetable Pasta", "Fresh pasta with seasonal vegetables in garlic sauce", "Mains", "15.99"),
                MenuItem("10", "Fish and Chips", "Beer-battered cod with french fries and tartar sauce", "Mains", "17.99"),

                MenuItem("11", "Chocolate Lava Cake", "Warm chocolate cake with molten center and vanilla ice cream", "Desserts", "7.99"),
                MenuItem("12", "Tiramisu", "Classic Italian dessert with coffee-soaked ladyfingers", "Desserts", "8.99"),
                MenuItem("13", "Cheesecake", "New York style cheesecake with berry compote", "Desserts", "8.99"),
                MenuItem("14", "Apple Pie", "Warm apple pie with cinnamon and vanilla ice cream", "Desserts", "7.49"),
                MenuItem("15", "Ice Cream Sundae", "Vanilla ice cream with chocolate sauce and nuts", "Desserts", "6.99"),

                MenuItem("16", "Fresh Orange Juice", "Freshly squeezed orange juice", "Beverages", "4.99"),
                MenuItem("17", "Iced Tea", "Fresh brewed iced tea with lemon", "Beverages", "3.99"),
                MenuItem("18", "Cappuccino", "Freshly brewed coffee with steamed milk", "Beverages", "4.49"),
                MenuItem("19", "Soda", "Coca-Cola, Sprite, or Fanta", "Beverages", "2.99"),
                MenuItem("20", "Mineral Water", "Still or sparkling bottled water", "Beverages", "2.49"),

                MenuItem("21", "Mozzarella Sticks", "Breaded mozzarella cheese with marinara sauce", "Appetizers", "6.99"),
                MenuItem("22", "Chicken Wings", "Crispy wings with your choice of sauce", "Appetizers", "12.99"),
                MenuItem("23", "Nachos", "Tortilla chips with cheese, jalapeños, and salsa", "Appetizers", "10.99"),
                MenuItem("24", "Onion Rings", "Crispy battered onion rings with dipping sauce", "Appetizers", "5.99"),
                MenuItem("25", "Stuffed Mushrooms", "Mushrooms stuffed with cheese and herbs", "Appetizers", "8.99")
            )

            menuItems.addAll(sampleDishes)
            adapter.notifyDataSetChanged()
        }
    }

    private fun openAddItemActivity() {
        Log.d(TAG, "Opening AddItemActivity")

        try {
            val intent = Intent(this, AddItemActivity::class.java)
            startActivityForResult(intent, ADD_ITEM_REQUEST)
            Log.d(TAG, "AddItemActivity started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error starting AddItemActivity: ${e.message}", e)
            Toast.makeText(this, "Error opening add item screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openQuickAddActivity() {
        Log.d(TAG, "Opening QuickAddActivity")

        try {
            val intent = Intent(this, QuickAddActivity::class.java)
            startActivityForResult(intent, QUICK_ADD_REQUEST)
            Log.d(TAG, "QuickAddActivity started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error starting QuickAddActivity: ${e.message}", e)
            Toast.makeText(this, "Error opening quick add screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openCartActivity() {
        Log.d(TAG, "Opening CartActivity")

        try {
            val intent = Intent(this, CartActivity::class.java)
            // Convert menu items to cart items (each item starts with quantity 1)
            val cartItems = menuItems.map { CartItem(it, 1) }
            intent.putExtra("cartItems", ArrayList(cartItems))
            startActivity(intent)
            Log.d(TAG, "CartActivity started successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Error starting CartActivity: ${e.message}", e)
            Toast.makeText(this, "Error opening cart", Toast.LENGTH_SHORT).show()
        }
    }

    private fun addAllItemsToCart() {
        if (menuItems.isNotEmpty()) {
            // Pulse animation
            val animator = ValueAnimator.ofFloat(1f, 1.2f, 1f)
            animator.duration = 400
            animator.interpolator = AccelerateDecelerateInterpolator()
            animator.addUpdateListener {
                totalItemsText.scaleX = it.animatedValue as Float
                totalItemsText.scaleY = it.animatedValue as Float
            }
            animator.start()

            Toast.makeText(this, "Added all ${menuItems.size} items to cart!", Toast.LENGTH_SHORT).show()

            // Optionally open cart after adding all items
            openCartActivity()
        } else {
            Toast.makeText(this, "No items to add!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.d(TAG, "onActivityResult: requestCode=$requestCode, resultCode=$resultCode")

        if (requestCode == ADD_ITEM_REQUEST && resultCode == RESULT_OK) {
            val newItem = data?.getParcelableExtra<MenuItem>("newItem")
            if (newItem != null) {
                menuItems.add(newItem)
                adapter.notifyItemInserted(menuItems.size - 1)
                updateTotalItems()
                Toast.makeText(this, "${newItem.dishName} added to menu!", Toast.LENGTH_SHORT).show()
            }
        } else if (requestCode == QUICK_ADD_REQUEST && resultCode == RESULT_OK) {
            val selectedItems = data?.getParcelableArrayListExtra<MenuItem>("selectedItems")
            selectedItems?.let { items ->
                if (items.isNotEmpty()) {
                    val startPosition = menuItems.size
                    menuItems.addAll(items)
                    adapter.notifyItemRangeInserted(startPosition, items.size)
                    updateTotalItems()
                    Toast.makeText(this, "Added ${items.size} items to menu!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun updateTotalItems() {
        totalItemsText.text = "Total Menu Items: ${menuItems.size}"
    }
}