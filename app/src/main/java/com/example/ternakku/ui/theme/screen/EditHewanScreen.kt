
package com.example.ternakku.ui.screen

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.ui.viewmodel.HewanViewModel
import java.util.Calendar
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditHewanScreen(
    id: Int,
    viewModel: HewanViewModel = viewModel(),
    onBackClick: () -> Unit,
    onSaved: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    var nama by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("tersedia") }

    var errorMessage by remember { mutableStateOf("") }
    var dataSudahDiisi by remember { mutableStateOf(false) }
    var hasSubmitted by remember { mutableStateOf(false) }

    // AMBIL DATA DARI SERVER
    LaunchedEffect(id) {
        viewModel.resetMessage()
        viewModel.getHewanById(id)
    }

    // ISI FORM DENGAN DATA LAMA
    LaunchedEffect(state.selectedHewan?.id) {
        val hewan = state.selectedHewan

        if (hewan != null && hewan.id == id && !dataSudahDiisi) {
            nama = hewan.nama
            jenis = hewan.jenis
            tanggalLahir = hewan.tanggalLahir ?: ""
            harga = hewan.harga.toString()
            status = hewan.status
            dataSudahDiisi = true
        }
    }

    // KEMBALI SETELAH BERHASIL UPDATE
    LaunchedEffect(hasSubmitted, state.isSuccess) {
        if (hasSubmitted && state.isSuccess) {
            onSaved()
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Edit Data Hewan",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text(
                            "‹",
                            fontSize = 28.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        bottomBar = {
            if (dataSudahDiisi) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 8.dp
                ) {
                    Button(
                        onClick = {
                            errorMessage = ""

                            when {
                                nama.isBlank() ->
                                    errorMessage = "Nama hewan wajib diisi"

                                jenis.isBlank() ->
                                    errorMessage = "Jenis hewan wajib diisi"

                                harga.isBlank() ->
                                    errorMessage = "Harga wajib diisi"

                                harga.toIntOrNull() == null ->
                                    errorMessage = "Harga tidak valid"

                                else -> {
                                    viewModel.resetMessage()
                                    hasSubmitted = true

                                    viewModel.updateHewan(
                                        id = id,
                                        request = HewanRequest(
                                            nama = nama.trim(),
                                            jenis = jenis.trim(),
                                            tanggalLahir = tanggalLahir
                                                .ifBlank { null },
                                            harga = harga.toInt(),
                                            status = status
                                        )
                                    )
                                }
                            }
                        },
                        enabled = !state.isLoading,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 20.dp,
                                vertical = 14.dp
                            )
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        if (state.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Text(
                                "Simpan Perubahan",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    ) { paddingValues ->

        if (!dataSudahDiisi) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                if (state.isLoading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.primary
                    )
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            state.message.ifBlank {
                                "Data hewan tidak ditemukan"
                            }
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.getHewanById(id)
                            }
                        ) {
                            Text("Coba Lagi")
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {

                // IDENTITAS HEWAN
                Text(
                    text = "IDENTITAS HEWAN",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        OutlinedTextField(
                            value = nama,
                            onValueChange = { nama = it },
                            label = { Text("Nama Hewan *") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = pinkTextFieldColors()
                        )

                        OutlinedTextField(
                            value = jenis,
                            onValueChange = { jenis = it },
                            label = { Text("Jenis Hewan *") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = pinkTextFieldColors()
                        )

                        // KALENDER TANGGAL LAHIR
                        OutlinedTextField(
                            value = tanggalLahir,
                            onValueChange = {},
                            readOnly = true,
                            label = {
                                Text("Tanggal Lahir (Opsional)")
                            },
                            placeholder = {
                                Text("YYYY-MM-DD")
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    showEditDatePicker(
                                        context = context,
                                        currentValue = tanggalLahir,
                                        onDateSelected = {
                                            tanggalLahir = it
                                        }
                                    )
                                },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            trailingIcon = {
                                IconButton(
                                    onClick = {
                                        showEditDatePicker(
                                            context = context,
                                            currentValue = tanggalLahir,
                                            onDateSelected = {
                                                tanggalLahir = it
                                            }
                                        )
                                    }
                                ) {
                                    Text(
                                        text = "▦",
                                        fontSize = 24.sp,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            },
                            colors = pinkTextFieldColors()
                        )
                    }
                }

                // HARGA DAN STATUS
                Text(
                    text = "HARGA & STATUS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {

                        OutlinedTextField(
                            value = harga,
                            onValueChange = {
                                if (it.all { char -> char.isDigit() }) {
                                    harga = it
                                }
                            },
                            label = { Text("Harga Jual (Rp) *") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors = pinkTextFieldColors()
                        )

                        Text(
                            text = "Status Ketersediaan",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            FilterChip(
                                selected = status == "tersedia",
                                onClick = {
                                    status = "tersedia"
                                },
                                label = {
                                    Text("Tersedia")
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )

                            FilterChip(
                                selected = status == "terjual",
                                onClick = {
                                    status = "terjual"
                                },
                                label = {
                                    Text("Terjual")
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                }

                if (errorMessage.isNotBlank()) {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                if (state.message.isNotBlank() && !state.isSuccess) {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

// KALENDER UNTUK EDIT HEWAN
private fun showEditDatePicker(
    context: android.content.Context,
    currentValue: String,
    onDateSelected: (String) -> Unit
) {
    val calendar = Calendar.getInstance()

    if (currentValue.isNotBlank()) {
        val parts = currentValue.split("-")

        if (parts.size == 3) {
            val year = parts[0].toIntOrNull()
            val month = parts[1].toIntOrNull()
            val day = parts[2].toIntOrNull()

            if (year != null && month != null && day != null) {
                calendar.set(year, month - 1, day)
            }
        }
    }

    DatePickerDialog(
        context,
        { _, year, month, day ->
            val selectedDate = String.format(
                Locale.US,
                "%04d-%02d-%02d",
                year,
                month + 1,
                day
            )

            onDateSelected(selectedDate)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    ).show()
}


@Composable
private fun pinkTextFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
        focusedLabelColor = MaterialTheme.colorScheme.primary,
        cursorColor = MaterialTheme.colorScheme.primary,
        focusedTrailingIconColor = MaterialTheme.colorScheme.primary
    )

