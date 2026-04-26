# Pastel Notes (Compose Multiplatform)

Aplikasi pencatat (*notes*) lintas platform (Android & Desktop) dengan tema Pink Pastel yang menggemaskan! ✨ Dibangun menggunakan **Kotlin Multiplatform (KMP)** sebagai pemenuhan Tugas 7 dan Tugas 8.

## Fitur Utama

### 1. KMP Local Storage - Tugas 7 (SQLDelight)
Aplikasi ini memiliki fungsionalitas CRUD (*Create, Read, Update, Delete*) yang menyimpan data secara lokal:
* **Tambah Catatan:** Menyimpan catatan baru dengan warna kartu pastel yang dinamis.
* **Edit Catatan:** Memperbarui judul dan isi catatan.
* **Hapus Catatan:** Menghapus catatan yang tidak lagi diperlukan.
* **Cari Catatan:** Fitur pencarian (*search bar*) yang langsung merespons ketikan pengguna.

### 2. Platform-Specific API & DI - Tugas 8 (expect/actual & Koin)
Aplikasi ini tidak hanya berjalan di dua OS, tapi juga mampu berkomunikasi dengan fitur asli sistem operasi tersebut:
* **Deteksi Perangkat (Koin DI):** Mengambil nama sistem operasi (contoh: *Device: Android 13* atau *Device: Windows 11*) secara otomatis dan disuntikkan ke UI menggunakan **Koin**.
* **Native Share Intent:** * Di **Android**: Menampilkan pop-up *Share* bawaan HP untuk membagikan teks catatan ke WhatsApp/aplikasi lain.
  * Di **Desktop (JVM)**: Berfungsi sebagai tombol *Copy to Clipboard* untuk menyalin isi catatan.

### 3. Tema Terang & Gelap (Dark Mode)
Mendukung pergantian tema dari Pink Pastel (Terang) menjadi variasi warna gelap yang nyaman di mata tanpa merusak struktur UI.

---

## 📸 Dokumentasi (Screenshots)

<img width="391" height="865" alt="WhatsApp Image 2026-04-26 at 17 36 24" src="https://github.com/user-attachments/assets/5ad7d7bb-87e4-4d16-aa03-91d8c12c56de" />
<img width="391" height="865" alt="WhatsApp Image 2026-04-26 at 17 36 52" src="https://github.com/user-attachments/assets/5007c366-b667-45cb-9e9d-8751e40c6096" />


Link Demo: https://drive.google.com/file/d/1a9VHelHJv1tYa1J6xGHQu5Qg2JchspVz/view?usp=sharing
---

## Teknologi yang Digunakan
* **UI Framework:** Compose Multiplatform
* **Database:** SQLDelight (Local SQLite)
* **Dependency Injection:** Koin
* **Asynchronous:** Kotlin Coroutines & Flow
* **Architecture:** Pattern `expect/actual`

## Cara Menjalankan Aplikasi

1. *Clone* repositori ini.
2. Buka proyek menggunakan **Android Studio**.
3. Tunggu proses *Sync Gradle* selesai.
4. Pilih target perangkat:
   * **`composeApp`** untuk menjalankan di Emulator/HP Android.
   * **`desktopApp`** (atau ketik `./gradlew run` di terminal) untuk menjalankan di Laptop/PC.
