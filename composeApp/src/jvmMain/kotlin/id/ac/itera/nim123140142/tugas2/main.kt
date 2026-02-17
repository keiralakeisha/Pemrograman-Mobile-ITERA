package id.ac.itera.nim123140142.tugas2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas2Mobile",
    ) {
        App()
    }
}