package id.ac.itera.nim123140142.tugas7

import android.content.Intent
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

@Composable
actual fun ShareNoteButton(title: String, content: String) {
    val context = LocalContext.current
    IconButton(onClick = {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TITLE, title)
            putExtra(Intent.EXTRA_TEXT, "✨ $title\n\n$content\n\n~ Dikirim dari Pastel Notes")
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Bagikan Catatan Pastelmu 🌸")
        context.startActivity(shareIntent)
    }) {
        Icon(Icons.Default.Share, contentDescription = "Share", tint = Color(0xFFFF69B4))
    }
}