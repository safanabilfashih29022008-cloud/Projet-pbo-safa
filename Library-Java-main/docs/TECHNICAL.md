# Dokumentasi Teknis Sistem Perpustakaan

## 1. Ringkasan Arsitektur

Sistem ini adalah aplikasi desktop berbasis Java Swing dengan pola berlapis sederhana:

- `ui`: antarmuka pengguna, frame, sidebar, form, tabel, dan panel modul.
- `service`: aturan bisnis dan validasi proses.
- `dao`: akses database menggunakan JDBC.
- `model`: representasi entitas data.
- `config`: koneksi dan parameter utama aplikasi.
- `util`: helper umum seperti tema UI, dialog, tanggal, print, dan sesi.

Alur data utama:

1. Pengguna berinteraksi dari modul UI.
2. UI memanggil service.
3. Service memvalidasi input dan menjalankan aturan bisnis.
4. DAO menjalankan query JDBC ke MySQL.
5. Hasil dikembalikan ke service dan ditampilkan kembali ke UI.

## 2. Teknologi dan Prasyarat

Komponen utama:

- Java 17
- Java Swing
- JDBC
- MySQL Server 8.x atau kompatibel
- Maven
- NetBeans IDE

Prasyarat instalasi development:

- JDK 17 sudah terpasang dan `java` serta `javac` dapat diakses.
- MySQL aktif dan database dapat dibuat.
- NetBeans mendukung project Maven.
- Driver MySQL diambil dari dependency Maven `mysql-connector-j`.

## 3. Struktur Project

```text
Library-Java/
|-- database/
|   `-- library_system.sql
|-- docs/
|   |-- DIAGRAMS.md
|   |-- OPERATIONAL.md
|   `-- TECHNICAL.md
|-- out/
|-- pom.xml
|-- README.md
`-- src/main/java/com/library/
    |-- Main.java
    |-- config/
    |-- dao/
    |-- model/
    |-- service/
    |-- ui/
    `-- util/
```

Penjelasan package:

- `config`: `DatabaseConfig`, `DatabaseConnection`
- `dao`: `UserDao`, `BookDao`, `MemberDao`, `DashboardDao`, `LoanDao`, `ReturnDao`, `ReportDao`
- `model`: `User`, `Book`, `Member`, `Loan`, `ReturnTransaction`, `DashboardStats`, `ComboItem`, `ReportData`
- `service`: `AuthService`, `BookService`, `MemberService`, `DashboardService`, `LoanService`, `ReturnService`, `ReportService`
- `ui`: `LoginFrame`, `MainFrame`, panel dashboard, buku, anggota, peminjaman, pengembalian, laporan
- `util`: helper sesi, tema, validasi, dialog, print, tabel, dan tanggal

## 4. Detail Database

Script database ada pada `database/library_system.sql`.

Tabel inti:

### `users`

Fungsi: menyimpan akun login.

Kolom utama:

- `id`: primary key
- `full_name`: nama lengkap pengguna
- `username`: username unik
- `password`: password login
- `role`: `ADMIN` atau `PETUGAS`

### `books`

Fungsi: menyimpan data buku dan stok.

Kolom utama:

- `book_code`
- `title`
- `author`
- `publisher`
- `publish_year`
- `category`
- `rack_location`
- `stock`
- `status`

### `members`

Fungsi: menyimpan data anggota perpustakaan.

Kolom utama:

- `member_code`
- `name`
- `address`
- `phone`
- `register_date`
- `status`

### `loans`

Fungsi: menyimpan transaksi peminjaman.

Kolom utama:

- `loan_code`
- `member_id`
- `book_id`
- `user_id`
- `loan_date`
- `due_date`
- `quantity`
- `status`

### `returns`

Fungsi: menyimpan transaksi pengembalian dan denda.

Kolom utama:

- `return_code`
- `loan_id`
- `return_date`
- `late_days`
- `fine_per_day`
- `total_fine`
- `notes`

## 5. Aturan Bisnis Utama

### Login

- Username, password, dan role wajib diisi.
- Login berhasil jika kombinasi ketiganya cocok dengan data pada tabel `users`.
- Role mempengaruhi hak akses UI.

### Hak Akses

