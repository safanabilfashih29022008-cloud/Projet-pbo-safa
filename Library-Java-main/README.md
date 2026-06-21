# Sistem Perpustakaan Desktop Java Swing

Project ini adalah aplikasi desktop Sistem Perpustakaan berbasis Java Swing, JDBC, dan MySQL yang bisa dibuka langsung di NetBeans sebagai project Maven.

## Dokumentasi Lengkap

- Dokumentasi teknis: [docs/TECHNICAL.md](docs/TECHNICAL.md)
- Dokumentasi operasional: [docs/OPERATIONAL.md](docs/OPERATIONAL.md)
- Diagram sistem: [docs/DIAGRAMS.md](docs/DIAGRAMS.md)
- Laporan formal tugas/skripsi: [docs/LAPORAN-FORMAL.md](docs/LAPORAN-FORMAL.md)
- Panduan instalasi NetBeans dan MySQL: [docs/INSTALLATION-GUIDE.md](docs/INSTALLATION-GUIDE.md)
- Dokumen presentasi ringkas: [docs/PRESENTASI-RINGKAS.md](docs/PRESENTASI-RINGKAS.md)

## Fitur Utama

- Login admin dan petugas dengan hak akses berbeda.
- Dashboard statistik buku, anggota, stok, dan transaksi.
- CRUD data buku dan anggota.
- Transaksi peminjaman dan pengembalian otomatis mengubah stok.
- Perhitungan denda keterlambatan otomatis.
- Laporan peminjaman, pengembalian, denda, buku terlaris, dan riwayat transaksi.
- Desain GUI modern dengan sidebar, kartu statistik, dan tabel modular.

## Teknologi

- Java 17
- Java Swing
- JDBC
- MySQL
- Maven

## Struktur Folder Project

```text
Library-Java/
|-- pom.xml
|-- README.md
|-- database/
|   `-- library_system.sql
`-- src/
    `-- main/
        `-- java/
            `-- com/library/
                |-- Main.java
                |-- config/
                |-- dao/
                |-- model/
                |-- service/
                |-- ui/
                `-- util/
```

## ERD Sederhana

```text
users (1) ----------------------- (N) loans
members (1) --------------------- (N) loans
books (1) ----------------------- (N) loans
loans (1) ----------------------- (0..1) returns
books (1) ----------------------- (N) loan_items [disederhanakan menjadi qty pada loans]
```

Relasi utama:

- `users` menyimpan akun admin dan petugas.
- `books` menyimpan stok dan metadata buku.
- `members` menyimpan data anggota aktif/nonaktif.
- `loans` menyimpan transaksi peminjaman buku.
- `returns` menyimpan transaksi pengembalian dan denda.

## Flowchart Sistem

```text
Mulai
  |
  v
Login
  |
  +-- gagal -> tampilkan pesan -> Login
  |
  +-- berhasil -> Dashboard
                     |
                     +-- Kelola Buku <-> simpan/update/hapus/cari
                     |
                     +-- Kelola Anggota <-> simpan/update/hapus/cari/cetak kartu
                     |
                     +-- Peminjaman -> cek anggota aktif -> cek stok
                     |                  |
                     |                  +-- stok habis -> tolak transaksi
                     |                  +-- stok ada -> simpan loan -> kurangi stok -> cetak bukti
                     |
                     +-- Pengembalian -> hitung telat -> hitung denda -> simpan return -> tambah stok
                     |
                     +-- Laporan -> tampilkan/cetak data
                     |
                     +-- Logout -> kembali ke Login
```

Dokumentasi diagram yang lebih rapi tersedia pada [docs/DIAGRAMS.md](docs/DIAGRAMS.md).

## Alur Sistem

1. Pengguna login menggunakan username, password, dan role yang telah terdaftar di tabel `users`.
2. Dashboard menampilkan ringkasan operasional perpustakaan.
3. Admin dapat mengelola seluruh menu, petugas fokus pada transaksi dan laporan.
4. Peminjaman otomatis menolak transaksi jika stok buku habis atau anggota nonaktif.
5. Pengembalian menghitung denda dengan rumus `denda = hari terlambat x tarif denda`.
6. Laporan menampilkan data historis yang siap dicetak.

## Konsep OOP yang Dipakai

- `model` untuk representasi entitas seperti `Book`, `Member`, `Loan`, dan `ReturnTransaction`.
- `dao` untuk akses database JDBC dan query MySQL.
- `service` untuk aturan bisnis seperti login, validasi, pengurangan stok, dan hitung denda.
- `ui` untuk tampilan Swing modular per menu.
- `util` untuk helper sesi, tanggal, validasi, tema UI, tabel, dialog, dan print.

## Menjalankan Project

1. Import file SQL pada folder `database/` ke MySQL.
2. Sesuaikan konfigurasi database di [src/main/java/com/library/config/DatabaseConfig.java](src/main/java/com/library/config/DatabaseConfig.java).
3. Jalankan:

```bash
mvn compile
mvn exec:java
```

## Akun Default

- Admin: `admin / admin123`
- Petugas: `petugas / petugas123`

## Catatan Tambahan

- Untuk implementasi di komputer perpustakaan, baca panduan instalasi, konfigurasi, backup, dan troubleshooting pada [docs/TECHNICAL.md](docs/TECHNICAL.md).
- Untuk SOP penggunaan harian admin dan petugas, baca panduan operasional pada [docs/OPERATIONAL.md](docs/OPERATIONAL.md).
