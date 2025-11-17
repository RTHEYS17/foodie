package com.foodies

import MenuItem
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class QuickAddAdapter(
    private val menuItems: List<MenuItem>,
    private val onItemSelected: (MenuItem, Boolean) -> Unit
) : RecyclerView.Adapter<QuickAddAdapter.QuickAddViewHolder>() {

    inner class QuickAddViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.quickAddCheckBox)
        val dishNameText: TextView = itemView.findViewById(R.id.quickAddDishName)
        val courseText: TextView = itemView.findViewById(R.id.quickAddCourse)
        val priceText: TextView = itemView.findViewById(R.id.quickAddPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuickAddViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quick_add, parent, false)
        return QuickAddViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuickAddViewHolder, position: Int) {
        val menuItem = menuItems[position]

        // Use the correct property names from your MenuItem
        holder.dishNameText.text = menuItem.dishName
        holder.courseText.text = menuItem.menuItemCategory
        holder.priceText.text = "$${menuItem.price}"

        // Reset listener to avoid recycled view issues
        holder.checkBox.setOnCheckedChangeListener(null)
        holder.checkBox.isChecked = false

        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            onItemSelected(menuItem, isChecked)
        }
    }

    override fun getItemCount(): Int = menuItems.size
}




