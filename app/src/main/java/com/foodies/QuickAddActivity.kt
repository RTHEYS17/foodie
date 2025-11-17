package com.foodies

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class QuickAddActivity : AppCompatActivity() {

    private val selectedItems = mutableListOf<MenuItem>()
    private lateinit var adapter: QuickAddAdapter
    private lateinit var addSelectedButton: Button

    // Predefined list of popular dishes
    private val popularDishes = listOf(
        MenuItem("101", "Garlic Bread", "Freshly baked bread with garlic butter", "Starters", "5.99", ""),
        MenuItem("102", "Caesar Salad", "Crisp romaine with Caesar dressing", "Starters", "8.99", ""),
        MenuItem("103", "Bruschetta", "Toasted bread with tomatoes and basil", "Starters", "7.99", ""),
        MenuItem("104", "Grilled Salmon", "Atlantic salmon with lemon butter", "Mains", "22.99", ""),
        MenuItem("105", "Beef Burger", "Angus beef patty with cheese", "Mains", "16.99", ""),
        MenuItem("106", "Chicken Parmesan", "Breaded chicken with tomato sauce", "Mains", "18.99", ""),
        MenuItem("107", "Chocolate Cake", "Warm chocolate lava cake", "Desserts", "7.99", ""),
        MenuItem("108", "Tiramisu", "Classic Italian dessert", "Desserts", "8.99", ""),
        MenuItem("109", "Orange Juice", "Freshly squeezed orange juice", "Beverages", "4.99", ""),
        MenuItem("110", "Mozzarella Sticks", "Breaded cheese with marinara", "Appetizers", "6.99", ""),
        MenuItem("111", "Chicken Wings", "Crispy wings with choice of sauce", "Appetizers", "12.99", ""),
        MenuItem("112", "French Fries", "Crispy golden fries", "Appetizers", "4.99", ""),
        MenuItem("113", "Onion Rings", "Crispy battered onion rings", "Appetizers", "5.99", ""),
        MenuItem("114", "Iced Tea", "Fresh brewed iced tea", "Beverages", "3.99", ""),
        MenuItem("115", "Coffee", "Freshly brewed coffee", "Beverages", "2.99", "")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quick_add)

        setupRecyclerView()
        setupButtons()
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.quickAddRecyclerView)
        adapter = QuickAddAdapter(popularDishes) { item , isChecked ->
            if (isChecked) {
                if (!selectedItems.contains(item)) selectedItems.add(item)
            } else {
                selectedItems.remove(item)
            }
            updateAddButton()
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun setupButtons() {
        addSelectedButton = findViewById(R.id.addSelectedButton)
        val backButton = findViewById<Button>(R.id.quickAddBackButton)

        addSelectedButton.setOnClickListener {
            addSelectedToMenu()
        }

        backButton.setOnClickListener {
            finish()
        }

        updateAddButton()
    }

    private fun updateAddButton() {
        addSelectedButton.text = "Add Selected (${selectedItems.size})"
        addSelectedButton.isEnabled = selectedItems.isNotEmpty()
    }

    private fun addSelectedToMenu() {
        val resultIntent = Intent().apply {
            putParcelableArrayListExtra("selectedItems", ArrayList(selectedItems))
        }
        setResult(RESULT_OK, resultIntent)
        finish()

        Toast.makeText(this, "Added ${selectedItems.size} items to menu!", Toast.LENGTH_SHORT).show()
    }
}