- `ADMIN`: akses penuh ke seluruh menu, termasuk simpan dan hapus master data.
- `PETUGAS`: dapat login, melihat dashboard, mencari data, memproses transaksi, mencetak bukti, dan melihat laporan.
- Di UI saat ini, aksi CRUD master data untuk petugas dinonaktifkan.

### Buku

- Buku wajib memiliki kode unik.
- Stok tidak boleh negatif.
- Status buku otomatis dianggap `TERSEDIA` bila stok > 0 dan `HABIS` bila stok = 0.

### Anggota

- Anggota wajib memiliki kode unik.
- Hanya anggota berstatus `AKTIF` yang dapat muncul pada transaksi peminjaman.

### Peminjaman

- Hanya buku dengan stok > 0 yang dapat dipilih.
- Batas pengembalian tidak boleh lebih awal dari tanggal pinjam.
- Saat transaksi sukses, stok buku berkurang otomatis.
- Jika stok tidak cukup, transaksi ditolak.

### Pengembalian

- Hanya transaksi dengan status `DIPINJAM` yang dapat dikembalikan.
- Sistem menghitung keterlambatan menggunakan selisih tanggal kembali dengan tanggal jatuh tempo.
- Rumus denda: `denda = hari terlambat x tarif denda`.
- Saat pengembalian sukses, status pinjaman berubah menjadi `DIKEMBALIKAN` dan stok buku bertambah.

## 6. Konfigurasi Koneksi Database

File konfigurasi utama: `src/main/java/com/library/config/DatabaseConfig.java`

Parameter yang dapat diubah:

- `URL`
- `USERNAME`
- `PASSWORD`
- `DEFAULT_FINE_PER_DAY`

Contoh konfigurasi umum:

```java
public static final String URL = "jdbc:mysql://localhost:3306/library_system?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta";
public static final String USERNAME = "root";
public static final String PASSWORD = "";
public static final double DEFAULT_FINE_PER_DAY = 2000.0;
```

Catatan:

- Untuk server produksi, gunakan password MySQL yang kuat.
- Bila zona waktu berbeda, sesuaikan parameter `serverTimezone`.
- Jika MySQL berjalan di host lain, ganti `localhost` dengan alamat server.

## 7. Panduan Build dan Run

### Opsi 1: NetBeans

1. Buka NetBeans.
2. Pilih `Open Project`.
3. Arahkan ke folder project ini.
4. Tunggu Maven resolve dependency.
5. Jalankan class `Main.java`.

### Opsi 2: Terminal dengan Maven

```bash
mvn compile
mvn exec:java
```

### Opsi 3: Validasi cepat dengan `javac`

Contoh yang sudah tervalidasi di environment kerja:

