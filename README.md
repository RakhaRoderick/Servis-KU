# ServisKu — Aplikasi Pencatat Servis Laptop & PC

Aplikasi Android berbasis Kotlin dan Jetpack Compose yang menerapkan penyimpanan database lokal **SQLite menggunakan Room** dengan **3 tabel yang saling berelasi**.

## Identitas Mahasiswa
* **Nama:** Mochamad Rakha Dwi Anugerah
* **NIM:** 241080200123
* **Kelas:** B1

## Struktur Database (3 Tabel Relasi)
Database `servisku_database` terdiri dari tiga tabel utama yang terhubung menggunakan `ForeignKey` dengan aturan `CASCADE`:

| Nama Tabel | Primary Key | Foreign Key | Kolom Lainnya |
| :--- | :--- | :--- | :--- |
| `pelanggan` | `idPelanggan` | - | `nama`, `noWa` |
| `perangkat` | `idPerangkat` | `idPelanggan` → `pelanggan` | `merkLaptop`, `keluhan` |
| `riwayat_servis` | `idServis` | `idPerangkat` → `perangkat` | `tindakan`, `biaya`, `statusServis` |

## Fitur Utama
* **Manajemen Pelanggan:** Tambah, tampilkan daftar, dan hapus data pemilik perangkat.
* **Manajemen Perangkat:** Input laptop yang diservis dengan memilih pemilik dari data pelanggan yang sudah tersimpan.
* **Riwayat & Status Servis:** Mencatat tindakan perbaikan dan biaya berdasarkan perangkat terdaftar, menampilkan data gabungan relasi antar tabel, serta memperbarui status pengerjaan (`Antrian`, `Diproses`, `Selesai`, `Diambil`).

## Tampilan Aplikasi (UI)

<table>
  <tr>
    <th align="center">1. Tab Pelanggan</th>
    <th align="center">2. Tab Perangkat</th>
    <th align="center">3. Tab Riwayat Servis</th>
  </tr>
  <tr>
    <td valign="top" align="center"><img src="docs/1_UI_PELANGGAN.jpg" width="250" /></td>
    <td valign="top" align="center"><img src="docs/2_UI_PERANGKAT.jpg" width="250" /></td>
    <td valign="top" align="center"><img src="docs/3_UI_RIWAYAT.jpg" width="250" /></td>
  </tr>
</table>

## Bukti Database SQLite (Database Inspector)

### 1. Tabel `pelanggan`
![Database Pelanggan](docs/1_DB_PELANGGAN.png)

### 2. Tabel `perangkat`
![Database Perangkat](docs/2_DB_PERANGKAT.png)

### 3. Tabel `riwayat_servis`
![Database Riwayat Servis](docs/3_DB_RIWAYAT.png)