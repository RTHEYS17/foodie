package com.foodies

import com.foodies.MenuItem
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ChooseDishActivity : AppCompatActivity() {

    private lateinit var categorySpinner: Spinner
    private lateinit var dishRecyclerView: RecyclerView
    private lateinit var adapter: ChooseDishAdapter
    private val allMenuItems = mutableListOf<MenuItem>()
    private val filteredItems = mutableListOf<MenuItem>()
    private var selectedItem: MenuItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_choose_dish)

        categorySpinner = findViewById(R.id.categorySpinner)
        dishRecyclerView = findViewById(R.id.dishRecyclerView)
        val addButton: Button = findViewById(R.id.addDishButton)

        // Receive menu items from MainActivity safely
        val received = intent.getParcelableArrayListExtra<MenuItem>("menuItems")
        if (received.isNullOrEmpty()) {
            Toast.makeText(this, "No menu items received!", Toast.LENGTH_SHORT).show()
            finish()
            return
        } else {
            allMenuItems.addAll(received)
        }

        setupCategorySpinner()
        setupRecyclerView()

        addButton.setOnClickListener {
            if (selectedItem != null) {
                // Pass the selected dish back to MainActivity
                val resultIntent = Intent()
                resultIntent.putExtra("selectedDish", selectedItem)
                setResult(RESULT_OK, resultIntent)
                finish()
            } else {
                Toast.makeText(this, "Please select a dish", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupCategorySpinner() {
        val categories = allMenuItems.map { it.menuItemCategory }.toSet().toList()
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = spinnerAdapter

        categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent: AdapterView<*>?) {}
            override fun onItemSelected(parent: AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                val selectedCategory = categories[position]
                filterDishes(selectedCategory)
            }
        }
    }

    private fun setupRecyclerView() {
        adapter = ChooseDishAdapter(filteredItems) { selected ->
            selectedItem = selected
        }
        dishRecyclerView.layoutManager = LinearLayoutManager(this)
        dishRecyclerView.adapter = adapter
    }

    private fun filterDishes(category: String) {
        filteredItems.clear()
        filteredItems.addAll(allMenuItems.filter { it.menuItemCategory == category })
        adapter.notifyDataSetChanged()
    }
}


