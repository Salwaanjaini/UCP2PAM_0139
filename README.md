# TernakKU
### Aplikasi Manajemen dan Pemantauan Data Hewan Ternak Berbasis Android

## 1. Deskripsi Project

**TernakKU** merupakan aplikasi berbasis Android yang dikembangkan untuk membantu pengguna dalam mengelola dan memantau data hewan ternak secara digital. Aplikasi ini menyediakan fitur autentikasi pengguna serta pengelolaan data hewan ternak yang meliputi penambahan, penampilan, pengubahan, dan penghapusan data.

Aplikasi ini dikembangkan menggunakan Kotlin dengan Jetpack Compose sebagai teknologi antarmuka pengguna. Backend menggunakan Node.js dan Express.js sebagai layanan API, sedangkan MySQL digunakan sebagai database untuk menyimpan data pengguna dan hewan ternak.

TernakKU dirancang dengan tampilan antarmuka bernuansa pink agar memberikan kesan modern, sederhana, dan nyaman digunakan.

## 2. Fitur Aplikasi

### A. Autentikasi Pengguna
- Registrasi akun pengguna.
- Login menggunakan email dan password.
- Validasi input pada halaman registrasi dan login.
- Penyimpanan JWT Token setelah login berhasil.
- Logout untuk mengakhiri sesi pengguna.

### B. Dashboard
- Menampilkan halaman utama aplikasi.
- Menampilkan informasi total hewan ternak.
- Menampilkan jumlah hewan berstatus tersedia.
- Menampilkan jumlah hewan berstatus terjual.
- Navigasi menuju pengelolaan data hewan.
- Fitur logout.

### C. Manajemen Data Hewan
- Menampilkan daftar hewan ternak.
- Menambahkan data hewan ternak.
- Melihat detail data hewan.
- Mengubah data hewan.
- Menghapus data hewan.
- Memilih tanggal lahir melalui komponen kalender.
- Mengatur status hewan menjadi tersedia atau terjual.
- Menampilkan harga hewan dalam format Rupiah.

## 3. Teknologi yang Digunakan

| Teknologi | Kegunaan |
|---|---|
| Kotlin | Bahasa pemrograman Android |
| Jetpack Compose | Pembuatan antarmuka Android |
| Material 3 | Komponen desain aplikasi |
| ViewModel | Pengelolaan state aplikasi |
| StateFlow | Pengelolaan perubahan data |
| Retrofit | Komunikasi aplikasi dengan API |
| Gson | Konversi JSON |
| Node.js | Runtime backend |
| Express.js | Framework REST API |
| MySQL | Database |
| Sequelize | ORM database |
| JWT | Autentikasi pengguna |
| Bcrypt | Hashing password |
| Gradle | Build aplikasi Android |

## 4. Struktur Project

```text
ucp2/
│
├── app/
│   └── src/main/
│       ├── java/com/example/ternakku/
│       │   ├── data/
│       │   │   ├── model/
│       │   │   ├── remote/
│       │   │   └── repository/
│       │   │
│       │   ├── navigation/
│       │   ├── ui/
│       │   │   ├── screen/
│       │   │   ├── theme/
│       │   │   └── viewmodel/
│       │   │
│       │   └── MainActivity.kt
│       │
│       └── AndroidManifest.xml
│
├── TernakKU/
│   ├── src/
│   │   ├── config/
│   │   ├── controllers/
│   │   ├── middleware/
│   │   ├── models/
│   │   └── routes/
│   │
│   ├── .env
│   ├── package.json
│   ├── package-lock.json
│   └── index.js
│
└── README.md
```

## 5. Persiapan Menjalankan Project

Pastikan perangkat sudah memiliki:

1. Android Studio.
2. JDK yang sesuai dengan konfigurasi Gradle project.
3. Node.js dan NPM.
4. MySQL Server.
5. Android Emulator atau perangkat Android.
6. Koneksi internet atau jaringan lokal yang diperlukan.

## 6. Cara Menjalankan Backend

Backend harus dijalankan terlebih dahulu sebelum aplikasi Android digunakan.

### Langkah 1 – Masuk ke folder backend

Buka terminal pada folder project, kemudian jalankan:

```powershell
cd TernakKU
```

### Langkah 2 – Install dependencies

```powershell
npm install
```

Perintah tersebut akan menginstal seluruh library yang dibutuhkan backend berdasarkan package.json.

### Langkah 3 – Konfigurasi file .env

Pastikan file `.env` tersedia di folder backend.

Contoh konfigurasi:

```env
DB_NAME=ternakku
DB_USER=root
DB_PASSWORD=password_mysql
DB_HOST=localhost
DB_PORT=3306

PORT=3000

JWT_SECRET=ganti_dengan_secret_yang_aman
```

Sesuaikan konfigurasi database dengan MySQL yang digunakan pada komputer.

