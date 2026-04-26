package id.ac.itera.nim123140142.tugas7

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import id.ac.itera.nim123140142.tugas7.db.Note
import id.ac.itera.nim123140142.tugas7.db.NotesDatabase
import org.koin.compose.koinInject

class NoteRepository(database: NotesDatabase) {
    private val queries = database.noteQueries
    fun getAllNotes(): Flow<List<Note>> = queries.selectAll().asFlow().mapToList(Dispatchers.IO)
    fun searchNotes(query: String): Flow<List<Note>> = queries.search(query).asFlow().mapToList(Dispatchers.IO)
    fun insertNote(title: String, content: String) = queries.insert(title, content, Clock.System.now().toEpochMilliseconds())
    fun updateNote(id: Long, title: String, content: String) = queries.update(title, content, id)
    fun deleteNote(id: Long) = queries.deleteById(id)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTugas7(driverFactory: DatabaseDriverFactory) {
    val database = remember { NotesDatabase(driverFactory.createDriver()) }
    val repository = remember { NoteRepository(database) }
    val scope = rememberCoroutineScope()

    val platform: Platform = koinInject()

    val isDarkThemeState = remember { mutableStateOf(false) }
    val searchQueryState = remember { mutableStateOf("") }
    val showAddDialogState = remember { mutableStateOf(false) }
    val editNoteState = remember { mutableStateOf<Note?>(null) }

    val query = searchQueryState.value
    val notesFlow: Flow<List<Note>> = if (query.isNotBlank()) {
        repository.searchNotes(query)
    } else {
        repository.getAllNotes()
    }

    val notesState = notesFlow.collectAsState(initial = emptyList<Note>())
    val notesList: List<Note> = notesState.value

    val pinkPastel = Color(0xFFFFD1DC)
    val bgPastel = Color(0xFFFFF0F5)
    val pinkTua = Color(0xFFFF69B4)
    val darkPinkPastel = Color(0xFF88304E)
    val darkBgPastel = Color(0xFF2C2C2C)
    val darkSurface = Color(0xFF3E3E3E)

    val cardColors = listOf(
        Color(0xFFB2FBA5),
        Color(0xFFFFDAB9),
        Color(0xFFE6E6FA),
        Color(0xFFAEC6CF)
    )

    val pastelColorScheme = if (isDarkThemeState.value) {
        darkColorScheme(
            primary = darkPinkPastel,
            background = darkBgPastel,
            surface = darkSurface
        )
    } else {
        lightColorScheme(
            primary = pinkPastel,
            background = bgPastel,
            surface = Color.White
        )
    }

    MaterialTheme(colorScheme = pastelColorScheme) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text("Pastel Notes ✨", fontWeight = FontWeight.Bold, color = if(isDarkThemeState.value) Color.White else Color.DarkGray)
                            Text(
                                text = "Device: ${platform.name}",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Normal,
                                color = if(isDarkThemeState.value) Color.LightGray else Color.DarkGray.copy(alpha = 0.7f)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = if (isDarkThemeState.value) darkPinkPastel else pinkPastel
                    ),
                    actions = {
                        IconButton(onClick = { isDarkThemeState.value = !isDarkThemeState.value }) {
                            Icon(
                                imageVector = if (isDarkThemeState.value) Icons.Default.Star else Icons.Default.Favorite,
                                contentDescription = null,
                                tint = if(isDarkThemeState.value) Color.White else pinkTua
                            )
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { editNoteState.value = null; showAddDialogState.value = true },
                    containerColor = pinkTua
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                }
            },
            containerColor = if (isDarkThemeState.value) darkBgPastel else bgPastel
        ) { padding ->
            Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                OutlinedTextField(
                    value = searchQueryState.value,
                    onValueChange = { searchQueryState.value = it },
                    placeholder = { Text("Cari catatan pastelmu...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = if(isDarkThemeState.value) Color.DarkGray else Color.White,
                        focusedContainerColor = if(isDarkThemeState.value) Color.DarkGray else Color.White
                    )
                )

                if (notesList.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Belum ada catatan 🌸", color = Color.Gray)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(count = notesList.size) { index ->
                            val note = notesList[index]
                            val cardBg = if(isDarkThemeState.value) Color.DarkGray else cardColors[(note.id % cardColors.size).toInt()]

                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = cardBg),
                                modifier = Modifier.fillMaxWidth().clickable {
                                    editNoteState.value = note
                                    showAddDialogState.value = true
                                }
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text(
                                            note.title,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 18.sp,
                                            color = if(isDarkThemeState.value) Color.White else Color.DarkGray
                                        )

                                        // INI BAGIAN YANG DITAMBAHKAN TOMBOL SHARE-NYA
                                        Row {
                                            ShareNoteButton(title = note.title, content = note.content)

                                            IconButton(onClick = { scope.launch { repository.deleteNote(note.id) } }) {
                                                Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red.copy(alpha = 0.7f))
                                            }
                                        }
                                        // BATAS BAGIAN YANG DITAMBAHKAN

                                    }
                                    Text(
                                        note.content,
                                        fontSize = 14.sp,
                                        color = if(isDarkThemeState.value) Color.LightGray else Color.DarkGray.copy(alpha = 0.8f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (showAddDialogState.value) {
                val titleInput = remember { mutableStateOf(editNoteState.value?.title ?: "") }
                val contentInput = remember { mutableStateOf(editNoteState.value?.content ?: "") }

                AlertDialog(
                    onDismissRequest = { showAddDialogState.value = false },
                    title = {
                        Text(
                            text = if (editNoteState.value == null) "Catatan Baru 🎀" else "Edit Catatan 🎀",
                            color = if(isDarkThemeState.value) Color.White else Color.DarkGray
                        )
                    },
                    containerColor = if (isDarkThemeState.value) darkSurface else Color.White,
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = titleInput.value,
                                onValueChange = { titleInput.value = it },
                                label = { Text("Judul") }
                            )
                            OutlinedTextField(
                                value = contentInput.value,
                                onValueChange = { contentInput.value = it },
                                label = { Text("Isi") },
                                modifier = Modifier.height(120.dp)
                            )
                        }
                    },
                    confirmButton = {
                        Button(
                            colors = ButtonDefaults.buttonColors(containerColor = pinkTua),
                            onClick = {
                                scope.launch {
                                    if (editNoteState.value == null) {
                                        repository.insertNote(titleInput.value, contentInput.value)
                                    } else {
                                        repository.updateNote(editNoteState.value!!.id, titleInput.value, contentInput.value)
                                    }
                                    showAddDialogState.value = false
                                }
                            }
                        ) { Text("Simpan", color = Color.White) }
                    },
                    dismissButton = {
                        TextButton(onClick = { showAddDialogState.value = false }) {
                            Text("Batal", color = if(isDarkThemeState.value) Color.LightGray else Color.DarkGray)
                        }
                    }
                )
            }
        }
    }
}