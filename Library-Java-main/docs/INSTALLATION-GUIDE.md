# Panduan Instalasi NetBeans dan MySQL

## 1. Tujuan Panduan

Dokumen ini menjelaskan langkah instalasi dan konfigurasi lingkungan kerja untuk menjalankan aplikasi Sistem Perpustakaan, mulai dari JDK, MySQL, NetBeans, import database, sampai menjalankan project. Dokumen ini juga menyediakan placeholder screenshot agar mudah diubah menjadi panduan bergambar.

## 2. Kebutuhan Awal

Siapkan terlebih dahulu:

- Windows 10 atau Windows 11
- JDK 17
- MySQL Server
- NetBeans IDE
- Koneksi internet untuk mengunduh dependency Maven

## 3. Instalasi JDK 17

### Langkah-langkah

1. Unduh JDK 17 dari situs resmi Oracle atau distribusi OpenJDK.
2. Jalankan file installer.
3. Ikuti wizard instalasi sampai selesai.
4. Pastikan `java` dan `javac` bisa diakses dari terminal.

### Verifikasi

Jalankan command berikut di terminal:

```bash
java -version
javac -version
```

### Placeholder Screenshot

- `[Screenshot 1: Halaman download JDK 17]`
- `[Screenshot 2: Proses instalasi JDK]`
- `[Screenshot 3: Hasil java -version dan javac -version]`

## 4. Instalasi MySQL Server

### Langkah-langkah

1. Unduh MySQL Installer atau paket MySQL Server.
2. Jalankan installer.
3. Pilih tipe instalasi sesuai kebutuhan, minimal `MySQL Server`.
4. Tentukan port, umumnya `3306`.
5. Buat password untuk user `root`.
6. Selesaikan konfigurasi service MySQL.

### Placeholder Screenshot

- `[Screenshot 4: Pemilihan produk MySQL Server]`
- `[Screenshot 5: Pengaturan port MySQL]`
- `[Screenshot 6: Pengaturan password root]`
- `[Screenshot 7: Instalasi MySQL selesai]`

## 5. Membuat Database Aplikasi

### Opsi menggunakan MySQL Command Line

1. Buka terminal atau MySQL Command Line Client.
2. Login ke MySQL:

```bash
mysql -u root -p
```

3. Import script database:

```sql
SOURCE path_ke_file/library_system.sql;
```

### Opsi menggunakan MySQL Workbench

1. Buka MySQL Workbench.
2. Buat koneksi ke server MySQL.
3. Buka file `database/library_system.sql`.
4. Jalankan script.

### Placeholder Screenshot

- `[Screenshot 8: Login MySQL Command Line]`
- `[Screenshot 9: Import SQL di MySQL Workbench]`
- `[Screenshot 10: Database library_system berhasil dibuat]`

## 6. Instalasi NetBeans IDE

### Langkah-langkah

1. Unduh NetBeans IDE dari situs resmi Apache NetBeans.
2. Jalankan installer.
3. Pastikan NetBeans mendeteksi JDK 17.
4. Selesaikan proses instalasi.

### Placeholder Screenshot

- `[Screenshot 11: Halaman download NetBeans]`
- `[Screenshot 12: Proses instalasi NetBeans]`
- `[Screenshot 13: NetBeans berhasil dibuka]`

## 7. Membuka Project di NetBeans

### Langkah-langkah

1. Buka NetBeans.
2. Pilih menu `File > Open Project`.
3. Arahkan ke folder project `Library-Java`.
4. Klik `Open Project`.
5. Tunggu NetBeans memuat project Maven dan dependency.

### Placeholder Screenshot

- `[Screenshot 14: Menu Open Project]`
- `[Screenshot 15: Pemilihan folder project]`
- `[Screenshot 16: Project tampil di panel NetBeans]`

## 8. Konfigurasi Database di Project

File yang harus diperiksa:

`src/main/java/com/library/config/DatabaseConfig.java`

Sesuaikan bagian berikut:

```java
public static final String URL = "jdbc:mysql://localhost:3306/library_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
public static final String USERNAME = "root";
public static final String PASSWORD = "password_mysql_anda";
```

