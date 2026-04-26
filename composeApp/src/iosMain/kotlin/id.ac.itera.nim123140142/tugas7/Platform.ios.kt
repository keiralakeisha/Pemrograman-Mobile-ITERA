package id.ac.itera.nim123140142.tugas7

class IOSPlatform: Platform {
    override val name: String = "iOS (Belum diimplementasi)"
}

actual fun getPlatform(): Platform = IOSPlatform()