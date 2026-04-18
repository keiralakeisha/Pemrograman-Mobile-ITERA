import id.ac.itera.nim123140142.tugas5.AppTugas5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import id.ac.itera.nim123140142.tugas4.AppTugas4

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTugas5()
        }
    }
}