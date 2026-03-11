package id.ac.itera.nim123140142.tugas2.composeapp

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch

// --- MODEL DATA ---
data class Berita(
    val judul: String,
    val kategori: String,
    val deskripsi: String,
    val isError: Boolean = false
)

// --- VIEWMODEL (LOGIKA UTAMA) ---
class BeritaViewModel {
    // 1. StateFlow: Hitung jumlah klik
    private val _jumlahBaca = MutableStateFlow(0)
    val jumlahBaca: StateFlow<Int> = _jumlahBaca.asStateFlow()

    // 2. Flow: Stream berita masuk tiap 2 detik
    val arusBerita: Flow<Berita> = flow {
        val daftarBerita = listOf(
            Berita("Kotlin Multiplatform Rilis", "Teknologi", "KMP makin stabil untuk iOS dan Android."),
            Berita("Macet di Bandar Lampung", "Lokal", "Perbaikan jalan sebabkan antrian panjang."),
            Berita("IHSG Menghijau", "Ekonomi", "Saham perbankan naik drastis."),
            Berita("AI Generatif Booming", "Teknologi", "Banyak pekerjaan mulai terdampak."),
            Berita("PEMICU_ERROR", "System", "Ini data rusak!"), // Pemicu Error Buatan
            Berita("Wisata Pahawang Ramai", "Lokal", "Pengunjung membludak saat liburan.")
        )

        for (item in daftarBerita) {
            delay(2000) // Syarat tugas: Interval waktu

            // Skenario Error Buatan (Bonus Exception Handling)
            if (item.judul == "PEMICU_ERROR") {
                throw Exception("Gagal memuat data berita!")
            }

            emit(item)
        }
    }.catch { error ->
        // BONUS: Tangkap error pakai .catch biar aplikasi gak crash
        emit(Berita("Terjadi Kesalahan!", "Error", "Pesan: ${error.message}", true))
    }

    // 3. Coroutines Async: Simulasi loading saat klik
    suspend fun bacaDetail(data: Berita): String {
        delay(1000) // Pura-pura loading 1 detik
        _jumlahBaca.value += 1 // Update counter
        return "Kamu sedang membaca: ${data.judul}"
    }
}

// --- TAMPILAN UI ---
@Composable
@Preview
fun Tugas2App() { // <--- KESALAHANNYA ADA DI SINI SEBELUMNYA (Kurang kata 'fun')
    MaterialTheme {
        // Setup Logic
        val viewModel = remember { BeritaViewModel() }
        val scope = rememberCoroutineScope()

        // State UI
        var listBerita by remember { mutableStateOf(listOf<Berita>()) }
        val totalBaca by viewModel.jumlahBaca.collectAsState()
        var kategoriPilihan by remember { mutableStateOf("Semua") }
        var statusInfo by remember { mutableStateOf("Silakan pilih berita...") }

        // Jalankan Flow saat pertama kali buka
        LaunchedEffect(Unit) {
            viewModel.arusBerita.collect { dataBaru ->
                listBerita = listBerita + dataBaru
            }
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp)
        ) {
            // Header Identitas
            Text("Tugas 2 - Keira (123140142)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text("Berita Terkini (Simulasi)", color = Color.Gray, fontSize = 14.sp)

            Spacer(Modifier.height(16.dp))

            // Kotak Counter (StateFlow)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE3F2FD)) // Biru muda
                    .padding(16.dp)
            ) {
                Text(
                    "Total Dibaca: $totalBaca Artikel",
                    color = Color(0xFF1565C0),
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))

            // Tombol Filter
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = { kategoriPilihan = "Semua" }) { Text("Semua") }
                Button(onClick = { kategoriPilihan = "Teknologi" }) { Text("Tekno") }
                Button(onClick = { kategoriPilihan = "Lokal" }) { Text("Lokal") }
            }

            // Status Loading/Info
            Text(
                text = statusInfo,
                color = Color.DarkGray,
                fontSize = 12.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // List Berita
            LazyColumn {
                // Logika Filter
                val dataTampil = if (kategoriPilihan == "Semua") listBerita
                else listBerita.filter { it.kategori == kategoriPilihan }

                items(dataTampil) { item ->
                    // Logic warna: Merah muda kalau error, Putih kalau normal
                    val warnaBg = if (item.isError) Color(0xFFFFCDD2) else Color.White

                    // CARD YANG SUDAH DIPERBAIKI (Tanpa elevation)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .background(warnaBg) // Warna background disini
                                .padding(16.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = item.judul,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = item.kategori,
                                    color = Color.Magenta,
                                    fontSize = 11.sp
                                )
                            }

                            Spacer(Modifier.height(4.dp))
                            Text(text = item.deskripsi, fontSize = 14.sp)

                            // Tombol Baca (Hanya muncul kalau bukan error)
                            if (!item.isError) {
                                Button(
                                    onClick = {
                                        scope.launch {
                                            statusInfo = "Sedang memuat data..."
                                            statusInfo = viewModel.bacaDetail(item)
                                        }
                                    },
                                    modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
                                ) {
                                    Text("Baca")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}