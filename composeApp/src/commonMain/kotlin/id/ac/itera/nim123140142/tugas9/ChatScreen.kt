package id.ac.itera.nim123140142.tugas9

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(viewModel: ChatViewModel, noteContent: String, onClose: () -> Unit) {
    val uiState by viewModel.uiState.collectAsState()
    var text by remember { mutableStateOf("") }

    val pinkPastel = Color(0xFFFFD1DC)
    val pinkTua = Color(0xFFFF69B4)
    val bgPastel = Color(0xFFFFF0F5)

    LaunchedEffect(Unit) { viewModel.startConversation(noteContent) }

    // Gunakan Scaffold agar struktur UI Material 3 lebih rapi
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Peri Jurnal 🧚‍♀️", color = Color.DarkGray, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = pinkPastel),
                actions = {
                    TextButton(onClick = onClose) {
                        Text("Tutup", color = pinkTua, fontWeight = FontWeight.Bold)
                    }
                }
            )
        },
        // Terapkan imePadding() dan navigationBarsPadding() di sini agar UI tidak tabrakan dengan keyboard
        modifier = Modifier.fillMaxSize().imePadding().navigationBarsPadding()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // Padding dari TopAppBar
                .background(bgPastel)
        ) {
            // Bagian Percakapan (Scrollable)
            LazyColumn(
                modifier = Modifier.weight(1f).padding(horizontal = 16.dp),
                reverseLayout = true, // Chat terbaru di bawah
                contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
            ) {
                items(uiState.messages.reversed()) { msg ->
                    ChatBubble(msg = msg, primaryColor = pinkTua)
                }
            }

            // Indikator Loading
            if (uiState.isLoading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth().height(2.dp),
                    color = pinkTua,
                    trackColor = pinkPastel
                )
            }

            // Menampilkan error jika ada
            if (uiState.error != null) {
                Text(
                    text = "Gagal merespon: ${uiState.error}",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
            }

            // Bagian Input Teks (Tetap di bawah)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Curhat bareng Peri...") },
                    shape = RoundedCornerShape(25.dp),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = pinkTua,
                        unfocusedBorderColor = Color.Gray
                    )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(
                    onClick = {
                        if (text.isNotBlank()) {
                            viewModel.sendMessage(text)
                            text = "" // Hapus teks setelah dikirim
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = pinkTua),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text("Kirim 💌", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// Komponen terpisah untuk balon chat agar kode lebih bersih
@Composable
fun ChatBubble(msg: ChatMessageData, primaryColor: Color) {
    val align = if (msg.isUser) Alignment.CenterEnd else Alignment.CenterStart
    val color = if (msg.isUser) primaryColor else Color.White
    val textColor = if (msg.isUser) Color.White else Color.Black

    // Bentuk balon chat yang berbeda antara user dan Peri
    val shape = if (msg.isUser) {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 16.dp, bottomEnd = 0.dp)
    } else {
        RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp, bottomStart = 0.dp, bottomEnd = 16.dp)
    }

    Box(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        contentAlignment = align
    ) {
        Surface(
            color = color,
            shape = shape,
            shadowElevation = 1.dp
        ) {
            Text(
                text = msg.text,
                modifier = Modifier.padding(12.dp),
                color = textColor,
                fontSize = 14.sp
            )
        }
    }
}