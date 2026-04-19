package id.ac.itera.nim123140142.tugas2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import id.ac.itera.nim123140142.tugas6.AppTugas6 // Import UI dari package tugas6

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Memanggil UI Utama Tugas 6
            AppTugas6()
        }
    }
}