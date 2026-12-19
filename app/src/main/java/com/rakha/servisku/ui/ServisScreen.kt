package com.rakha.servisku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.rakha.servisku.data.Pelanggan
import com.rakha.servisku.data.PerangkatDenganPelanggan
import com.rakha.servisku.data.ServisDetail
import java.text.NumberFormat
import java.util.Locale

private val STATUS_LIST = listOf("Antrian", "Diproses", "Selesai", "Diambil")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ServisScreen(
    viewModel: ServisViewModel = viewModel(),
) {
    val pelangganList by viewModel.pelangganList.collectAsState()
    val perangkatList by viewModel.perangkatList.collectAsState()
    val servisDetailList by viewModel.servisDetailList.collectAsState()

    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val tabs = listOf("Pelanggan", "Perangkat", "Riwayat Servis")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "ServisKu",
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = "Pencatat Servis Laptop & PC",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                },
                actions = {
                    TextButton(onClick = { viewModel.isiDataContoh() }) {
                        Text("Isi Contoh")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            PrimaryTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            when (selectedTab) {
                0 -> PelangganTab(
                    pelangganList = pelangganList,
                    onTambah = viewModel::tambahPelanggan,
                    onHapus = viewModel::hapusPelanggan
                )

                1 -> PerangkatTab(
                    pelangganList = pelangganList,
                    perangkatList = perangkatList,
                    onTambah = viewModel::tambahPerangkat,
                    onHapus = viewModel::hapusPerangkat
                )

                2 -> RiwayatServisTab(
                    perangkatList = perangkatList,
                    servisDetailList = servisDetailList,
                    onTambah = viewModel::tambahRiwayatServis,
                    onUpdateStatus = viewModel::updateStatusServis,
                    onHapus = viewModel::hapusRiwayatServis
                )
            }
        }
    }
}

