# QuestFirebase_0209

Aplikasi Android **Data Siswa** berbasis **Jetpack Compose** + **Firebase Firestore** untuk mata kuliah Pemrograman Aplikasi Mobile (PAM).

| | |
|---|---|
| NIM | 20240140209 |
| Repositori | `QuestFirebase_0209` |
| Modul | Pemrograman Aplikasi Mobile (PAM) |
| Package | `com.example.petemuan14` |

## Tentang Aplikasi

Aplikasi ini mengelola data siswa (nama, alamat, telepon) yang tersimpan di Cloud Firestore. Semua operasi CRUD dijalankan langsung ke Firebase, dan tampilan dibangun sepenuhnya dengan Jetpack Compose + Material 3.

## Fitur

- **Read** - daftar siswa dimuat dari koleksi `siswa` di Firestore
- **Create** - tambah siswa lewat form dengan validasi input (semua kolom wajib)
- **Detail** - lihat satu data siswa lengkap
- **Update** - edit data siswa, form otomatis terisi data lama
- **Delete** - hapus data dengan dialog konfirmasi "Ya / Tidak"

## Arsitektur

MVVM dengan lapisan repository:

```
app/src/main/java/com/example/petemuan14/
├── MainActivity.kt            # entry point + setup Compose
├── modeldata/Siswa.kt         # model data + UI state
├── repositori/
│   ├── RepositorySiswa.kt     # akses Firestore: getDataSiswa, postDataSiswa, getSatuSiswa, editSatuSiswa, hapusSatuSiswa
│   └── ContainerApp.kt        # AplikasiDataSiswa + dependency container sederhana
├── view/viewmodel/           # Home, Entry, Edit, Detail (SavedStateHandle), PenyediaViewModel.Factory
├── view/route/               # HomeScreen, EntrySiswaScreen, DetailSiswaScreen, EditSiswaScreen + app bar
├── view/controllNavigasi/    # peta navigasi antar layar
└── ui/theme/                 # warna, tipografi, tema Material 3
```

Alur data: `View (Compose) → ViewModel → RepositorySiswa → Firestore`.

## Teknologi

- Kotlin + Jetpack Compose (Material 3), Navigation Compose
- Firebase Firestore, Firebase Analytics, Firebase BOM 33.1.2
- ViewModel + Lifecycle Compose, Coroutines
- Android Gradle Plugin 9.4.1, Gradle 9.6

## Cara Menjalankan

1. Buka project di Android Studio (JDK 17+).
2. Pastikan `app/google-services.json` sesuai dengan project Firebase sendiri.
3. Jalankan:

   ```bash
   ./gradlew assembleDebug
   ```

4. Install ke device/emulator:

   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```

## Hasil Running & Operasi

Seluruh screenshot diambil langsung dari aplikasi yang berjalan di device fisik (build `assembleDebug` sukses).

### 1. Halaman utama (data kosong)

![Halaman utama kosong](dokumentasi/01-home.png)

### 2. Tambah siswa - form kosong

![Form tambah kosong](dokumentasi/03-entry.png)

### 3. Tambah siswa - form terisi

![Form tambah terisi](dokumentasi/04-entry-terisi.png)

### 4. Halaman utama setelah data ditambahkan

![Home setelah tambah](dokumentasi/05-home-setelah-tambah.png)

### 5. Detail siswa

![Detail siswa](dokumentasi/02-detail.png)

### 6. Edit siswa - form terisi data lama

![Edit form](dokumentasi/06-edit.png)

### 7. Edit siswa - alamat diubah

![Edit terisi](dokumentasi/07-edit-terisi.png)

### 8. Detail setelah edit tersimpan

![Detail setelah edit](dokumentasi/08-setelah-edit.png)

### 9. Konfirmasi hapus

![Dialog hapus](dokumentasi/09-konfirmasi-hapus.png)

### 10. Halaman utama setelah data dihapus

![Home setelah hapus](dokumentasi/10-home-setelah-hapus.png)

## Catatan

- Firestore security rules harus mengizinkan akses ke koleksi `siswa`, contohnya:

  ```
  rules_version = '2';
  service cloud.firestore {
    match /databases/{database}/documents {
      match /siswa/{siswaId} {
        allow read, write: if true;
      }
    }
  }
  ```

- Setelah tambah/edit/hapus, aplikasi kembali ke halaman utama (route `home`) sehingga daftar otomatis dimuat ulang dari Firestore. Detail dan edit mengambil id dari `SavedStateHandle` (argumen navigasi `idSiswa`).
