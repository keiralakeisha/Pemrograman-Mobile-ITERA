# Tugas 2 dan Tugas 3 - Pengembangan Aplikasi Mobile (Advanced Kotlin dan Jetpack Compose)

# Tugas 2 Advanced Kotlin

**Nama**: Keira Lakeisha Fachra Fuady  
**NIM**: 123140142  
**Prodi**: Teknik Informatika - Institut Teknologi Sumatera (ITERA)  
**Mata Kuliah**: Pengembangan Aplikasi Mobile

---

## 📱 Deskripsi Aplikasi
**News Feed Simulator** adalah aplikasi sederhana berbasis **Kotlin Multiplatform (KMP)** yang mendemonstrasikan penggunaan konsep *Asynchronous Programming* modern.

Aplikasi ini mensimulasikan aliran berita yang masuk secara *real-time* dan memungkinkan pengguna untuk membaca detail berita serta memfilter kategori.

## 🚀 Fitur Utama
Aplikasi ini dibangun untuk memenuhi kriteria penilaian praktikum dengan fitur sebagai berikut:

1.  **Kotlin Flow**:
    - Menggunakan `flow {}` builder untuk memancarkan data berita baru secara otomatis setiap **2 detik**.
2.  **State Management (StateFlow)**:
    - Menggunakan `StateFlow` untuk melacak dan menampilkan **jumlah berita yang telah dibaca** secara reaktif.
3.  **Coroutines (Async)**:
    - Menerapkan `suspend function` dan `delay` untuk mensimulasikan proses *loading* saat mengambil detail berita.
4.  **Flow Operators**:
    - Menggunakan operator filter untuk memilah berita berdasarkan kategori (**Teknologi** atau **Lokal**).

## 🏆 Fitur Bonus (+10%)
Saya telah mengimplementasikan fitur tambahan sesuai tantangan tugas:

- [x] **Unit Testing**: 
    - Menggunakan library `kotlinx-coroutines-test` untuk menguji logika `BeritaViewModel`.
    - Pengujian meliputi verifikasi emisi data Flow dan perhitungan StateFlow counter.
    - File test: `commonTest/kotlin/BeritaViewModelTest.kt`.
    
- [x] **Error Handling**:
    - Menggunakan operator `.catch` pada Flow untuk menangkap *exception* (simulasi error server).
    - Menampilkan *fallback UI* (Card berwarna merah) saat terjadi error, sehingga aplikasi tidak *force close*.

## 🛠️ Teknologi yang Digunakan
- **Bahasa**: Kotlin
- **Framework UI**: Compose Multiplatform
- **Concurrency**: Kotlin Coroutines & Flow
- **Testing**: Kotlin Test & Coroutines Test

## 📸 Screenshot Aplikasi

| Tampilan Utama (Flow & Counter) dan Simulasi Error Handling (Bonus) |
|:------------------------------------------------------------:|
| ![Main App]![bukti_tugas2](https://github.com/user-attachments/assets/8db2c75a-91fa-466e-aee7-38e7f7f74822)

---

# Tugas 3 Profil Interaktif (Jetpack Compose)

Aplikasi ini adalah sebuah halaman profil interaktif yang dibangun menggunakan **Jetpack Compose**.

## ✨ Fitur Aplikasi
- Menampilkan UI profil (Foto, Nama, Status, dan Kartu Kontak).
- Menerapkan desain *layout* yang rapi dengan tema warna pastel.
- Terdapat tombol **"Lihat Profil Lengkap"** yang interaktif.
- **[Bonus Terpenuhi]** Mengimplementasikan **`AnimatedVisibility`** untuk memunculkan teks biografi dengan animasi yang halus saat tombol diklik.

## 📸 Dokumentasi / Screenshot Hasil
Berikut adalah bukti tampilan aplikasi saat dijalankan dan tombol "Lihat Profil Lengkap" telah diklik:

![bukti_tugas3](https://github.com/user-attachments/assets/92e91670-9802-40c3-9d2d-3defe67e4d37)


**Terima kasih!**
