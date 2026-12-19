package com.rakha.servisku.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ServisDao {

    // --- Pelanggan ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPelanggan(pelanggan: Pelanggan): Long

    @Query("SELECT * FROM pelanggan ORDER BY idPelanggan DESC")
    fun getAllPelanggan(): Flow<List<Pelanggan>>

    @Delete
    suspend fun deletePelanggan(pelanggan: Pelanggan)

    // --- Perangkat ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerangkat(perangkat: Perangkat): Long

    @Query(
        """
        SELECT
            pr.idPerangkat,
            pr.idPelanggan,
            p.nama AS namaPelanggan,
            p.noWa,
            pr.merkLaptop,
            pr.keluhan
        FROM perangkat pr
        INNER JOIN pelanggan p ON pr.idPelanggan = p.idPelanggan
        ORDER BY pr.idPerangkat DESC
        """
    )
    fun getPerangkatDenganPelanggan(): Flow<List<PerangkatDenganPelanggan>>

    @Query("DELETE FROM perangkat WHERE idPerangkat = :idPerangkat")
    suspend fun deletePerangkatById(idPerangkat: Int)

    // --- Riwayat Servis ---
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRiwayatServis(riwayatServis: RiwayatServis): Long

    @Query("UPDATE riwayat_servis SET statusServis = :statusBaru WHERE idServis = :idServis")
    suspend fun updateStatusServis(idServis: Int, statusBaru: String)

    @Query("DELETE FROM riwayat_servis WHERE idServis = :idServis")
    suspend fun deleteRiwayatServisById(idServis: Int)

    // --- Query Gabungan Relasi (Pelanggan + Perangkat + RiwayatServis) ---
    @Query(
        """
        SELECT
            rs.idServis,
            rs.idPerangkat,
            pr.idPelanggan,
            p.nama AS namaPelanggan,
            p.noWa,
            pr.merkLaptop,
            pr.keluhan,
            rs.tindakan,
            rs.biaya,
            rs.statusServis
        FROM riwayat_servis rs
        INNER JOIN perangkat pr ON rs.idPerangkat = pr.idPerangkat
        INNER JOIN pelanggan p ON pr.idPelanggan = p.idPelanggan
        ORDER BY rs.idServis DESC
        """
    )
    fun getAllServisDetail(): Flow<List<ServisDetail>>
}
