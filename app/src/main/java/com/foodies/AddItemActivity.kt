package com.foodies

import com.foodies.MenuItem
import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class AddItemActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)


        val dishNameEditText = findViewById<EditText>(R.id.dishNameEditText)
        val descriptionEditText = findViewById<EditText>(R.id.descriptionEditText)
        val priceEditText = findViewById<EditText>(R.id.priceEditText)
        val courseRadioGroup = findViewById<RadioGroup>(R.id.courseRadioGroup)
        val submitButton = findViewById<Button>(R.id.submitButton)
        val cancelButton = findViewById<Button>(R.id.cancelButton)

        var selectedCourse = "Starters"


        if (courseRadioGroup.childCount > 0) {
            val firstRadioButton = courseRadioGroup.getChildAt(0) as RadioButton
            firstRadioButton.isChecked = true
        }


        courseRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            selectedCourse = when (checkedId) {
                R.id.radioStarters -> "Starters"
                R.id.radioMains -> "Mains"
                R.id.radioDesserts -> "Desserts"
                R.id.radioBeverages -> "Beverages"
                R.id.radioAppetizers -> "Appetizers"
                else -> "Starters"
            }
        }


        submitButton.setOnClickListener {
            val dishName = dishNameEditText.text.toString().trim()
            val description = descriptionEditText.text.toString().trim()
            val price = priceEditText.text.toString().trim()

            // Validate input
            if (dishName.isEmpty()) {
                Toast.makeText(this, "Please enter dish name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (description.isEmpty()) {
                Toast.makeText(this, "Please enter description", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (price.isEmpty()) {
                Toast.makeText(this, "Please enter price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            try {
                val priceValue = price.toDouble()
                if (priceValue <= 0) {
                    Toast.makeText(this, "Please enter a valid price", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Please enter a valid price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val newItem = MenuItem(
                id = System.currentTimeMillis().toString(),
                dishName = dishName,
                description = description,
                course = selectedCourse,
                price = price
            )


            val resultIntent = Intent()
            resultIntent.putExtra("newItem", newItem)
            setResult(RESULT_OK, resultIntent)
            finish()
        }


        cancelButton.setOnClickListener {
            finish()
        }
    }

    private fun MenuItem(id: Any, dishName: Any, description: Any, course: Any, price: Any) {

    }

}

private fun Any.putExtra(s: String, newItem: Unit) {
    TODO("Not yet implemented")
}
