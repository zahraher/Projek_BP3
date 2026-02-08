package com.bp3.myapplication

import androidx.annotation.DrawableRes

data class Edukasi(
    val title: String,
    val description: String,
    @DrawableRes val icon: Int,
    val category: String? = null
)