Jika MySQL Anda:

- Menggunakan password root kosong, biarkan `PASSWORD = "";`
- Menggunakan port selain `3306`, sesuaikan di URL
- Berjalan di komputer server lain, ganti `localhost` dengan IP server

### Placeholder Screenshot

- `[Screenshot 17: File DatabaseConfig.java]`
- `[Screenshot 18: Pengubahan URL, USERNAME, dan PASSWORD]`

## 9. Build Project di NetBeans

### Langkah-langkah

1. Klik kanan project.
2. Pilih `Clean and Build`.
3. Tunggu proses Maven selesai.
4. Pastikan tidak ada error kompilasi.

### Placeholder Screenshot

- `[Screenshot 19: Menu Clean and Build]`
- `[Screenshot 20: Build Success di Output NetBeans]`

## 10. Menjalankan Aplikasi

### Langkah-langkah

1. Pastikan MySQL sedang aktif.
2. Klik kanan project.
3. Pilih `Run`.
4. Tunggu form login muncul.
5. Login menggunakan akun default.

### Akun default

- Admin: `admin / admin123`
- Petugas: `petugas / petugas123`

### Placeholder Screenshot

- `[Screenshot 21: Tampilan login aplikasi]`
- `[Screenshot 22: Dashboard setelah login]`

## 11. Menjalankan lewat Terminal

### Dengan Maven

```bash
mvn compile
mvn exec:java
```

### Dengan javac untuk validasi source

```powershell
Set-Location "d:\Bahan Ajar\Genap-2025-2026\Library-Java"
if (!(Test-Path out)) { New-Item -ItemType Directory -Path out | Out-Null }
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

### Placeholder Screenshot

- `[Screenshot 23: Terminal compile project]`
- `[Screenshot 24: Hasil run aplikasi dari NetBeans]`

## 12. Verifikasi Setelah Instalasi

Setelah sistem berjalan, lakukan pengecekan berikut:

1. Login admin berhasil.
2. Data contoh buku tampil.
3. Data contoh anggota tampil.
4. Dashboard menampilkan statistik.
5. Peminjaman bisa dilakukan.
6. Pengembalian bisa dilakukan.
7. Laporan bisa ditampilkan.

### Placeholder Screenshot

- `[Screenshot 25: Data buku tampil]`
- `[Screenshot 26: Data anggota tampil]`
- `[Screenshot 27: Laporan tampil]`

## 13. Troubleshooting Instalasi

### Kasus 1: NetBeans tidak mendeteksi JDK

Solusi:

1. Pastikan JDK 17 sudah terinstal.
2. Buka pengaturan Java Platform di NetBeans.
3. Tambahkan lokasi folder JDK secara manual.

### Kasus 2: Project gagal build karena dependency

Solusi:

1. Pastikan internet tersedia.
2. Jalankan `mvn -version` untuk cek Maven.
3. Klik `Reload Project` di NetBeans bila perlu.

### Kasus 3: Gagal koneksi ke MySQL

Solusi:

1. Pastikan service MySQL aktif.
2. Cek username dan password di `DatabaseConfig.java`.
3. Pastikan database `library_system` sudah dibuat.

### Kasus 4: Form login muncul tetapi data tidak bisa dimuat

Solusi:

1. Cek apakah script SQL sudah diimport sepenuhnya.
2. Cek tabel `users`, `books`, dan `members`.
3. Pastikan koneksi berhasil tanpa error.

## 14. Rekomendasi Penyusunan Screenshot Final

Saat mengubah dokumen ini menjadi panduan final dengan gambar nyata, gunakan aturan berikut:

1. Gunakan screenshot resolusi jelas.
2. Beri nomor gambar berurutan.
3. Tambahkan caption di bawah gambar.
4. Potong area yang tidak relevan.
5. Sembunyikan password sensitif saat screenshot.

## 15. Penutup

Dengan mengikuti panduan ini, lingkungan kerja untuk aplikasi Sistem Perpustakaan dapat disiapkan secara sistematis. Dokumen ini dapat dipakai sebagai lampiran implementasi proyek, bahan demo, maupun panduan instalasi bagi admin laboratorium atau operator perpustakaan.