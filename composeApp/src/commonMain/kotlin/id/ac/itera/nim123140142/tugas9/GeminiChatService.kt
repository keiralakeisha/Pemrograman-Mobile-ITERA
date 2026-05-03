package id.ac.itera.nim123140142.tugas9

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

class GeminiChatService {
    private val client = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                isLenient = true
            })
        }
    }

    private val baseUrl = "https://generativelanguage.googleapis.com/v1beta"
    private val model = "gemini-1.5-flash"
    private val conversationHistory = mutableListOf<PastelContent>()

    init {
        val systemPrompt = "Kamu adalah Peri Jurnal virtual yang hangat dan empatik. Gunakan bahasa Indonesia sehari-hari yang sangat santai, manis, dan sering menggunakan emoji. Tugasmu adalah mendengarkan cerita user dan memberikan semangat."
        conversationHistory.add(PastelContent(parts = listOf(PastelPart(text = systemPrompt)), role = "user"))
        conversationHistory.add(PastelContent(parts = listOf(PastelPart(text = "Aku siap menjadi teman curhatmu! ✨")), role = "model"))
    }

    suspend fun chat(userMessage: String): Result<String> {
        return try {
            conversationHistory.add(PastelContent(parts = listOf(PastelPart(text = userMessage)), role = "user"))

            val requestBody = PastelRequest(
                contents = conversationHistory.toList()
            )

            val response: PastelResponse = client.post("$baseUrl/models/$model:generateContent") {
                contentType(ContentType.Application.Json)
                parameter("key", ApiConfig.geminiApiKey)
                setBody(requestBody)
            }.body()

            if (response.candidates.isEmpty()) {
                conversationHistory.removeLast()
                return Result.failure(Exception("API Key salah, kosong, atau kuota habis."))
            }

            val assistantMessage = response.candidates.first().content
            conversationHistory.add(assistantMessage)

            Result.success(assistantMessage.parts.first().text)
        } catch (e: Exception) {
            conversationHistory.removeLast()
            Result.failure(Exception("Gagal memproses pesan. Pastikan API Key valid."))
        }
    }
}

@Serializable
data class PastelRequest(
    val contents: List<PastelContent>,
    val generationConfig: PastelConfig = PastelConfig()
)

@Serializable
data class PastelContent(
    val parts: List<PastelPart>,
    val role: String
)

@Serializable
data class PastelPart(
    val text: String
)

@Serializable
data class PastelConfig(
    val temperature: Double = 0.7
)

@Serializable
data class PastelResponse(
    val candidates: List<PastelCandidate> = emptyList()
)

@Serializable
data class PastelCandidate(
    val content: PastelContent
)