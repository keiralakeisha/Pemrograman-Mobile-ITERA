package id.ac.itera.nim123140142.tugas7

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import java.awt.Toolkit
import java.awt.datatransfer.StringSelection

@Composable
actual fun ShareNoteButton(title: String, content: String) {
    IconButton(onClick = {
        val textToCopy = "✨ $title\n\n$content"
        val clipboard = Toolkit.getDefaultToolkit().systemClipboard
        clipboard.setContents(StringSelection(textToCopy), null)
    }) {
        Icon(Icons.Default.Share, contentDescription = "Copy to Clipboard", tint = Color(0xFFFF69B4))
    }
}