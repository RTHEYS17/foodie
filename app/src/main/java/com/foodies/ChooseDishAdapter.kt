package com.foodies

import com.foodies.MenuItem
import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChooseDishAdapter(
    private val dishes: MutableList<MenuItem>,
    private val onDishSelected: (MenuItem) -> Unit
) : RecyclerView.Adapter<ChooseDishAdapter.DishViewHolder>() {

    private var selectedPosition = -1

    inner class DishViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dishNameText: TextView = itemView.findViewById(R.id.dishNameText)
        val dishRadio: RadioButton = itemView.findViewById(R.id.dishRadioButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DishViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_choose_dish, parent, false)
        return DishViewHolder(view)
    }

    override fun onBindViewHolder(holder: DishViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val dish = dishes[position]
        holder.dishNameText.text = dish.dishName
        holder.dishRadio.isChecked = position == selectedPosition

        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
            onDishSelected(dish)
        }

        holder.dishRadio.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)
            onDishSelected(dish)
        }
    }

    override fun getItemCount(): Int = dishes.size
}
