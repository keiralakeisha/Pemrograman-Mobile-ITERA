package id.ac.itera.nim123140142.tugas4

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 1. Data Class State
data class ProfileState(
    val nama: String = "Keira Lakeisha Fachra Fuady",
    val status: String = "Mahasiswa Teknik Informatika ITERA",
    val bio: String = "Mahasiswa Program Studi Teknik Informatika semester enam di Institut Teknologi Sumatera (ITERA).",
    val isDarkMode: Boolean = false
)

// 2. ViewModel
class ProfileViewModel {
    private val _uiState = MutableStateFlow(ProfileState())
    val uiState: StateFlow<ProfileState> = _uiState.asStateFlow()

    fun ubahNama(namaBaru: String) {
        _uiState.update { it.copy(nama = namaBaru) }
    }

    fun ubahBio(bioBaru: String) {
        _uiState.update { it.copy(bio = bioBaru) }
    }

    fun gantiTema() {
        _uiState.update { it.copy(isDarkMode = !it.isDarkMode) }
    }
}

// 3. Stateless Component (State Hoisting)
@Composable
fun InputForm(label: String, value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    )
}

// 4. Tampilan Utama
@Composable
fun AppTugas4() {
    val viewModel = remember { ProfileViewModel() }
    val state by viewModel.uiState.collectAsState()
    var isEditing by remember { mutableStateOf(false) }

    // Tema Warna
    val bgColor = if (state.isDarkMode) Color(0xFF121212) else Color(0xFFF5F5F5)
    val cardColor = if (state.isDarkMode) Color(0xFF1E1E1E) else Color.White
    val textColor = if (state.isDarkMode) Color.White else Color.Black

    Surface(modifier = Modifier.fillMaxSize(), color = bgColor) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Switch Dark Mode
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Gelap", color = textColor)
                Switch(checked = state.isDarkMode, onCheckedChange = { viewModel.gantiTema() })
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Foto Profil Bulat
            Box(
                modifier = Modifier.size(100.dp).clip(CircleShape).background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
                Text("👤", fontSize = 50.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Info Nama & Status
            Text(state.nama, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = textColor)
            Text(state.status, fontSize = 14.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(20.dp))

            // Bio Card
            Card(
                colors = CardDefaults.cardColors(containerColor = cardColor),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(state.bio, modifier = Modifier.padding(16.dp), color = textColor, textAlign = TextAlign.Center)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Tombol Edit
            Button(onClick = { isEditing = !isEditing }) {
                Text(if (isEditing) "Selesai" else "Edit Profil")
            }

            // Form Edit muncul kalau tombol diklik
            AnimatedVisibility(visible = isEditing) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    InputForm("Nama Lengkap", state.nama) { viewModel.ubahNama(it) }
                    InputForm("Bio Singkat", state.bio) { viewModel.ubahBio(it) }
                }
            }
        }
    }
}