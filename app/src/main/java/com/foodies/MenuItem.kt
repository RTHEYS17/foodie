package com.foodies

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MenuItem(
    val id: String,
    val dishName: String,
    val dishDescription: String,
    val menuItemCategory: String,
    val price: String,
    val description: String
) : Parcelable {

    val course: CharSequence?
        get() {
            TODO()
        }
}
