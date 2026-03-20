package id.ac.itera.nim123140142.tugas3.composeapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Konfigurasi Warna Pastel
val WarnaLatar = Color(0xFFFFF9C4)
val WarnaAksen = Color(0xFFFFD1DC)
val WarnaKartu = Color(0xFFFCE4EC)
val WarnaTeks = Color(0xFF424242)

@Composable
fun App() {
    var tampilDetail by remember { mutableStateOf(false) }

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WarnaLatar)
                .padding(16.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Spacer(modifier = Modifier.height(32.dp))

                // Reusable Composable 1
                HeaderProfil(
                    nama = "Keira Lakeisha Fachra Fuady",
                    status = "Mahasiswa Teknik Informatika ITERA"
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Reusable Composable 2
                DaftarKontak()

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { tampilDetail = !tampilDetail },
                    colors = ButtonDefaults.buttonColors(containerColor = WarnaAksen),
                    elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = if (tampilDetail) "Tutup Profil Lengkap" else "Lihat Profil Lengkap",
                        color = WarnaTeks,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Bonus 10% AnimatedVisibility
                AnimatedVisibility(visible = tampilDetail) {
                    // Reusable Composable 3
                    KartuBiografi(
                        deskripsi = "Mahasiswa Program Studi Teknik Informatika semester enam di Institut Teknologi Sumatera (ITERA). Memiliki minat dalam eksplorasi hal baru serta antusias dalam membangun relasi profesional. Aktif berpartisipasi dalam berbagai kegiatan kampus untuk terus mengembangkan kemampuan komunikasi dan kerja sama tim."
                    )
                }
            }
        }
    }
}

@Composable
fun HeaderProfil(nama: String, status: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(WarnaAksen),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "👤", fontSize = 60.sp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = nama,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = WarnaTeks,
            textAlign = TextAlign.Center
        )
        Text(
            text = status,
            fontSize = 14.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun DaftarKontak() {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WarnaKartu),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            ItemKontak(ikon = "✉️", teks = "keira.123140142@student.itera.ac.id")
            Spacer(modifier = Modifier.height(12.dp))
            ItemKontak(ikon = "📞", teks = "081367828124")
            Spacer(modifier = Modifier.height(12.dp))
            ItemKontak(ikon = "📍", teks = "Bandar Lampung")
        }
    }
}

@Composable
fun ItemKontak(ikon: String, teks: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(text = ikon, fontSize = 20.sp)
        Spacer(modifier = Modifier.width(12.dp))
        Text(text = teks, color = WarnaTeks, fontSize = 14.sp)
    }
}

@Composable
fun KartuBiografi(deskripsi: String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = WarnaKartu),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = deskripsi,
            modifier = Modifier.padding(16.dp),
            color = WarnaTeks,
            fontSize = 14.sp,
            textAlign = TextAlign.Justify,
            lineHeight = 22.sp
        )
    }
}

// INI KODE PREVIEW AGAR MUNCUL DI LAYAR KANAN
@Preview(showBackground = true)
@Composable
fun AppPreview() {
    App()
}