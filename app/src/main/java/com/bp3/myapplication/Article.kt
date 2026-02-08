package com.bp3.myapplication

import androidx.annotation.DrawableRes

data class Article(
    val title: String,
    val description: String,
    @DrawableRes val icon: Int
)
