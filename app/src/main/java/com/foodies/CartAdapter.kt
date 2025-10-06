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

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val dishNameText: TextView = itemView.findViewById(R.id.cartDishName)
        val priceText: TextView = itemView.findViewById(R.id.cartPrice)
        val quantityText: TextView = itemView.findViewById(R.id.cartQuantity)
        val itemTotalPriceText: TextView = itemView.findViewById(R.id.cartItemTotalPrice)
        val increaseButton: Button = itemView.findViewById(R.id.increaseButton)
        val decreaseButton: Button = itemView.findViewById(R.id.decreaseButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]

        holder.dishNameText.text = cartItem.menuItem.dishName
        holder.priceText.text = "$${cartItem.menuItem.price} each"
        holder.quantityText.text = cartItem.quantity.toString()
        val total = cartItem.menuItem.price.toDouble() * cartItem.quantity
        holder.itemTotalPriceText.text = "$${"%.2f".format(total)}"

        holder.increaseButton.setOnClickListener {
            val newQuantity = cartItem.quantity + 1
            onQuantityChanged(cartItem, newQuantity)
        }

        holder.decreaseButton.setOnClickListener {
            val newQuantity = cartItem.quantity - 1
            onQuantityChanged(cartItem, newQuantity)
        }
    }

    override fun getItemCount(): Int = cartItems.size
}
