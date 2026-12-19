package com.rakha.servisku.data

data class PerangkatDenganPelanggan(
    val idPerangkat: Int,
    val idPelanggan: Int,
    val namaPelanggan: String,
    val noWa: String,
    val merkLaptop: String,
    val keluhan: String
)

data class ServisDetail(
    val idServis: Int,
    val idPerangkat: Int,
    val idPelanggan: Int,
    val namaPelanggan: String,
    val noWa: String,
    val merkLaptop: String,
    val keluhan: String,
    val tindakan: String,
    val biaya: Long,
    val statusServis: String
)
