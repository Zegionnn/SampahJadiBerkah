package com.example.aplikasisampah.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Sampah(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val jenis: String,
    val berat: Double,
    val tanggal: String,
    val dikonfirmasi: Boolean = false
)
