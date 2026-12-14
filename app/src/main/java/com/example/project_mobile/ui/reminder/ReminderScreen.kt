package com.example.project_mobile.ui.reminder

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.core.content.ContextCompat
import com.example.project_mobile.data.UserPreferences
import com.example.project_mobile.ui.theme.BlueContainer
import com.example.project_mobile.ui.theme.BluePrimary
import com.example.project_mobile.ui.theme.BluePrimaryDark
import com.example.project_mobile.ui.theme.StatusSuccess
import com.example.project_mobile.ui.theme.TextPrimary
import com.example.project_mobile.ui.theme.TextSecondary
import com.example.project_mobile.ui.theme.YellowAccent
import com.example.project_mobile.ui.theme.YellowLight
import com.example.project_mobile.util.JibonNotificationHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderScreen(
    onBackClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    var isReminderEnabled by remember { mutableStateOf(userPrefs.isReminderEnabled) }
    var kodePengajuan by remember { mutableStateOf(userPrefs.reminderKodePengajuan) }
    var tanggalInput by remember { mutableStateOf(userPrefs.reminderTanggal) }
    var waktuInput by remember { mutableStateOf(userPrefs.reminderWaktu) }
    var statusPengajuan by remember { mutableStateOf(userPrefs.reminderStatus) }

    // Launcher Izin Notifikasi Android 13+ (POST_NOTIFICATIONS)
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Toast.makeText(context, "Izin notifikasi diberikan!", Toast.LENGTH_SHORT).show()
            JibonNotificationHelper.showPickupNotification(
                context, kodePengajuan, tanggalInput, waktuInput
            )
        } else {
            Toast.makeText(context, "Izin notifikasi ditolak.", Toast.LENGTH_SHORT).show()
        }
    }

    fun triggerNotification() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED
            ) {
                JibonNotificationHelper.showPickupNotification(
                    context, kodePengajuan, tanggalInput, waktuInput
                )
            } else {
                permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        } else {
            JibonNotificationHelper.showPickupNotification(
                context, kodePengajuan, tanggalInput, waktuInput
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Pengingat Penjemputan",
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
                .padding(20.dp)
        ) {
            // Card 1: Toggle Switch Pengingat
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(if (isReminderEnabled) YellowLight else BlueContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isReminderEnabled) Icons.Default.NotificationsActive else Icons.Default.NotificationsOff,
                                contentDescription = null,
                                tint = if (isReminderEnabled) BluePrimaryDark else TextSecondary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Pengingat Jadwal",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = TextPrimary
                            )
                            Text(
                                text = if (isReminderEnabled) "Pengingat Aktif" else "Pengingat Dinonaktifkan",
                                fontSize = 12.sp,
                                color = if (isReminderEnabled) StatusSuccess else TextSecondary
                            )
                        }
                    }

                    Switch(
                        checked = isReminderEnabled,
                        onCheckedChange = { checked ->
                            isReminderEnabled = checked
                            userPrefs.isReminderEnabled = checked

                            if (checked) {
                                Toast.makeText(context, "Pengingat diaktifkan!", Toast.LENGTH_SHORT).show()
                                triggerNotification()
                            } else {
                                JibonNotificationHelper.cancelPickupNotification(context)
                                Toast.makeText(context, "Pengingat dibatalkan.", Toast.LENGTH_SHORT).show()
                            }
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = BluePrimary,
                            uncheckedThumbColor = Color.Gray,
                            uncheckedTrackColor = Color.LightGray
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Card 2: Detail Jadwal Penjemputan Aktif
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = YellowLight),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "JADWAL PENJEMPUTAN",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = BluePrimaryDark,
                            letterSpacing = 1.sp
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(BluePrimary)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = statusPengajuan,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    ReminderDetailRow(label = "Kode Pengajuan", value = kodePengajuan)
                    ReminderDetailRow(label = "Tanggal Penjemputan", value = tanggalInput)
                    ReminderDetailRow(label = "Waktu Penjemputan", value = "$waktuInput WIB")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Card 3: Form Update Jadwal Penjemputan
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
                    Text(
                        text = "Ubah Jadwal Penjemputan",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = BluePrimaryDark
                    )
                    Text(
                        text = "Jadwal pengingat otomatis diperbarui jika jadwal berubah.",
                        fontSize = 12.sp,
                        color = TextSecondary
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    OutlinedTextField(
                        value = tanggalInput,
                        onValueChange = { tanggalInput = it },
                        label = { Text("Tanggal Penjemputan") },
                        leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = waktuInput,
                        onValueChange = { waktuInput = it },
                        label = { Text("Waktu Penjemputan (HH:mm)") },
                        leadingIcon = { Icon(Icons.Default.Schedule, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            userPrefs.updateJadwalPenjemputan(kodePengajuan, tanggalInput, waktuInput, "Jadwal Diperbarui")
                            statusPengajuan = "Jadwal Diperbarui"
                            Toast.makeText(context, "Jadwal diperbarui! Pengingat otomatis disesuaikan.", Toast.LENGTH_SHORT).show()

                            if (isReminderEnabled) {
                                triggerNotification()
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = BluePrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "PERBARUI JADWAL & PENGINGAT", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Button 4: Uji Coba Notifikasi Langsung
            Button(
                onClick = { triggerNotification() },
                colors = ButtonDefaults.buttonColors(
                    containerColor = YellowAccent,
                    contentColor = BluePrimaryDark
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Icon(imageVector = Icons.Default.Notifications, contentDescription = null, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "UJI COBA NOTIFIKASI LANGSUNG", fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Button 5: Selesaikan / Batalkan Pengajuan
            OutlinedButton(
                onClick = {
                    isReminderEnabled = false
                    userPrefs.isReminderEnabled = false
                    userPrefs.reminderStatus = "Selesai / Dibatalkan"
                    statusPengajuan = "Selesai / Dibatalkan"
                    JibonNotificationHelper.cancelPickupNotification(context)
                    Toast.makeText(context, "Pengajuan selesai. Pengingat dibatalkan.", Toast.LENGTH_SHORT).show()
                },
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Selesaikan / Batalkan Pengajuan", color = MaterialTheme.colorScheme.error, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
fun ReminderDetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontSize = 13.sp, color = TextSecondary)
        Text(text = value, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
    }
}
