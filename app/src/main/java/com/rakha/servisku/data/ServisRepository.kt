package com.rakha.servisku.data

import kotlinx.coroutines.flow.Flow

class ServisRepository(private val servisDao: ServisDao) {

    val allPelanggan: Flow<List<Pelanggan>> = servisDao.getAllPelanggan()
    val allPerangkatDenganPelanggan: Flow<List<PerangkatDenganPelanggan>> =
        servisDao.getPerangkatDenganPelanggan()
    val allServisDetail: Flow<List<ServisDetail>> = servisDao.getAllServisDetail()

    suspend fun tambahPelanggan(pelanggan: Pelanggan): Long {
        return servisDao.insertPelanggan(pelanggan)
    }

    suspend fun hapusPelanggan(pelanggan: Pelanggan) {
        servisDao.deletePelanggan(pelanggan)
    }

    suspend fun tambahPerangkat(perangkat: Perangkat): Long {
        return servisDao.insertPerangkat(perangkat)
    }

    suspend fun hapusPerangkatById(idPerangkat: Int) {
        servisDao.deletePerangkatById(idPerangkat)
    }

    suspend fun tambahRiwayatServis(riwayatServis: RiwayatServis): Long {
        return servisDao.insertRiwayatServis(riwayatServis)
    }

    suspend fun updateStatusServis(idServis: Int, statusBaru: String) {
        servisDao.updateStatusServis(idServis, statusBaru)
    }

    suspend fun hapusRiwayatServisById(idServis: Int) {
        servisDao.deleteRiwayatServisById(idServis)
    }
}
