package id.ac.itera.nim123140142.tugas2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform