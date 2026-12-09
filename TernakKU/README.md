# Backend TernakKU

Backend REST API untuk aplikasi Android Kotlin TernakKU.

## Persiapan
1. Jalankan MySQL (misalnya melalui XAMPP).
2. Buat database:
   ```sql
   CREATE DATABASE ternakku;
   ```
3. Salin `.env.example` menjadi `.env`, lalu sesuaikan DB_NAME, DB_USER, DB_PASSWORD, DB_HOST, DB_PORT, PORT dan JWT_SECRET. Jika folder backend sudah memiliki `.env`, pertahankan file itu dan pastikan variabelnya sesuai. Jangan bagikan isi `.env`.

## Menjalankan
Di terminal pada folder `TernakKU`:
```powershell
npm install
npm run dev
```
Server berjalan di port 3000. Sequelize membuat tabel `users` dan `hewan` jika belum ada; tidak menghapus tabel yang sudah ada.

## Endpoint
- POST `/api/v1/auth/register`
- POST `/api/v1/auth/login`
- GET `/api/v1/hewan` (Bearer JWT)
- GET `/api/v1/hewan/:id` (Bearer JWT)
- POST `/api/v1/hewan` (Bearer JWT)
- PUT `/api/v1/hewan/:id` (Bearer JWT)
- DELETE `/api/v1/hewan/:id` (Bearer JWT)

Body register: `{"username":"peternak","email":"peternak@example.com","password":"password123"}`
Body login: `{"email":"peternak@example.com","password":"password123"}`
Body hewan: `{"nama":"Sapi Limousin","jenis":"Sapi","tanggal_lahir":"2024-01-15","harga":15000000,"status":"tersedia"}`

`tanggal_lahir` boleh null. Status hanya `tersedia` atau `terjual`. Login mengembalikan `token` dan `user.username`; respons CRUD hewan mengikuti struktur `success`, `message`, `data` yang dipakai repository Android.

Retrofit Android menggunakan `http://10.0.2.2:3000/`, alamat tersebut benar untuk Android Emulator yang berjalan pada komputer yang sama. Untuk HTTP saat development, pastikan konfigurasi cleartext Android diizinkan; gunakan HTTPS untuk produksi.

Data hewan dipisahkan per akun menggunakan `user_id`.
