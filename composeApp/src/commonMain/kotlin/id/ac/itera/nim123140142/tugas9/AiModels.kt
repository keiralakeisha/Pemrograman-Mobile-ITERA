package id.ac.itera.nim123140142.tugas9

import kotlinx.serialization.Serializable

@Serializable
data class GeminiRequest(
    val contents: List<Content>,
    val generationConfig: GenerationConfig? = null
)

@Serializable
data class Content(
    val parts: List<Part>,
    val role: String = "user"
)

@Serializable
data class Part(
    val text: String
)

@Serializable
data class GenerationConfig(
    val temperature: Double = 0.85,
    val maxOutputTokens: Int = 1000,
    val topP: Double = 0.95
)

@Serializable
data class GeminiResponse(
    val candidates: List<Candidate>
)

@Serializable
data class Candidate(
    val content: Content,
    val finishReason: String? = null
)

data class ChatMessageData(
    val text: String,
    val isUser: Boolean
)

data class ChatUiState(
    val messages: List<ChatMessageData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)