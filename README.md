# Tugas 7 - Pastel Notes App

Aplikasi pencatatan sederhana (Notes App) berbasis Android yang dibangun menggunakan **Compose Multiplatform** dan **SQLDelight** untuk penyimpanan database lokal. Aplikasi ini memiliki fitur CRUD lengkap dengan antarmuka bertema Pink Pastel yang cantik dan dukungan *Dark Mode*.

---

## Fitur Utama (Features)

* **Create:** Menambahkan catatan baru dengan judul dan isi.
* **Read:** Menampilkan daftar catatan dalam bentuk kartu warna-warni yang responsif.
* **Update:** Mengedit judul atau isi catatan yang sudah ada.
* **Delete:** Menghapus catatan dari database secara permanen.
* **Search:** Mencari catatan berdasarkan kata kunci (judul/isi).
* **Dynamic Theming:** Tema Pink Pastel khusus yang sudah dikunci (bebas dari intervensi warna sistem bawaan) dan fitur *Dark Mode* interaktif.

---

## Teknologi yang Digunakan (Tech Stack)

* **Bahasa:** Kotlin
* **UI Framework:** Jetpack Compose / Compose Multiplatform
* **Database:** SQLDelight (Local SQLite Database)
* **Asynchronous:** Kotlin Coroutines & Flow
* **Arsitektur:** Repository Pattern

---

## Dokumentasi (Screenshots)

| Tampilan Terang (Light Mode) | Tampilan Gelap (Dark Mode) |
| :---: | :---: |
| "<img width="386" height="869" alt="WhatsApp Image 2026-04-24 at 12 06 09" src="https://github.com/user-attachments/assets/e50363fb-12ad-4a97-b2a7-9d75a062cff7" />| "<img width="380" height="868" alt="WhatsApp Image 2026-04-24 at 12 06 37" src="https://github.com/user-attachments/assets/3b186f5e-aafa-4b73-8461-f5a90ac9bcf2" />|

Link Demo: https://drive.google.com/file/d/17C9SdrOxx3vQECjGUC7VDLkw5veyA157/view?usp=sharing

## Cara Menjalankan Aplikasi (How to Run)

1.  **Clone repositori ini:**
    ```bash
    git clone [https://github.com/username-kamu/nama-repo-kamu.git](https://github.com/username-kamu/nama-repo-kamu.git)
    ```
2.  Buka folder *project* menggunakan **Android Studio**.
3.  Tunggu proses sinkronisasi Gradle (gajah 🐘) selesai.
4.  Pilih *device* atau emulator (misal: Pixel 6 API 33).
5.  Klik tombol **Run (▶️)** di pojok kanan atas atau tekan `Shift + F10`.

---
*Dibuat untuk memenuhi Tugas 7 Pemrograman Mobile / Aplikasi Multiplatform.*
