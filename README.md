# Tugas 6 Pemrograman Mobile: Networking & REST API

Repository ini berisi implementasi Tugas Praktikum 6 mengenai pengambilan data dari internet (REST API) menggunakan Ktor Client pada arsitektur Kotlin Multiplatform (KMP).

## ✨ Fitur dan Implementasi
Pada tugas ini, aplikasi dibangun untuk mengambil data berita (dummy JSON) dari internet dan menampilkannya dengan antarmuka bertema **Pink Pastel**:

1. **Ktor Client & Content Negotiation:** Melakukan *HTTP GET request* secara asinkron ke endpoint API (`jsonplaceholder.typicode.com/posts`) untuk mengambil data.
2. **JSON Serialization:** Melakukan *parsing* data JSON menjadi *data class* Kotlin (`NewsArticle`) menggunakan library `kotlinx.serialization`.
3. **UI State Management (StateFlow):** Mengelola dan menampilkan kondisi layar secara dinamis berdasarkan respons jaringan, yaitu state `Loading`, `Success`, dan `Error`.
4. **Custom UI Theme:** Menggunakan palet warna kustom (Pink, Mint, Peach, Lavender, dan Baby Blue) pada daftar berita (*LazyColumn*) untuk tampilan yang dinamis dan manis.

---

## 📂 Lokasi Kode Sumber Tugas 6
Kodingan utama untuk tugas ini dapat dicek pada direktori berikut:
👉 UI, Model, & ViewModel: `composeApp/src/commonMain/kotlin/id/ac/itera/nim123140142/tugas6/AppTugas6.kt` *(sesuaikan dengan struktur folder KMP)*
👉 Entry Point Android: `composeApp/src/androidMain/kotlin/id/ac/itera/nim123140142/tugas2/MainActivity.kt`
👉 Konfigurasi Library Ktor: `composeApp/build.gradle.kts`

---

## 📸 Dokumentasi Tampilan
Berikut adalah tangkapan layar (screenshot) dari hasil eksekusi aplikasi Tugas 6:

# Tugas 6 Pemrograman Mobile: Networking & REST API

Repository ini berisi implementasi Tugas Praktikum 6 mengenai pengambilan data dari internet (REST API) menggunakan Ktor Client pada arsitektur Kotlin Multiplatform (KMP).

## ✨ Fitur dan Implementasi
Pada tugas ini, aplikasi dibangun untuk mengambil data berita (dummy JSON) dari internet dan menampilkannya dengan antarmuka bertema **Pink Pastel**:

1. **Ktor Client & Content Negotiation:** Melakukan *HTTP GET request* secara asinkron ke endpoint API (`jsonplaceholder.typicode.com/posts`) untuk mengambil data.
2. **JSON Serialization:** Melakukan *parsing* data JSON menjadi *data class* Kotlin (`NewsArticle`) menggunakan library `kotlinx.serialization`.
3. **UI State Management (StateFlow):** Mengelola dan menampilkan kondisi layar secara dinamis berdasarkan respons jaringan, yaitu state `Loading`, `Success`, dan `Error`.
4. **Custom UI Theme:** Menggunakan palet warna kustom (Pink, Mint, Peach, Lavender, dan Baby Blue) pada daftar berita (*LazyColumn*) untuk tampilan yang dinamis dan manis.

---

## 📂 Lokasi Kode Sumber Tugas 6
Kodingan utama untuk tugas ini dapat dicek pada direktori berikut:
👉 UI, Model, & ViewModel: `composeApp/src/commonMain/kotlin/id/ac/itera/nim123140142/tugas6/AppTugas6.kt` *(sesuaikan dengan struktur folder KMP)*
👉 Entry Point Android: `composeApp/src/androidMain/kotlin/id/ac/itera/nim123140142/tugas2/MainActivity.kt`
👉 Konfigurasi Library Ktor: `composeApp/build.gradle.kts`

---

## 📸 Dokumentasi Tampilan
Berikut adalah tangkapan layar (screenshot) dari hasil eksekusi aplikasi Tugas 6:

<img width="388" height="867" alt="WhatsApp Image 2026-04-19 at 10 31 18" src="https://github.com/user-attachments/assets/3da3f200-f8ea-4c7d-a42a-2b7178749bb0" />
