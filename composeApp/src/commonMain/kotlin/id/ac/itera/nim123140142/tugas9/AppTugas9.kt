package id.ac.itera.nim123140142.tugas9

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Model data sederhana
data class SimpleNote(val id: Int, val title: String, val content: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTugas9() {
    val notesList = remember { mutableStateListOf<SimpleNote>() }
    var noteIdCounter by remember { mutableStateOf(0) }

    val isDarkThemeState = remember { mutableStateOf(false) }
    val searchQueryState = remember { mutableStateOf("") }
    val showAddDialogState = remember { mutableStateOf(false) }
    val editNoteState = remember { mutableStateOf<SimpleNote?>(null) }

    // State untuk memunculkan AI
    val showAiChatState = remember { mutableStateOf(false) }
    val noteForConversation = remember { mutableStateOf("") }

    val pinkPastel = Color(0xFFFFD1DC)
    val pinkTua = Color(0xFFFF69B4)
    val peachPastel = Color(0xFFFFDAB9)
    val cardColors = listOf(Color(0xFFB2FBA5), Color(0xFFFFDAB9), Color(0xFFE6E6FA), Color(0xFFAEC6CF))

    MaterialTheme(colorScheme = if (isDarkThemeState.value) darkColorScheme() else lightColorScheme()) {

        // Tampilkan layar obrolan AI jika tombol ditekan
        if (showAiChatState.value) {
            ChatScreen(
                viewModel = remember { ChatViewModel() },
                noteContent = noteForConversation.value,
                onClose = { showAiChatState.value = false } // Tombol tutup kembali ke catatan
            )
        }
        // Tampilkan layar utama
        else {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Pastel Notes ✨", fontWeight = FontWeight.Bold) },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = pinkPastel),
                        actions = {
                            TextButton(onClick = { isDarkThemeState.value = !isDarkThemeState.value }) {
                                Text(if (isDarkThemeState.value) "🌙" else "☀️", fontSize = 20.sp)
                            }
                        }
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = { editNoteState.value = null; showAddDialogState.value = true },
                        containerColor = pinkTua
                    ) {
                        Text("➕", fontSize = 24.sp, color = Color.White)
                    }
                }
            ) { padding ->
                Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                    // Kolom Pencarian
                    OutlinedTextField(
                        value = searchQueryState.value,
                        onValueChange = { searchQueryState.value = it },
                        placeholder = { Text("Cari catatan... 🔍") },
                        modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                        shape = RoundedCornerShape(12.dp)
                    )

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        val filtered = notesList.filter { it.title.contains(searchQueryState.value, true) }
                        items(filtered) { note ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = cardColors[note.id % 4]),
                                modifier = Modifier.fillMaxWidth().clickable {
                                    editNoteState.value = note
                                    showAddDialogState.value = true
                                }
                            ) {
                                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(note.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                        Text(note.content, maxLines = 2)
                                    }
                                    TextButton(onClick = { notesList.remove(note) }) { Text("🗑️") }
                                }
                            }
                        }
                    }
                }

                // --- KOTAK DIALOG TAMBAH/EDIT CATATAN ---
                if (showAddDialogState.value) {
                    val titleInput = remember { mutableStateOf(editNoteState.value?.title ?: "") }
                    val contentInput = remember { mutableStateOf(editNoteState.value?.content ?: "") }
                    val scrollState = rememberScrollState()

                    AlertDialog(
                        onDismissRequest = { showAddDialogState.value = false },
                        title = { Text(if (editNoteState.value == null) "Jurnal Baru" else "Edit Jurnal") },
                        text = {
                            Column(
                                modifier = Modifier.verticalScroll(scrollState),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedTextField(
                                    value = titleInput.value,
                                    onValueChange = { titleInput.value = it },
                                    label = { Text("Judul") },
                                    modifier = Modifier.fillMaxWidth()
                                )

                                OutlinedTextField(
                                    value = contentInput.value,
                                    onValueChange = { contentInput.value = it },
                                    label = { Text("Cerita hari ini...") },
                                    modifier = Modifier.fillMaxWidth().height(150.dp)
                                )
                            }
                        },
                        // --- TOMBOL CURHAT DI SEBELAH SIMPAN ---
                        confirmButton = {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // 1. Tombol Curhat (AI)
                                Button(
                                    colors = ButtonDefaults.buttonColors(containerColor = peachPastel),
                                    onClick = {
                                        noteForConversation.value = contentInput.value
                                        showAiChatState.value = true // Pindah ke layar chat
                                        showAddDialogState.value = false // Tutup kotak dialog
                                    }
                                ) {
                                    Text("Curhat 🧚‍♀️", color = Color.DarkGray, fontWeight = FontWeight.Bold)
                                }

                                // 2. Tombol Simpan
                                Button(
                                    colors = ButtonDefaults.buttonColors(containerColor = pinkTua),
                                    onClick = {
                                        if (editNoteState.value == null) {
                                            notesList.add(SimpleNote(noteIdCounter++, titleInput.value, contentInput.value))
                                        } else {
                                            val idx = notesList.indexOfFirst { it.id == editNoteState.value!!.id }
                                            if (idx != -1) notesList[idx] = SimpleNote(editNoteState.value!!.id, titleInput.value, contentInput.value)
                                        }
                                        showAddDialogState.value = false
                                    }
                                ) {
                                    Text("Simpan", color = Color.White)
                                }
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showAddDialogState.value = false }) { Text("Batal") }
                        }
                    )
                }
            }
        }
    }
}