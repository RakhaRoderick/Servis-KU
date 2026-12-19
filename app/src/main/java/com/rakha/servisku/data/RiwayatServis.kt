package com.rakha.servisku.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "riwayat_servis",
    foreignKeys = [
        ForeignKey(
            entity = Perangkat::class,
            parentColumns = ["idPerangkat"],
            childColumns = ["idPerangkat"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["idPerangkat"])],
)
data class RiwayatServis(
    @PrimaryKey(autoGenerate = true)
    val idServis: Int = 0,
    val idPerangkat: Int,
    val tindakan: String,
    val biaya: Long,
    val statusServis: String,
)
