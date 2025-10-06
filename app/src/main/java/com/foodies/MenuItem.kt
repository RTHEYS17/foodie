package com.foodies

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class MenuItem(
    val id: String,
    val dishName: String,
    val description: String,
    val course: String,
    val price: String
) : Parcelable