@Composable
private fun PelangganTab(
    pelangganList: List<Pelanggan>,
    onTambah: (String, String) -> Unit,
    onHapus: (Pelanggan) -> Unit
) {
    var nama by rememberSaveable { mutableStateOf("") }
    var noWa by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Tambah Pelanggan",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        label = { Text("Nama Pelanggan") },
                        placeholder = { Text("Contoh: Budi Santoso") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = noWa,
                        onValueChange = { noWa = it },
                        label = { Text("No. WhatsApp") },
                        placeholder = { Text("Contoh: 081234567890") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            onTambah(nama, noWa)
                            nama = ""
                            noWa = ""
                        },
                        enabled = nama.isNotBlank() && noWa.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Simpan Pelanggan")
                    }
                }
            }
        }

        item {
            Text(
                text = "Daftar Pelanggan (${pelangganList.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (pelangganList.isEmpty()) {
            item {
                EmptyStateText("Belum ada data pelanggan. Silakan tambah melalui form di atas.")
            }
        } else {
            items(pelangganList, key = { it.idPelanggan }) { pelanggan ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = pelanggan.nama,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "WA: ${pelanggan.noWa}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onHapus(pelanggan) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Hapus Pelanggan",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PerangkatTab(
    pelangganList: List<Pelanggan>,
    perangkatList: List<PerangkatDenganPelanggan>,
    onTambah: (Int, String, String) -> Unit,
    onHapus: (Int) -> Unit
) {
    var selectedPelanggan by remember { mutableStateOf<Pelanggan?>(null) }
    var dropdownExpanded by remember { mutableStateOf(value = false) }
    var merkLaptop by rememberSaveable { mutableStateOf("") }
    var keluhan by rememberSaveable { mutableStateOf("") }

    // Sinkronkan pilihan pelanggan jika daftar berubah
    val activePelanggan = selectedPelanggan?.takeIf { sel ->
        pelangganList.any { it.idPelanggan == sel.idPelanggan }
    } ?: pelangganList.firstOrNull()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Tambah Perangkat",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = {
                            if (pelangganList.isNotEmpty()) {
                                dropdownExpanded = !dropdownExpanded
                            }
                        }
                    ) {
                        OutlinedTextField(
                            value = activePelanggan?.nama ?: "Belum ada pelanggan",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Pilih Pelanggan") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                            },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            pelangganList.forEach { pelanggan ->
                                DropdownMenuItem(
                                    text = { Text("${pelanggan.nama} (${pelanggan.noWa})") },
                                    onClick = {
                                        selectedPelanggan = pelanggan
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = merkLaptop,
                        onValueChange = { merkLaptop = it },
                        label = { Text("Merk Laptop / PC") },
                        placeholder = { Text("Contoh: Lenovo ThinkPad X1") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = keluhan,
                        onValueChange = { keluhan = it },
                        label = { Text("Keluhan") },
                        placeholder = { Text("Contoh: Layar berkedip & baterai drop") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            activePelanggan?.let {
                                onTambah(it.idPelanggan, merkLaptop, keluhan)
                                merkLaptop = ""
                                keluhan = ""
                            }
                        },
                        enabled = (activePelanggan != null) && merkLaptop.isNotBlank() && keluhan.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Simpan Perangkat")
                    }
                }
            }
        }

        item {
            Text(
                text = "Daftar Perangkat (${perangkatList.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (perangkatList.isEmpty()) {
            item {
                EmptyStateText("Belum ada data perangkat. Tambahkan pelanggan terlebih dahulu, lalu input perangkat.")
            }
        } else {
            items(perangkatList, key = { it.idPerangkat }) { perangkat ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = perangkat.merkLaptop,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "Pemilik: ${perangkat.namaPelanggan}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Keluhan: ${perangkat.keluhan}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onHapus(perangkat.idPerangkat) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Hapus Perangkat",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
private fun RiwayatServisTab(
    perangkatList: List<PerangkatDenganPelanggan>,
    servisDetailList: List<ServisDetail>,
    onTambah: (Int, String, Long, String) -> Unit,
    onUpdateStatus: (Int, String) -> Unit,
    onHapus: (Int) -> Unit
) {
    var selectedPerangkat by remember { mutableStateOf<PerangkatDenganPelanggan?>(null) }
    var dropdownExpanded by remember { mutableStateOf(value = false) }
    var tindakan by rememberSaveable { mutableStateOf("") }
    var biayaText by rememberSaveable { mutableStateOf("") }
    var statusServis by rememberSaveable { mutableStateOf(STATUS_LIST.first()) }

    val activePerangkat = selectedPerangkat?.takeIf { sel ->
        perangkatList.any { it.idPerangkat == sel.idPerangkat }
    } ?: perangkatList.firstOrNull()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Catat Riwayat Servis",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    ExposedDropdownMenuBox(
                        expanded = dropdownExpanded,
                        onExpandedChange = {
                            if (perangkatList.isNotEmpty()) {
                                dropdownExpanded = !dropdownExpanded
                            }
                        }
                    ) {
                        OutlinedTextField(
                            value = activePerangkat?.let {
                                "${it.merkLaptop} (${it.namaPelanggan})"
                            } ?: "Belum ada perangkat",
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Pilih Perangkat") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded)
                            },
                            modifier = Modifier
                                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                                .fillMaxWidth()
                        )
                        ExposedDropdownMenu(
                            expanded = dropdownExpanded,
                            onDismissRequest = { dropdownExpanded = false }
                        ) {
                            perangkatList.forEach { perangkat ->
                                DropdownMenuItem(
                                    text = {
                                        Text("${perangkat.merkLaptop} - ${perangkat.namaPelanggan}")
                                    },
                                    onClick = {
                                        selectedPerangkat = perangkat
                                        dropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = tindakan,
                        onValueChange = { tindakan = it },
                        label = { Text("Tindakan Servis") },
                        placeholder = { Text("Contoh: Ganti thermal paste & bersihkan fan") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = biayaText,
                        onValueChange = { input ->
                            biayaText = input.filter { it.isDigit() }
                        },
                        label = { Text("Biaya (Rp)") },
                        placeholder = { Text("Contoh: 150000") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Text(
                        text = "Status Awal",
                        style = MaterialTheme.typography.labelMedium
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        STATUS_LIST.forEach { status ->
                            FilterChip(
                                selected = statusServis == status,
                                onClick = { statusServis = status },
                                label = { Text(status) }
                            )
                        }
                    }

                    Button(
                        onClick = {
                            activePerangkat?.let {
                                val biaya = biayaText.toLongOrNull() ?: 0L
                                onTambah(it.idPerangkat, tindakan, biaya, statusServis)
                                tindakan = ""
                                biayaText = ""
                            }
                        },
                        enabled = (activePerangkat != null) && tindakan.isNotBlank(),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Simpan Riwayat Servis")
                    }
                }
            }
        }

        item {
            Text(
                text = "Daftar Servis (${servisDetailList.size})",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        if (servisDetailList.isEmpty()) {
            item {
                EmptyStateText("Belum ada riwayat servis. Pilih perangkat dan catat tindakan servis di atas.")
            }
        } else {
            items(servisDetailList, key = { it.idServis }) { item ->
                ServisDetailCard(
                    detail = item,
                    onUpdateStatus = { statusBaru -> onUpdateStatus(item.idServis, statusBaru) }
                ) { onHapus(item.idServis) }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ServisDetailCard(
    detail: ServisDetail,
    onUpdateStatus: (String) -> Unit,
    onHapus: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = detail.namaPelanggan,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${detail.merkLaptop} • WA: ${detail.noWa}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = onHapus) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Hapus Servis",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }

            HorizontalDivider()

            Text(
                text = "Keluhan: ${detail.keluhan}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Tindakan: ${detail.tindakan}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Biaya: ${formatRupiah(detail.biaya)}",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Update Status:",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                STATUS_LIST.forEach { status ->
                    FilterChip(
                        selected = detail.statusServis == status,
                        onClick = { onUpdateStatus(status) },
                        label = { Text(status) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyStateText(message: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(16.dp)
        )
    }
}

private fun formatRupiah(nominal: Long): String {
    val formatter = NumberFormat.getNumberInstance(Locale.Builder().setLanguage("id").setRegion("ID").build())
    return "Rp ${formatter.format(nominal)}"
}
