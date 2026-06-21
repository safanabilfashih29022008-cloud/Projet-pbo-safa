# Presentasi Ringkas Sistem Perpustakaan

## Slide 1 - Judul

`Aplikasi Desktop Sistem Perpustakaan Menggunakan Java Swing dan MySQL`

Isi yang disampaikan:

- Nama penyusun
- Institusi atau kelas
- Tahun penyusunan

## Slide 2 - Latar Belakang

Poin utama:

- Pengelolaan perpustakaan manual rawan kesalahan.
- Pencarian data dan laporan memakan waktu.
- Dibutuhkan sistem desktop yang mudah digunakan admin dan petugas.

Narasi singkat:

Proyek ini dibuat untuk membantu digitalisasi proses perpustakaan agar pengelolaan buku, anggota, dan transaksi menjadi lebih cepat, akurat, dan terstruktur.

## Slide 3 - Tujuan

Poin utama:

- Membangun aplikasi desktop perpustakaan.
- Mengelola buku, anggota, dan transaksi dalam satu sistem.
- Menghitung stok dan denda secara otomatis.
- Menyediakan laporan operasional.

## Slide 4 - Teknologi yang Digunakan

Poin utama:

- Java 17
- Java Swing
- JDBC
- MySQL
- Maven
- NetBeans IDE

Narasi singkat:

Java Swing dipilih untuk antarmuka desktop, JDBC untuk koneksi database, dan MySQL sebagai penyimpanan data utama.

## Slide 5 - Fitur Utama

Poin utama:

- Login admin dan petugas
- Dashboard statistik
- CRUD data buku
- CRUD data anggota
- Peminjaman buku
- Pengembalian buku
- Hitung denda otomatis
- Laporan perpustakaan

## Slide 6 - Struktur Menu

Poin utama:

- Dashboard
- Master Data
- Data Buku
- Data Anggota
- Transaksi
- Peminjaman
- Pengembalian
- Laporan
- Logout

## Slide 7 - Alur Sistem

Poin utama:

1. User login.
2. Sistem menampilkan dashboard.
3. Admin mengelola buku dan anggota.
4. Petugas memproses pinjam dan kembali.
5. Sistem mengubah stok otomatis.
6. Sistem menampilkan laporan.

## Slide 8 - Desain Database

Poin utama:

- `users`
- `books`
- `members`
- `loans`
- `returns`

Narasi singkat:

Database dirancang agar proses login, pengelolaan buku, keanggotaan, transaksi pinjam, dan transaksi kembali dapat saling terhubung dengan baik.

## Slide 9 - Implementasi Antarmuka

Poin utama:

- Login screen modern
- Sidebar navigasi
- Dashboard kartu statistik
- Form dan tabel modular
- Cetak bukti transaksi

Demo yang disarankan saat presentasi:

- Tampilkan login
- Tampilkan dashboard
- Tambah buku atau anggota
- Proses peminjaman
- Proses pengembalian
- Tampilkan laporan

## Slide 10 - Logika Bisnis Penting

Poin utama:

- Hanya anggota aktif yang dapat meminjam.
- Buku tidak bisa dipinjam jika stok habis.
- Stok berkurang saat pinjam.
- Stok bertambah saat kembali.
- Denda dihitung otomatis.

Rumus denda:

`Denda = Hari Terlambat x Tarif Denda`

## Slide 11 - Hasil dan Manfaat

Poin utama:

- Mempercepat pelayanan perpustakaan.
- Mengurangi kesalahan pencatatan manual.
- Mempermudah laporan dan monitoring.
- Menjadi dasar pengembangan sistem yang lebih besar.

## Slide 12 - Kekurangan dan Pengembangan Lanjut

Poin utama:

- Password masih plain text.
- Belum ada export PDF atau Excel.
- Belum ada manajemen user dari UI.
- Belum ada grafik dashboard lanjutan.

Rencana pengembangan:

- Hash password
- Export laporan
- Filter tanggal
- Dashboard grafik
- Modul pengelolaan user

## Slide 13 - Kesimpulan

Narasi singkat:

Aplikasi desktop Sistem Perpustakaan berhasil dibangun menggunakan Java Swing dan MySQL dengan fitur utama yang sesuai kebutuhan operasional dasar perpustakaan. Sistem ini dapat membantu admin dan petugas dalam pengelolaan buku, anggota, transaksi, dan laporan.

## Slide 14 - Penutup

Kalimat penutup yang dapat digunakan:

`Demikian presentasi aplikasi Sistem Perpustakaan. Terima kasih atas perhatian Bapak/Ibu dosen dan rekan-rekan.`

## Catatan Penggunaan Dokumen Ini

Dokumen ini disusun sebagai naskah presentasi ringkas 1 file. Anda dapat langsung menyalin isi per slide ke PowerPoint, Google Slides, Canva, atau PDF presentasi.