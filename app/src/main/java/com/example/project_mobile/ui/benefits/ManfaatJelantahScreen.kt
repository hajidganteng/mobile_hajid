package com.example.project_mobile.ui.benefits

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
import androidx.compose.material.icons.filled.CleanHands
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.NaturePeople
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
fun ManfaatJelantahScreen(
    onBackClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Manfaat Minyak Jelantah",
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 18.sp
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
                .padding(16.dp)
        ) {
            // Header Hero Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(BluePrimary, BluePrimaryDark)
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(YellowAccent),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Eco,
                                    contentDescription = null,
                                    tint = BluePrimaryDark,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = "Ubah Limbah Jadi Berkah 🌿",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    fontSize = 18.sp
                                )
                                Text(
                                    text = "Aplikasi Zey - Jelantahmu, Manfaatmu.",
                                    color = YellowAccent,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = "Minyak goreng bekas (jelantah) yang sering kali dibuang sembarangan ternyata memiliki berbagai manfaat besar untuk lingkungan dan ekonomi jika didaur ulang dengan benar.",
                            color = Color.White.copy(alpha = 0.9f),
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Daftar Manfaat Utama",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 1: Biodiesel
            BenefitItemCard(
                number = "1",
                title = "Bahan Baku Energi Biodiesel",
                description = "Minyak jelantah dapat diolah menjadi bahan bakar hayati (biodiesel) yang ramah lingkungan untuk menggantikan solar fosil dan mengurangi emisi pembuangan gas buang kendaraan.",
                icon = Icons.Default.LocalGasStation,
                iconBgColor = YellowLight,
                iconTint = BluePrimaryDark
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 2: Pencegahan Pencemaran Air
            BenefitItemCard(
                number = "2",
                title = "Mencegah Pencemaran Air & Tanah",
                description = "Membuang jelantah ke wastafel menyumbat saluran air dan merusak ekosistem sungai. Mendaur ulang 1 liter jelantah menyelamatkan hingga 1.000 liter air bersih dari pencemaran.",
                icon = Icons.Default.WaterDrop,
                iconBgColor = BlueContainer,
                iconTint = BluePrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 3: Nilai Ekonomis Tambahan
            BenefitItemCard(
                number = "3",
                title = "Nilai Ekonomis & Imbalan Rupiah",
                description = "Melalui aplikasi Zey, setiap liter minyak jelantah yang disetorkan dapat ditukarkan dengan uang tunai atau poin reward yang dapat dicairkan.",
                icon = Icons.Default.MonetizationOn,
                iconBgColor = YellowLight,
                iconTint = BluePrimaryDark
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 4: Olahan Sabun & Pembersih
            BenefitItemCard(
                number = "4",
                title = "Bahan Pembuatan Sabun Cuci",
                description = "Melalui proses saponifikasi dan pemurnian, jelantah dapat diproses menjadi sabun batang/cair ramah lingkungan untuk membersihkan kain dan peralatan rumah tangga.",
                icon = Icons.Default.CleanHands,
                iconBgColor = BlueContainer,
                iconTint = BluePrimary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 5: Lilin Aromaterapi
            BenefitItemCard(
                number = "5",
                title = "Pembuatan Lilin Aromaterapi",
                description = "Minyak jelantah bekas dapat dijernihkan dan dicampur dengan minyak esensial untuk menghasilkan lilin aromaterapi yang wangi dan bernilai seni.",
                icon = Icons.Default.WbSunny,
                iconBgColor = YellowLight,
                iconTint = BluePrimaryDark
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Manfaat 6: Kurangi Emisi Karbon
            BenefitItemCard(
                number = "6",
                title = "Pengurangan Efek Rumah Kaca",
                description = "Pendaurulangan 1 liter minyak jelantah dapat mencegah pelepasan sekitar 2.5 kg emisi gas karbondioksida (CO2) ke atmosfer bumi.",
                icon = Icons.Default.NaturePeople,
                iconBgColor = BlueContainer,
                iconTint = StatusSuccess
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Card Tips Penanganan Jelantah
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = YellowLight),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "💡 Tips Menyimpan Minyak Jelantah:",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = BluePrimaryDark
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "1. Biarkan minyak dingin sebelum dituangkan.\n2. Saring ampas sisa penggorengan.\n3. Simpan dalam jerigen atau wadah tertutup rapat.\n4. Ajukan penjemputan di aplikasi Zey jika sudah terkumpul!",
                        fontSize = 13.sp,
                        color = TextPrimary,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun BenefitItemCard(
    number: String,
    title: String,
    description: String,
    icon: ImageVector,
    iconBgColor: Color,
    iconTint: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(iconBgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(BlueContainer)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "#$number",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = BluePrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = description,
                    fontSize = 12.sp,
                    color = TextSecondary,
                    lineHeight = 17.sp
                )
            }
        }
    }
}
