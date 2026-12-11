# Showtix: Aplikasi Pemesanan Tiket Pertunjukan Seni

Showtix adalah aplikasi mobile Android (Jetpack Compose) untuk melihat event
pertunjukan seni seperti teater, orkestra, dan tari, lalu memesan tiketnya.
Pengguna bisa melihat detail event, sisa tiket, dan batas pendaftaran, lalu
memesan tiket dengan transfer bank (upload bukti) atau bayar di loket. Admin
mengelola event dan tipe tiket, serta memverifikasi pesanan.

## Teknologi
- Android: Kotlin, Jetpack Compose, Navigation Compose, MVVM
- Backend: Node.js + Express (REST API, JSON)
- Database: PostgreSQL (cloud, [nama layanan])
- Autentikasi: JWT (access token) + refresh token

## Fitur
| No | Fitur | Status |
|----|-------|--------|
| 1 | Autentikasi (register, login, JWT, refresh token) 
| 2 | Kelola Kategori (CRUDS) 
| 3 | Kelola dan Lihat Event (CRUDS) 
| 4 | Kelola Tipe Tiket (CRUDS) 
| 5 | Pemesanan Tiket (CRUDS, upload bukti, invoice) 
| 6 | Favorit (CRUDS) 

### Minggu 1 [15 November 2026] - [19 November 2026]: SRS Bab 1 sampai Bab 3
- **Bab 1 (Pendahuluan)**: menyusun tujuan dokumen, konvensi penulisan
  (kode kebutuhan REQ-nomor dan prioritas), target pembaca, ruang lingkup
  project, referensi, serta daftar singkatan dan akronim.
- **Bab 2 (Deskripsi Umum)**: menjelaskan perspektif produk (aplikasi Android
  terhubung ke REST API dan database MySQL), merangkum enam fitur utama
  (Autentikasi, Kategori, Event, Tipe Tiket, Pemesanan, Favorit),
  mendefinisikan dua kelas pengguna (Admin dan Pengguna), lingkungan operasi,
  batasan desain, serta asumsi dan ketergantungan sistem.
- **Bab 3 (Fitur Sistem)**: menyusun kebutuhan fungsional untuk keenam fitur,
  masing-masing berisi deskripsi dan prioritas, urutan aksi dan respons,
  serta daftar kebutuhan (REQ). Di dalamnya dirinci logika sisa tiket per tipe,
  label "Tiket habis terjual", status pesanan (Menunggu, Dikonfirmasi,
  Ditolak), dan dua metode pembayaran (transfer dengan upload bukti, dan
  bayar di loket).

### Minggu 2 [20 November 2026 - 24 November 2026] Penyempurnaan SRS (Bab 4 sampai 6) dan Pembuatan Diagram

Di minggu ini aku melanjutkan penyusunan dokumen SRS Showtix dan melengkapi diagram pendukungnya. Belum ada kode aplikasi yang ditulis, jadi fokusnya masih di perancangan.

**Bab 4: Kebutuhan Antarmuka Eksternal**
Berisi gambaran bagaimana aplikasi berhubungan dengan pihak luar, yaitu antarmuka pengguna (halaman-halaman yang dipakai pengguna dan admin), antarmuka perangkat keras (kebutuhan perangkat Android, kamera untuk memindai barcode, dan akses penyimpanan), serta antarmuka perangkat lunak (komunikasi aplikasi dengan REST API dan basis data).

**Bab 5: Kebutuhan Nonfungsional**
Berisi syarat mutu aplikasi di luar fitur utama, seperti kinerja, keamanan (login, token, dan penyimpanan kata sandi), kemudahan penggunaan, keandalan, dan kemudahan pemeliharaan. Isinya kubuat secara umum agar tetap sesuai dengan aplikasi ketika sudah jadi.

**Bab 6: Kebutuhan Lain (Basis Data)**
Berisi rancangan data aplikasi, terdiri dari:
- **ERD**: gambaran data apa saja yang dikelola dan bagaimana hubungannya (User, Kategori, Event, TipeTiket, Pemesanan, dan Favorit).
- **RAT (Relasi Antar Tabel)**: struktur tabel yang sebenarnya, lengkap dengan kunci utama dan kunci tamu, beserta aturan saat data induk dihapus.
- **Kamus Data**: daftar kolom setiap tabel beserta tipe datanya.

**Diagram pendukung**
- Use case diagram beserta penjelasan alurnya.
- Flowchart untuk tiap fitur utama (Autentikasi, Kategori, Event, Tipe Tiket, Pemesanan, dan Favorit), dengan pembagian peran Admin dan Pengguna.
- ERD dan RAT.

**Keputusan teknis yang diambil**
- Backend memakai Node.js dengan Express (REST API).
- Basis data memakai PostgreSQL di layanan cloud.
- Autentikasi memakai JWT dengan refresh token.

### Minggu 3 [25 November 2026 - 5 Desember 2026]: Revisi Kamus Data dan Diagram SRS

Di minggu ini aku mengerjakan revisi pada dokumen SRS Showtix, terutama kamus data dan diagram-diagram pendukungnya. Belum ada kode aplikasi yang ditulis, jadi fokusnya masih di perancangan.

