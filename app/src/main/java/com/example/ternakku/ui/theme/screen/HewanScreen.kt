
package com.example.ternakku.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.*
import com.example.ternakku.ui.viewmodel.HewanViewModel
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HewanScreen(
    viewModel: HewanViewModel = viewModel(),
    onAddClick: () -> Unit = {},
    onDetailClick: (Int) -> Unit = {}
) {
    val state by viewModel.uiState.collectAsState()

    var search by remember { mutableStateOf("") }
    var filter by remember { mutableStateOf("Semua") }

    LaunchedEffect(Unit) {
        viewModel.getAllHewan()
    }

    val filteredList = state.hewanList.filter { hewan ->
        val cocokNama = hewan.nama.contains(search, true) ||
                hewan.jenis.contains(search, true)

        val cocokStatus = when (filter) {
            "Tersedia" -> hewan.status.equals("tersedia", true)
            "Terjual" -> hewan.status.equals("terjual", true)
            else -> true
        }

        cocokNama && cocokStatus
    }

    val rupiah = NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("id-ID")
    )

    Scaffold(
        containerColor = PinkBackground,

        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PinkBackground)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "Katalog Ternak",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = PinkText
                        )

                        Text(
                            "${filteredList.size} data ditampilkan",
                            color = PinkSecondaryText,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    TextButton(
                        onClick = { viewModel.getAllHewan() }
                    ) {
                        Text("↻", color = PinkPrimary)
                    }
                }

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Cari nama atau jenis ternak...")
                    },
                    leadingIcon = {
                        Text("⌕", color = PinkPrimary)
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PinkPrimary,
                        unfocusedBorderColor = PinkBorder,
                        focusedContainerColor = PinkSurface,
                        unfocusedContainerColor = PinkSurface
                    )
                )

                Spacer(Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Semua", "Tersedia", "Terjual").forEach {
                        val selected = filter == it

                        FilterChip(
                            selected = selected,
                            onClick = { filter = it },
                            label = { Text(it) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PinkPrimary,
                                selectedLabelColor =
                                    androidx.compose.ui.graphics.Color.White,
                                containerColor = PinkSurface,
                                labelColor = PinkText
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = PinkBorder,
                                selectedBorderColor = PinkPrimary
                            )
                        )
                    }
                }
            }
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = PinkPrimary,
                contentColor = androidx.compose.ui.graphics.Color.White,
                shape = RoundedCornerShape(18.dp)
            ) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { paddingValues ->

        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = PinkPrimary)
                }
            }

            state.message.isNotEmpty() &&
                    state.hewanList.isEmpty() -> {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(state.message)

                    Button(
                        onClick = { viewModel.getAllHewan() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PinkPrimary
                        )
                    ) {
                        Text("Coba Lagi")
                    }
                }
            }

            filteredList.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("🐾", style = MaterialTheme.typography.displayMedium)

                        Text(
                            if (state.hewanList.isEmpty())
                                "Belum ada data ternak"
                            else
                                "Data tidak ditemukan",
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            "Tambahkan atau cari data ternak",
                            color = PinkSecondaryText
                        )
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(
                        horizontal = 16.dp,
                        vertical = 12.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        filteredList,
                        key = { it.id }
                    ) { hewan ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = PinkSurface
                            ),
                            onClick = {
                                onDetailClick(hewan.id)
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(
                                            PinkCard,
                                            RoundedCornerShape(12.dp)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        "H",
                                        color = PinkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Spacer(Modifier.width(12.dp))

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement =
                                        Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        hewan.nama,
                                        fontWeight = FontWeight.Bold,
                                        color = PinkText
                                    )

                                    Text(
                                        hewan.jenis,
                                        color = PinkSecondaryText,
                                        style = MaterialTheme.typography.bodySmall
                                    )

                                    Text(
                                        hewan.tanggalLahir ?: "-",
                                        color = PinkSecondaryText,
                                        style = MaterialTheme.typography.bodySmall
                                    )

                                    Text(
                                        rupiah.format(hewan.harga),
                                        color = PinkPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                Column(
                                    horizontalAlignment =
                                        Alignment.End
                                ) {
                                    val tersedia = hewan.status.equals(
                                        "tersedia",
                                        true
                                    )

                                    Surface(
                                        shape = RoundedCornerShape(20.dp),
                                        color = if (tersedia)
                                            PinkAvailable
                                        else
                                            PinkSold
                                    ) {
                                        Text(
                                            hewan.status.replaceFirstChar {
                                                it.uppercase()
                                            },
                                            modifier = Modifier.padding(
                                                horizontal = 9.dp,
                                                vertical = 5.dp
                                            ),
                                            color = if (tersedia)
                                                PinkDark
                                            else
                                                PinkDanger,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }

                                    Spacer(Modifier.height(8.dp))
                                    Text("›", color = PinkPrimary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
