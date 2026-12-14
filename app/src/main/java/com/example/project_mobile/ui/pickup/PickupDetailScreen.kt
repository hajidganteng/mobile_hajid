package com.example.project_mobile.ui.pickup

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project_mobile.ui.theme.BluePrimary
import com.example.project_mobile.ui.theme.BluePrimaryDark
import com.example.project_mobile.ui.theme.StatusSuccess
import com.example.project_mobile.ui.theme.TextPrimary
import com.example.project_mobile.ui.theme.TextSecondary
import com.example.project_mobile.ui.theme.YellowAccent
import com.example.project_mobile.ui.theme.YellowLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickupDetailScreen(
    nama: String = "Hajid",
    alamat: String = "Jl. Merdeka No. 45, Jakarta",
    volume: String = "10",
    tanggal: String = "15 Oktober 2026",
    kodePengajuan: String = "#JIBON-20261015-09",
    onNavigateToStatus: () -> Unit = {},
    onNavigateToList: () -> Unit = {},
    onNavigateToHome: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    val volumeInt = volume.toIntOrNull() ?: 10
    val estimasiImbalan = volumeInt * 7000
    val estimasiPoin = volumeInt * 2

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Konfirmasi Penjemputan",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = BluePrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Icon Sukses
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(StatusSuccess.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(StatusSuccess),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Pengajuan Berhasil Dikirim!",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    color = BluePrimaryDark,
                    fontSize = 22.sp
                )
            )

            Text(
                text = "Permintaan penjemputanmu telah dicatat oleh sistem Zey.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = TextSecondary
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Card Ringkasan Detail Transaksi
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "KODE PENGAJUAN",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = TextSecondary
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(YellowLight)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = kodePengajuan,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = BluePrimaryDark
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    DetailItemRow(label = "Nama Pemilik", value = nama)
                    DetailItemRow(label = "Alamat Penjemputan", value = alamat)
                    DetailItemRow(label = "Estimasi Volume", value = "$volume Liter Minyak Jelantah")
                    DetailItemRow(label = "Rencana Tanggal", value = tanggal)
                    DetailItemRow(
                        label = "Estimasi Imbalan",
                        value = "Rp ${String.format("%,d", estimasiImbalan).replace(',', '.')}",
                        valueColor = StatusSuccess,
                        isBold = true
                    )
                    DetailItemRow(
                        label = "JIBON Poin Ditambahkan",
                        value = "+$estimasiPoin Poin",
                        valueColor = BluePrimary,
                        isBold = true
                    )
                    DetailItemRow(
                        label = "Status Pengajuan",
                        value = "Proses Penjemputan",
                        valueColor = BluePrimaryDark,
                        isBold = true
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Tombol Cek Status Pelacakan
            Button(
                onClick = onNavigateToStatus,
                colors = ButtonDefaults.buttonColors(
                    containerColor = BluePrimary,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.LocalShipping,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Lacak Status Penjemputan",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Tombol Lihat List View Daftar Penjemputan
            OutlinedButton(
                onClick = onNavigateToList,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.List,
                    contentDescription = null,
                    tint = BluePrimaryDark,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Lihat Daftar Semua Penjemputan (ListView)",
                    color = BluePrimaryDark,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Tombol Kembali ke Beranda
            OutlinedButton(
                onClick = onNavigateToHome,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Kembali ke Beranda",
                    color = TextSecondary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun DetailItemRow(
    label: String,
    value: String,
    valueColor: Color = TextPrimary,
    isBold: Boolean = false
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = TextSecondary
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Medium,
            color = valueColor
        )
    }
}
