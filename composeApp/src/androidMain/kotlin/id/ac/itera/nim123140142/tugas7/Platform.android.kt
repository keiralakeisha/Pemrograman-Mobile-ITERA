package id.ac.itera.nim123140142.tugas7

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})"
}

actual fun getPlatform(): Platform = AndroidPlatform()