package com.foodies

import com.foodies.MenuItem
import android.annotation.SuppressLint
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MenuAdapter(private val menuItems: List<MenuItem>) :
    RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dishName: TextView = itemView.findViewById(R.id.dishName)
        val course: TextView = itemView.findViewById(R.id.course)
        val description: TextView = itemView.findViewById(R.id.description)
        val price: TextView = itemView.findViewById(R.id.price)

        // Optional: Add background view for better visual separation
        val itemCard: View = itemView.findViewById(R.id.price)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_menu, parent, false)
        return MenuViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val item = menuItems[position]

        // Set basic item data
        holder.dishName.text = item.dishName
        holder.course.text = item.course
        holder.description.text = item.description
        holder.price.text = "$${item.price}"

        // Set different colors for different courses
        when (item.course) {
            "Starters" -> {
                holder.course.setTextColor(Color.parseColor("#FF9800"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#FFF3E0"))
            }
            "Mains" -> {
                holder.course.setTextColor(Color.parseColor("#F44336"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#FFEBEE"))
            }
            "Desserts" -> {
                holder.course.setTextColor(Color.parseColor("#9C27B0"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#F3E5F5"))
            }
            "Beverages" -> {
                holder.course.setTextColor(Color.parseColor("#2196F3"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#E3F2FD"))
            }
            "Appetizers" -> {
                holder.course.setTextColor(Color.parseColor("#4CAF50"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#E8F5E8"))
            }
            else -> {
                holder.course.setTextColor(Color.parseColor("#757575"))
                holder.itemCard.setBackgroundColor(Color.parseColor("#FAFAFA"))
            }
        }

        holder.itemView.setOnClickListener {

        }
    }

    override fun getItemCount(): Int = menuItems.size

    }
