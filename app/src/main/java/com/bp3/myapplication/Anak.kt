package com.bp3.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Anak(
    val nama: String,
    var namaIbu: String,
    val status: String,
    val usia: String,
    val jenisKelamin: String,
    val tinggiBadan: String,
    val beratBadan: String,
    var riwayatPengukuran: MutableList<Pengukuran>
) : Parcelable
