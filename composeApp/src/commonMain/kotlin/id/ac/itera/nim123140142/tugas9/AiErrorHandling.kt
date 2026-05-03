package id.ac.itera.nim123140142.tugas9

import io.ktor.client.plugins.ClientRequestException
import io.ktor.utils.io.errors.IOException
import kotlinx.coroutines.delay

sealed class AIError : Exception() {
    data class RateLimited(val retryAfter: Int) : AIError()
    data class Unauthorized(override val message: String) : AIError()
    data class ServerError(override val message: String) : AIError()
    data class NetworkError(override val message: String) : AIError()
}

suspend fun <T> safeAICall(block: suspend () -> T): Result<T> {
    return try {
        Result.success(block())
    } catch (e: ClientRequestException) {
        when (e.response.status.value) {
            401 -> Result.failure(AIError.Unauthorized("API Key tidak valid"))
            429 -> Result.failure(AIError.RateLimited(60))
            in 500..599 -> Result.failure(AIError.ServerError("Server pusat sedang sibuk"))
            else -> Result.failure(e)
        }
    } catch (e: IOException) {
        Result.failure(AIError.NetworkError("Periksa koneksi internet Anda"))
    } catch (e: Exception) {
        Result.failure(e)
    }
}

suspend fun <T> retryWithBackoff(
    times: Int = 3,
    initialDelay: Long = 1000,
    factor: Double = 2.0,
    block: suspend () -> T
): T {
    var currentDelay = initialDelay
    repeat(times - 1) {
        try {
            return block()
        } catch (e: Exception) {
            if (e is AIError.RateLimited || e is AIError.ServerError) {
                delay(currentDelay)
                currentDelay = (currentDelay * factor).toLong()
            } else {
                throw e
            }
        }
    }
    return block()
}