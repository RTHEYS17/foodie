package com.foodies

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class QuickAddAdapter(
    private val dishes: List<MenuItem>,
    private val onItemChecked: (MenuItem, Boolean) -> Unit
) : RecyclerView.Adapter<QuickAddAdapter.QuickAddViewHolder>() {

    class QuickAddViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.quickAddCheckBox)
        val dishName: TextView = itemView.findViewById(R.id.quickAddDishName)
        val course: TextView = itemView.findViewById(R.id.quickAddCourse)
        val price: TextView = itemView.findViewById(R.id.quickAddPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuickAddViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quick_add, parent, false)
        return QuickAddViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuickAddViewHolder, position: Int) {
        val dish = dishes[position]

        holder.dishName.text = dish.dishName
        holder.course.text = dish.course
        holder.price.text = "$${dish.price}"

        holder.checkBox.setOnCheckedChangeListener(null) // Remove previous listener
        holder.checkBox.isChecked = false

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            onItemChecked(dish, isChecked)
        }
    }

    override fun getItemCount(): Int = dishes.size
}