**Catatan:** Jangan membagikan file `.env` yang berisi password dan JWT Secret ke publik.

### Langkah 4 – Jalankan backend

```powershell
node index.js
```

Jika backend berhasil berjalan, server akan aktif menggunakan port yang dikonfigurasi, yaitu port 3000 apabila menggunakan konfigurasi di atas.

Biarkan terminal backend tetap berjalan.

## 7. Cara Menjalankan Aplikasi Android

### Langkah 1 – Buka project

Buka Android Studio, kemudian pilih folder utama project `ucp2`.

### Langkah 2 – Pastikan alamat API

Periksa file:

```text
app/src/main/java/com/example/ternakku/data/remote/RetrofitClient.kt
```

Konfigurasi alamat API untuk Android Emulator:

```kotlin
private const val BASE_URL =
    "http://10.0.2.2:3000/"
```

Alamat `10.0.2.2` digunakan agar Android Emulator dapat mengakses localhost komputer.

### Langkah 3 – Build aplikasi

Buka terminal pada folder utama project `ucp2`, kemudian jalankan:

```powershell
.\gradlew.bat assembleDebug
```

Tunggu sampai proses build selesai.

Jika muncul:

```text
BUILD SUCCESSFUL
```

Artinya proses kompilasi aplikasi berhasil.

### Langkah 4 – Jalankan aplikasi

Jalankan aplikasi melalui Android Studio dengan memilih perangkat emulator, kemudian klik tombol **Run**.

Aplikasi juga dapat dibangun menjadi APK melalui perintah:

```powershell
.\gradlew.bat assembleDebug
```

File APK hasil build berada di:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 8. Alur Penggunaan Aplikasi

1. Pengguna membuka aplikasi TernakKU.
2. Pengguna melakukan registrasi jika belum memiliki akun.
3. Pengguna login menggunakan email dan password.
4. Sistem memvalidasi akun melalui backend.
5. Backend mengirimkan JWT Token setelah login berhasil.
6. Aplikasi menyimpan token untuk autentikasi permintaan API.
7. Pengguna masuk ke halaman Dashboard.
8. Pengguna dapat membuka katalog hewan ternak.
9. Pengguna dapat menambah, melihat detail, mengedit, dan menghapus data hewan.
10. Pengguna dapat melakukan logout untuk mengakhiri sesi.

## 9. Endpoint API

| Method | Endpoint | Fungsi |
|---|---|---|
| POST | `/api/v1/auth/register` | Registrasi pengguna |
| POST | `/api/v1/auth/login` | Login pengguna |
| GET | `/api/v1/hewan` | Mengambil seluruh data hewan |
| GET | `/api/v1/hewan/:id` | Mengambil detail hewan |
| POST | `/api/v1/hewan` | Menambahkan hewan |
| PUT | `/api/v1/hewan/:id` | Memperbarui data hewan |
| DELETE | `/api/v1/hewan/:id` | Menghapus data hewan |

Endpoint pengelolaan hewan menggunakan autentikasi JWT dengan format header:

```text
Authorization: Bearer <JWT_TOKEN>
```

## 10. Troubleshooting

### A. Backend tidak dapat dijalankan

Pastikan:
- Node.js sudah terinstal.
- Dependencies sudah diinstal menggunakan `npm install`.
- File `index.js` tersedia.
- Konfigurasi `.env` sudah benar.

### B. Database tidak terhubung

Periksa:
- MySQL Server sudah aktif.
- Nama database benar.
- Username dan password MySQL sesuai.
- Port database sesuai konfigurasi.

### C. Aplikasi tidak dapat terhubung ke backend

Pastikan:
- Backend sudah berjalan.
- Port API sesuai konfigurasi.
- BASE_URL pada RetrofitClient.kt benar.
- Emulator menggunakan alamat `10.0.2.2` untuk mengakses localhost komputer.

### D. Build Android mengalami kegagalan

Jalankan:

```powershell
.\gradlew.bat clean
.\gradlew.bat assembleDebug
```

Periksa kembali pesan error apabila proses build masih gagal.

## 11. Kesimpulan

Project TernakKU merupakan aplikasi manajemen data hewan ternak berbasis Android yang mengintegrasikan teknologi mobile dan backend API. Aplikasi ini menyediakan autentikasi pengguna serta fitur CRUD (Create, Read, Update, Delete) untuk membantu pengelolaan informasi hewan ternak.

Dengan adanya aplikasi TernakKU, pengelolaan data hewan ternak dapat dilakukan secara lebih praktis, terstruktur, dan terkomputerisasi.

---

**Nama Project:** TernakKU  
**Platform:** Android  
**Bahasa Pemrograman:** Kotlin dan JavaScript  
**Backend:** Node.js dan Express.js  
**Database:** MySQL  
**UI Framework:** Jetpack Compose  
**Build System:** Gradle
