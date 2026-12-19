package com.rakha.servisku.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "perangkat",
    foreignKeys = [
        ForeignKey(
            entity = Pelanggan::class,
            parentColumns = ["idPelanggan"],
            childColumns = ["idPelanggan"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["idPelanggan"])],
)
data class Perangkat(
    @PrimaryKey(autoGenerate = true)
    val idPerangkat: Int = 0,
    val idPelanggan: Int,
    val merkLaptop: String,
    val keluhan: String,
)
