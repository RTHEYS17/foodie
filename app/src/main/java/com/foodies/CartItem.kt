package com.foodies

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CartItem(
    val menuItem: MenuItem,
    var quantity: Int = 1
) : Parcelable