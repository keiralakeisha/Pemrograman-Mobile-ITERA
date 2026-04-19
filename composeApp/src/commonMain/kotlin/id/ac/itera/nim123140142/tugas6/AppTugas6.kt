package id.ac.itera.nim123140142.tugas6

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
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

@Serializable
data class NewsArticle(val id: Int, val title: String, val body: String)

sealed interface NewsUiState {
    object Loading : NewsUiState
    data class Success(val articles: List<NewsArticle>) : NewsUiState
    data class Error(val message: String) : NewsUiState
}

class NewsViewModel : ViewModel() {
    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    // Menggunakan HttpClient bawaan Multiplatform tanpa argumen "Android"
    private val client = HttpClient() {
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true })
        }
    }

    init { fetchNews() }

    private fun fetchNews() {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            try {
                val response: List<NewsArticle> = client.get("https://jsonplaceholder.typicode.com/posts").body()
                _uiState.value = NewsUiState.Success(response)
            } catch (e: Exception) {
                _uiState.value = NewsUiState.Error("Gagal: ${e.localizedMessage}")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTugas6(viewModel: NewsViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    val pinkPastel = Color(0xFFFFD1DC)
    val bgPastel = Color(0xFFFFF0F5)
    val pastelColors = listOf(Color(0xFFB2FBA5), Color(0xFFFFDAB9), Color(0xFFE6E6FA), Color(0xFFAEC6CF))

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pastel News Reader 🌸", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = pinkPastel)
            )
        },
        containerColor = bgPastel
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues), contentAlignment = Alignment.Center) {
            when (val state = uiState) {
                is NewsUiState.Loading -> CircularProgressIndicator(color = Color(0xFFFF69B4))
                is NewsUiState.Error -> Text(text = state.message, color = Color.Red, modifier = Modifier.padding(16.dp))
                is NewsUiState.Success -> {
                    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(state.articles.take(20)) { article ->
                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = pastelColors[article.id % pastelColors.size]),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(text = article.title.uppercase(), fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.DarkGray)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(text = article.body, fontSize = 14.sp, color = Color.DarkGray.copy(alpha = 0.8f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}