**Pemeriksaan SRS (28/11/2026)**
- Memeriksa kesesuaian SRS dengan pedoman project dan antar bab.
- Memperbaiki bagian yang belum sinkron.

**Revisi Kamus Data (04/12/2026)**
- Kamus data dipisah per tabel: **User**, **Kategori**, **Event**, **TipeTiket**, **Pemesanan**, dan **Favorit**.
- Setiap tabel berisi **nama kolom**, **tipe data**, **kunci** (PK, FK, atau UNIK), **keterangan**, dan **contoh data**.
- Dengan format ini, kamus data lebih mudah dibaca dan dicocokkan dengan RAT.

**Revisi Use Case Diagram (04/12/2026)**
- Menambah relasi **include** dan **extend** antar use case, beserta penjelasannya pada Bab 2.3.
- **Include**: Pesan Tiket dan Lihat Riwayat Pesanan selalu memakai tampilan invoice, dan Kelola Tipe Tiket selalu dibuka dari dalam Kelola Event.
- **Extend**: Unggah Bukti Transfer hanya jalan kalau memilih transfer; Lihat Detail Event, Kelola Favorit, dan Pesan Tiket hanya dipakai kalau pengguna memilihnya; Verifikasi Pesanan dijalankan Admin dari Kelola Pesanan.

**Revisi Flowchart dan Activity Diagram (05/12/2026)**
- Diagram yang tadinya menggabungkan semua aksi dalam satu gambar sekarang dipisah per **aksi CRUDS** (tambah, lihat, ubah, hapus, cari).
- Diagram juga dipisah per **peran** (Admin dan Pengguna), untuk fitur Kategori, Event, Tipe Tiket, Pemesanan, dan Favorit.
- Activity diagram memakai tiga lajur: pengguna atau admin, aplikasi Android, dan backend REST API beserta database.

**Perapian dokumen (05/12/2026)**
- Menyamakan penomoran gambar menjadi urut (**Gambar 1 sampai 68**).
- Memperbarui Revision History sampai **versi 1.0**.
- Merapikan penulisan dokumen.

### Minggu 5 (08/12/2026 - 11/12/2026)

**Setup Project Backend (08/12/2026)**
- Membuat project Node.js dan menginstall dependency utama: express, pg, bcrypt, jsonwebtoken, multer, dotenv, cors, dan nodemon (dev dependency)
- Menyusun struktur folder backend (src/config, src/controllers, src/middlewares, src/routes, uploads)
- Membuat database PostgreSQL di Supabase dan menjalankan skrip pembuatan 6 tabel sesuai Kamus Data dan RAT pada SRS final (users, kategori, event, tipe_tiket, pemesanan, favorit)
- Menghubungkan aplikasi Node.js ke database Supabase menggunakan library pg, dan memastikan koneksi berhasil
- Membangun server dasar menggunakan Express dan memastikan server dapat berjalan di localhost

**Implementasi Fitur Autentikasi (11/12/2026)**
- Membuat endpoint Register dan Login dengan enkripsi password menggunakan bcrypt
- Membuat sistem JWT Access Token dan Refresh Token untuk autentikasi
- Membuat middleware verifikasi token dan middleware pembatasan akses berdasarkan role (admin/pengguna)
- Menguji seluruh endpoint Autentikasi (Register, Login, Refresh Token, Logout) menggunakan Postman, hasil sesuai dengan yang diharapkan

**Implementasi Fitur Kelola Kategori**
- Membuat endpoint CRUDS (Create, Read, Update, Delete, Search) untuk data kategori
- Membatasi akses Create, Update, dan Delete hanya untuk role admin
- Menguji seluruh endpoint menggunakan Postman, hasil sesuai dengan yang diharapkan

**Implementasi Fitur Kelola Event**
- Membuat endpoint CRUDS untuk data event, termasuk relasi dengan tabel kategori
- Menambahkan fitur upload poster event menggunakan multer
- Membatasi akses Create, Update, dan Delete hanya untuk role admin, sedangkan Read dan Search dapat diakses pengguna
- Menguji seluruh endpoint menggunakan Postman, hasil sesuai dengan yang diharapkan

**Implementasi Fitur Kelola Tipe Tiket**
- Membuat endpoint CRUDS untuk data tipe tiket, termasuk validasi kuota tiket
- Membatasi akses Create, Update, dan Delete hanya untuk role admin
- Menguji seluruh endpoint menggunakan Postman, hasil sesuai dengan yang diharapkan

**Implementasi Fitur Pemesanan**
- Membuat endpoint pemesanan tiket dengan upload bukti pembayaran menggunakan multer
- Menambahkan validasi kuota tiket dan tanggal tutup pemesanan event
- Membuat fitur verifikasi pesanan oleh admin (konfirmasi/tolak) beserta pengembalian kuota tiket apabila pesanan ditolak
- Menguji seluruh endpoint menggunakan Postman, termasuk skenario validasi kuota dan batas akses berdasarkan role, hasil sesuai dengan yang diharapkan

**Implementasi Fitur Favorit**
- Membuat endpoint Create, Read, Delete, dan Search untuk fitur favorit event milik pengguna
- Menguji seluruh endpoint menggunakan Postman, hasil sesuai dengan yang diharapkan
