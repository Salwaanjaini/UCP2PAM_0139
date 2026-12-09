
package com.example.ternakku.ui.screen

import androidx.compose.foundation.layout.*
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailHewanScreen(
    id: Int,
    viewModel: HewanViewModel = viewModel(),
    onBackClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(id) {
        viewModel.getHewanById(id)
    }

    val hewan = state.selectedHewan

    val rupiah = NumberFormat.getCurrencyInstance(
        Locale.forLanguageTag("id-ID")
    )

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            title = {
                Text("Hapus Ternak?")
            },
            text = {
                Text("Data ternak ini akan dihapus secara permanen.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDeleteClick(id)
                    }
                ) {
                    Text("Hapus", color = PinkDanger)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text("Batal", color = PinkPrimary)
                }
            },
            containerColor = PinkSurface
        )
    }

    Scaffold(
        containerColor = PinkBackground,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Detail Ternak",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("‹", color = PinkPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = PinkBackground
                )
            )
        },

        bottomBar = {
            if (hewan != null) {
                Surface(
                    color = PinkSurface,
                    shadowElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                showDeleteDialog = true
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = PinkDanger
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                PinkBorder
                            )
                        ) {
                            Text("Hapus")
                        }

                        Button(
                            onClick = {
                                onEditClick(hewan.id)
                            },
                            modifier = Modifier.weight(1.4f),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PinkPrimary
                            )
                        ) {
                            Text("Edit Data")
                        }
                    }
                }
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

            hewan == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            state.message.ifBlank {
                                "Data ternak tidak ditemukan"
                            }
                        )

                        Button(onClick = onBackClick) {
                            Text("Kembali")
                        }
                    }
                }
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = PinkSurface
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    hewan.jenis.uppercase(),
                                    color = PinkSecondaryText,
                                    style = MaterialTheme.typography.labelSmall
                                )

                                Surface(
                                    color = if (
                                        hewan.status.equals("tersedia", true)
                                    ) PinkAvailable else PinkSold,
                                    shape = RoundedCornerShape(20.dp)
                                ) {
                                    Text(
                                        hewan.status.replaceFirstChar {
                                            it.uppercase()
                                        },
                                        modifier = Modifier.padding(
                                            horizontal = 10.dp,
                                            vertical = 5.dp
                                        ),
                                        color = PinkDark
                                    )
                                }
                            }

                            Text(
                                hewan.nama,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )

                            HorizontalDivider(color = PinkBorder)

                            Text(
                                "Harga Jual",
                                color = PinkSecondaryText
                            )

                            Text(
                                rupiah.format(hewan.harga),
                                color = PinkPrimary,
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Text(
                        "SPESIFIKASI TERNAK",
                        color = PinkSecondaryText,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = PinkSurface
                        ),
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            DetailRow(
                                "ID Katalog",
                                "#${hewan.id}"
                            )

                            HorizontalDivider(color = PinkBorder)

                            DetailRow(
                                "Jenis",
                                hewan.jenis
                            )

                            HorizontalDivider(color = PinkBorder)

                            DetailRow(
                                "Tanggal Lahir",
                                hewan.tanggalLahir ?: "-"
                            )

                            HorizontalDivider(color = PinkBorder)

                            DetailRow(
                                "Status",
                                hewan.status.replaceFirstChar {
                                    it.uppercase()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            label,
            color = PinkSecondaryText
        )

        Text(
            value,
            fontWeight = FontWeight.SemiBold,
            color = PinkText
        )
    }
}
