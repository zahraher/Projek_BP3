package com.bp3.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Pengukuran(
    val tanggal: String,
    val tinggiBadan: String,
    val beratBadan: String,
    val status: String
) : Parcelable
