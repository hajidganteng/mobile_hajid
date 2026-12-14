package com.example.project_mobile.ui.status

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project_mobile.data.UserPreferences
import com.example.project_mobile.ui.theme.BlueContainer
import com.example.project_mobile.ui.theme.BluePrimary
import com.example.project_mobile.ui.theme.BluePrimaryDark
import com.example.project_mobile.ui.theme.StatusSuccess
import com.example.project_mobile.ui.theme.TextPrimary
import com.example.project_mobile.ui.theme.TextSecondary
import com.example.project_mobile.ui.theme.YellowAccent
import com.example.project_mobile.ui.theme.YellowLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatusScreen() {
    val context = LocalContext.current
    val userPreferences = remember { UserPreferences(context) }

    var currentStatus by remember { mutableStateOf(userPreferences.reminderStatus) }
    var isEditSectionVisible by remember { mutableStateOf(false) }

    val statusOptions = listOf(
        "Permintaan Diterima",
        "Kurir Ditugaskan",
        "Kurir Menuju Lokasi",
        "Minyak Diverifikasi & Ditimbang",
        "Penjemputan Selesai",
        "Penjemputan Dibatalkan"
    )

    fun changeStatus(newStatus: String) {
        currentStatus = newStatus
        userPreferences.reminderStatus = newStatus
        Toast.makeText(context, "Status penjemputan diubah: $newStatus", Toast.LENGTH_SHORT).show()
    }

    fun getStepLevel(status: String): Int {
        return when (status) {
            "Permintaan Diterima" -> 1
            "Kurir Ditugaskan" -> 2
            "Kurir Menuju Lokasi" -> 3
            "Minyak Diverifikasi & Ditimbang" -> 4
            "Penjemputan Selesai" -> 5
            "Penjemputan Dibatalkan" -> 0
            else -> 3
        }
    }

    val activeStepLevel = getStepLevel(currentStatus)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Status Penjemputan",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                actions = {
                    IconButton(onClick = { isEditSectionVisible = !isEditSectionVisible }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Status",
                            tint = YellowAccent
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
                .padding(20.dp)
        ) {
            Text(
                text = "Pelacakan Status Real-Time",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = BluePrimaryDark
                )
            )
            Text(
                text = "ID Transaksi: ${userPreferences.reminderKodePengajuan}",
                style = MaterialTheme.typography.bodyMedium.copy(color = TextSecondary)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Card Header Status Utama
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (currentStatus == "Penjemputan Dibatalkan") MaterialTheme.colorScheme.errorContainer else YellowLight
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(if (currentStatus == "Penjemputan Dibatalkan") MaterialTheme.colorScheme.error else YellowAccent),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (currentStatus == "Penjemputan Dibatalkan") Icons.Default.Cancel else Icons.Default.LocalShipping,
                            contentDescription = null,
                            tint = if (currentStatus == "Penjemputan Dibatalkan") Color.White else BluePrimaryDark,
                            modifier = Modifier.size(26.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Status: $currentStatus",
                            fontWeight = FontWeight.Bold,
                            color = BluePrimaryDark,
                            fontSize = 15.sp
                        )
                        Text(
                            text = if (currentStatus == "Penjemputan Selesai")
                                "Minyak telah diterima & imbalan dicairkan."
                            else if (currentStatus == "Penjemputan Dibatalkan")
                                "Pengajuan penjemputan dibatalkan."
                            else
                                "Jadwal: ${userPreferences.reminderTanggal} (${userPreferences.reminderWaktu} WIB)",
                            fontSize = 12.sp,
                            color = TextPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Baris Tombol Aksi Kelola Status
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { isEditSectionVisible = !isEditSectionVisible },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BluePrimary,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isEditSectionVisible) "Tutup Editor" else "Edit Status Langsung",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }

                OutlinedButton(
                    onClick = {
                        Toast.makeText(context, "Menghubungi Kurir Ahmad (0812-3456-7890)...", Toast.LENGTH_SHORT).show()
                    },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Phone,
                        contentDescription = null,
                        tint = BluePrimaryDark,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Hubungi Kurir",
                        color = BluePrimaryDark,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }

            // Panel Editor Status Langsung
            if (isEditSectionVisible) {
                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BlueContainer),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Pilih Status Baru (Langsung Berubah):",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = BluePrimaryDark
                        )
                        Spacer(modifier = Modifier.height(10.dp))

                        statusOptions.forEach { statusOption ->
                            val isSelected = currentStatus == statusOption
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { changeStatus(statusOption) },
                                shape = RoundedCornerShape(10.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (isSelected) YellowAccent else Color.White
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = isSelected,
                                        onClick = { changeStatus(statusOption) },
                                        colors = RadioButtonDefaults.colors(selectedColor = BluePrimaryDark)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = statusOption,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        color = if (isSelected) BluePrimaryDark else TextPrimary,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Timeline Progress Step Tracker (Bisa diklik langsung untuk ubah status)
            Text(
                text = "Tahapan Proses Penjemputan (Klik untuk ubah)",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    StatusStepRow(
                        title = "1. Permintaan Diterima",
                        time = "10.00 WIB",
                        isCompleted = activeStepLevel >= 1,
                        isActive = activeStepLevel == 1,
                        onClick = { changeStatus("Permintaan Diterima") }
                    )
                    StatusStepRow(
                        title = "2. Kurir Ditugaskan",
                        time = "10.15 WIB",
                        isCompleted = activeStepLevel >= 2,
                        isActive = activeStepLevel == 2,
                        onClick = { changeStatus("Kurir Ditugaskan") }
                    )
                    StatusStepRow(
                        title = "3. Kurir Menuju Lokasi",
                        time = "13.45 WIB",
                        isCompleted = activeStepLevel >= 3,
                        isActive = activeStepLevel == 3,
                        onClick = { changeStatus("Kurir Menuju Lokasi") }
                    )
                    StatusStepRow(
                        title = "4. Minyak Diverifikasi & Ditimbang",
                        time = if (activeStepLevel >= 4) "14.20 WIB" else "Menunggu",
                        isCompleted = activeStepLevel >= 4,
                        isActive = activeStepLevel == 4,
                        onClick = { changeStatus("Minyak Diverifikasi & Ditimbang") }
                    )
                    StatusStepRow(
                        title = "5. Penjemputan Selesai & Imbalan Dicairkan",
                        time = if (activeStepLevel >= 5) "14.30 WIB" else "Menunggu",
                        isCompleted = activeStepLevel >= 5,
                        isActive = activeStepLevel == 5,
                        onClick = { changeStatus("Penjemputan Selesai") }
                    )
                }
            }
        }
    }
}

@Composable
fun StatusStepRow(
    title: String,
    time: String,
    isCompleted: Boolean,
    isActive: Boolean = false,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(
                    if (isCompleted) StatusSuccess
                    else if (isActive) BluePrimary
                    else Color.LightGray.copy(alpha = 0.5f)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = if (isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontWeight = if (isCompleted || isActive) FontWeight.Bold else FontWeight.Normal,
                color = if (isCompleted || isActive) TextPrimary else TextSecondary,
                fontSize = 14.sp
            )
            if (isActive) {
                Text(
                    text = "• Sedang Berlangsung",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BluePrimary
                )
            }
        }

        Text(
            text = time,
            fontSize = 12.sp,
            color = if (isCompleted) StatusSuccess else TextSecondary,
            fontWeight = if (isCompleted) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}