```powershell
Set-Location "d:\Bahan Ajar\Genap-2025-2026\Library-Java"
if (!(Test-Path out)) { New-Item -ItemType Directory -Path out | Out-Null }
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

## 8. Alur Modul Aplikasi

### Login

- Frame login menampilkan form username, password, dan role.
- Saat tombol login ditekan, `AuthService` memvalidasi data.
- Jika valid, session aktif disimpan di `AppSession`.
- Aplikasi berpindah ke `MainFrame`.

### Dashboard

- `DashboardService` mengambil statistik dari `DashboardDao`.
- Statistik yang ditampilkan: total buku, total anggota, buku dipinjam, dan stok tersedia.

### Data Buku

- Form buku dipakai untuk tambah dan edit.
- Tabel buku dipakai untuk pencarian dan memilih data.
- Simpan memanggil `BookService`, lalu `BookDao`.

### Data Anggota

- Form anggota dipakai untuk tambah dan edit.
- Cetak kartu memakai utilitas print sederhana.

### Peminjaman

- Combo anggota hanya menampilkan anggota aktif.
- Combo buku hanya menampilkan buku dengan stok tersedia.
- Saat simpan, sistem membuat `loan_code` otomatis.

### Pengembalian

- Combo pengembalian menampilkan pinjaman aktif.
- Tombol preview menghitung hari telat dan denda.
- Tombol proses menyimpan return, mengubah status loan, dan menambah stok buku.

### Laporan

- Laporan diambil dari query khusus pada `ReportDao`.
- Hasil ditampilkan dalam tabel dan bisa dicetak.

## 9. Validasi Input

Validasi utama yang sudah diterapkan:

- Kolom wajib tidak boleh kosong.
- Tahun terbit dan stok buku harus valid.
- Jumlah pinjaman harus angka.
- Tanggal input harus sesuai format `yyyy-MM-dd`.
- Tanggal jatuh tempo tidak boleh sebelum tanggal pinjam.
- Transaksi pinjam tidak dapat dilakukan bila stok habis.

Validasi tambahan yang direkomendasikan untuk pengembangan lanjutan:

- Hash password pengguna.
- Validasi format nomor HP.
- Pembatasan jumlah pinjaman per anggota.
- Audit log perubahan data.

## 10. Keamanan dan Risiko Teknis

Status implementasi saat ini:

- Query menggunakan `PreparedStatement`, sehingga lebih aman dari SQL injection dibanding string query biasa.
- Password masih disimpan dalam bentuk plain text. Ini cukup untuk pembelajaran atau prototype, tetapi tidak aman untuk produksi.

Rekomendasi hardening:

- Gunakan hashing password seperti BCrypt.
- Pisahkan user database khusus aplikasi dengan hak minimum.
- Jangan hardcode password database untuk distribusi publik.
- Tambahkan logging aplikasi dan logging error.
- Tambahkan mekanisme backup terjadwal.

## 11. Panduan Pengembangan Lanjutan

Prioritas pengembangan berikutnya yang teknis:

1. Tambahkan unit test untuk service layer.
2. Tambahkan repository atau abstraction untuk memudahkan mocking.
3. Tambahkan export PDF atau Excel untuk laporan.
4. Tambahkan filter tanggal pada laporan.
5. Tambahkan pengelolaan user dari UI admin.
6. Tambahkan dashboard grafik sungguhan.
7. Tambahkan konfigurasi melalui file `properties`.

## 12. Strategi Testing

### Pengujian manual minimum

- Login admin berhasil.
- Login petugas berhasil.
- Login gagal untuk data salah.
- Tambah, edit, hapus buku.
- Tambah, edit, hapus anggota.
- Peminjaman mengurangi stok.
- Peminjaman gagal jika stok 0.
- Pengembalian menambah stok.
- Denda muncul saat telat.
- Laporan tampil dan bisa dicetak.

### Pengujian integrasi sederhana

- Import SQL awal.
- Jalankan aplikasi.
- Login dengan akun default.
- Simpan satu buku dan satu anggota baru.
- Lakukan pinjam dan kembalikan.
- Verifikasi perubahan data di MySQL.

## 13. Backup dan Restore Teknis

### Backup database

Contoh command:

```bash
mysqldump -u root -p library_system > library_system_backup.sql
```

### Restore database

```bash
mysql -u root -p library_system < library_system_backup.sql
```

Praktik yang disarankan:

- Backup harian untuk data transaksi.
- Simpan backup di lokasi berbeda dari komputer operasional utama.
- Lakukan uji restore secara berkala.

## 14. Troubleshooting Teknis

### Error koneksi database

Penyebab umum:

- MySQL belum aktif.
- Nama database salah.
- Username atau password salah.
- Port MySQL berbeda.

Langkah cek:

1. Pastikan MySQL service aktif.
2. Pastikan database `library_system` ada.
3. Periksa isi `DatabaseConfig.java`.
4. Coba koneksi manual menggunakan MySQL client.

### Dependency Maven gagal diunduh

Penyebab umum:

- Internet tidak tersedia.
- Proxy kampus atau kantor memblokir akses.

Langkah cek:

1. Jalankan `mvn -v`.
2. Pastikan koneksi internet aktif.
3. Konfigurasikan proxy Maven bila diperlukan.

### Aplikasi tidak bisa compile di terminal

Penyebab umum:

- JDK belum terpasang.
- `javac` atau `mvn` belum masuk PATH.

Langkah cek:

1. Jalankan `java -version`.
2. Jalankan `javac -version`.
3. Jalankan `mvn -version` bila memakai Maven.

## 15. Catatan Implementasi untuk Production-Like Use

Jika aplikasi dipakai operasional sungguhan di perpustakaan sekolah atau kampus, minimal lakukan hal berikut:

- Aktifkan password MySQL yang kuat.
- Ganti penyimpanan password user aplikasi menjadi hash.
- Siapkan prosedur backup harian.
- Tetapkan admin penanggung jawab data master.
- Gunakan satu komputer server database yang stabil.
- Dokumentasikan perubahan tarif denda dan kebijakan pinjam.