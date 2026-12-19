package com.rakha.servisku.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.rakha.servisku.data.Pelanggan
import com.rakha.servisku.data.Perangkat
import com.rakha.servisku.data.PerangkatDenganPelanggan
import com.rakha.servisku.data.RiwayatServis
import com.rakha.servisku.data.ServisDatabase
import com.rakha.servisku.data.ServisDetail
import com.rakha.servisku.data.ServisRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ServisViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ServisRepository

    val pelangganList: StateFlow<List<Pelanggan>>
    val perangkatList: StateFlow<List<PerangkatDenganPelanggan>>
    val servisDetailList: StateFlow<List<ServisDetail>>

    init {
        val dao = ServisDatabase.getDatabase(application).servisDao()
        repository = ServisRepository(dao)

        pelangganList = repository.allPelanggan.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )
        perangkatList = repository.allPerangkatDenganPelanggan.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )
        servisDetailList = repository.allServisDetail.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList(),
        )
    }

    fun tambahPelanggan(nama: String, noWa: String) {
        if ((nama.isBlank()) || (noWa.isBlank())) return
        viewModelScope.launch {
            repository.tambahPelanggan(
                Pelanggan(
                    nama = nama.trim(),
                    noWa = noWa.trim(),
                ),
            )
        }
    }

    fun hapusPelanggan(pelanggan: Pelanggan) {
        viewModelScope.launch {
            repository.hapusPelanggan(pelanggan)
        }
    }

    fun tambahPerangkat(idPelanggan: Int, merkLaptop: String, keluhan: String) {
        if ((idPelanggan <= 0) || (merkLaptop.isBlank()) || (keluhan.isBlank())) return
        viewModelScope.launch {
            repository.tambahPerangkat(
                Perangkat(
                    idPelanggan = idPelanggan,
                    merkLaptop = merkLaptop.trim(),
                    keluhan = keluhan.trim(),
                ),
            )
        }
    }

    fun hapusPerangkat(idPerangkat: Int) {
        viewModelScope.launch {
            repository.hapusPerangkatById(idPerangkat)
        }
    }

    fun tambahRiwayatServis(
        idPerangkat: Int,
        tindakan: String,
        biaya: Long,
        statusServis: String,
    ) {
        if ((idPerangkat <= 0) || (tindakan.isBlank())) return
        viewModelScope.launch {
            repository.tambahRiwayatServis(
                RiwayatServis(
                    idPerangkat = idPerangkat,
                    tindakan = tindakan.trim(),
                    biaya = biaya,
                    statusServis = statusServis,
                ),
            )
        }
    }

    fun updateStatusServis(idServis: Int, statusBaru: String) {
        viewModelScope.launch {
            repository.updateStatusServis(idServis, statusBaru)
        }
    }

    fun hapusRiwayatServis(idServis: Int) {
        viewModelScope.launch {
            repository.hapusRiwayatServisById(idServis)
        }
    }

    fun isiDataContoh() {
        viewModelScope.launch {
            val idBudi = repository.tambahPelanggan(
                Pelanggan(nama = "Budi Santoso", noWa = "081234567890"),
            ).toInt()
            val idSiti = repository.tambahPelanggan(
                Pelanggan(nama = "Siti Aminah", noWa = "085678901234"),
            ).toInt()

            val idLaptopBudi = repository.tambahPerangkat(
                Perangkat(
                    idPelanggan = idBudi,
                    merkLaptop = "ASUS ROG Strix G15",
                    keluhan = "Overheat dan kipas berisik",
                ),
            ).toInt()
            val idPcSiti = repository.tambahPerangkat(
                Perangkat(
                    idPelanggan = idSiti,
                    merkLaptop = "PC Rakitan Core i5",
                    keluhan = "Tidak mau boot / bluescreen",
                ),
            ).toInt()

            repository.tambahRiwayatServis(
                RiwayatServis(
                    idPerangkat = idLaptopBudi,
                    tindakan = "Pembersihan kipas & ganti thermal paste",
                    biaya = 150000L,
                    statusServis = "Diproses",
                ),
            )
            repository.tambahRiwayatServis(
                RiwayatServis(
                    idPerangkat = idPcSiti,
                    tindakan = "Ganti SSD NVMe 512GB & instal ulang Windows",
                    biaya = 650000L,
                    statusServis = "Selesai",
                ),
            )
        }
    }
}
