package com.rakha.servisku.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pelanggan")
data class Pelanggan(
    @PrimaryKey(autoGenerate = true)
    val idPelanggan: Int = 0,
    val nama: String,
    val noWa: String,
)
