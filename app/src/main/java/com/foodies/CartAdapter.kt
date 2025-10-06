package com.foodies

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onQuantityChanged: (CartItem, Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dishName: TextView = itemView.findViewById(R.id.cartDishName)
        val price: TextView = itemView.findViewById(R.id.cartPrice)
        val quantity: TextView = itemView.findViewById(R.id.cartQuantity)
        val increaseButton: Button = itemView.findViewById(R.id.increaseButton)
        val decreaseButton: Button = itemView.findViewById(R.id.decreaseButton)
        val totalPrice: TextView = itemView.findViewById(R.id.cartItemTotalPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val menuItem = cartItem.menuItem

        holder.dishName.text = menuItem.dishName
        holder.price.text = "$${menuItem.price} each"
        holder.quantity.text = cartItem.quantity.toString()

        val itemTotal = menuItem.price.toDouble() * cartItem.quantity
        holder.totalPrice.text = "$${"%.2f".format(itemTotal)}"

        holder.increaseButton.setOnClickListener {
            onQuantityChanged(cartItem, cartItem.quantity + 1)
        }

        holder.decreaseButton.setOnClickListener {
            onQuantityChanged(cartItem, cartItem.quantity - 1)
        }
    }

    override fun getItemCount(): Int = cartItems.size
}