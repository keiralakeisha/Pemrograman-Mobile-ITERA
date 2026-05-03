package id.ac.itera.nim123140142.tugas9

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ChatViewModel {
    private val geminiService = GeminiChatService()
    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()
    private val scope = CoroutineScope(Dispatchers.IO)
    private var isStarted = false

    fun startConversation(noteContent: String) {
        if (isStarted) return
        isStarted = true

        val prompt = if (noteContent.isBlank()) "Hai Peri Jurnal!" else "Hai, aku baru nulis ini: $noteContent. Apa pendapatmu?"
        sendMessage(prompt, isSilent = true)
    }

    fun sendMessage(message: String, isSilent: Boolean = false) {
        if (!isSilent) {
            _uiState.update { it.copy(messages = it.messages + ChatMessageData(message, true), isLoading = true) }
        } else {
            _uiState.update { it.copy(isLoading = true) }
        }

        scope.launch {
            val result = geminiService.chat(message)
            result.onSuccess { res ->
                _uiState.update { it.copy(messages = it.messages + ChatMessageData(res, false), isLoading = false) }
            }.onFailure { err ->
                _uiState.update { it.copy(error = err.message, isLoading = false) }
            }
        }
    }
}