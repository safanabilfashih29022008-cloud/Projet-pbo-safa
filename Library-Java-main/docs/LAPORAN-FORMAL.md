# LAPORAN FORMAL

## APLIKASI DESKTOP SISTEM PERPUSTAKAAN MENGGUNAKAN JAVA SWING DAN MYSQL

### 1. Halaman Judul

Judul:

`Aplikasi Desktop Sistem Perpustakaan Menggunakan Java Swing dan MySQL`

Disusun untuk memenuhi tugas mata kuliah, laporan proyek, atau bahan penulisan awal tugas akhir/skripsi.

Identitas yang dapat disesuaikan:

- Nama Mahasiswa: ................................
- NIM: ................................
- Program Studi: ................................
- Mata Kuliah: ................................
- Dosen Pengampu: ................................
- Institusi: ................................
- Tahun: 2026

### 2. Lembar Pengesahan

Format yang dapat disesuaikan:

Dokumen ini telah diperiksa dan disetujui sebagai laporan proyek aplikasi desktop Sistem Perpustakaan.

- Pembimbing / Dosen: ................................
- Tanggal Pengesahan: ................................
- Tanda Tangan: ................................

### 3. Kata Pengantar

Puji syukur penulis panjatkan ke hadirat Tuhan Yang Maha Esa karena atas rahmat dan karunia-Nya laporan proyek yang berjudul `Aplikasi Desktop Sistem Perpustakaan Menggunakan Java Swing dan MySQL` dapat diselesaikan dengan baik. Laporan ini disusun sebagai bentuk dokumentasi perancangan, implementasi, dan pengujian aplikasi desktop yang bertujuan membantu pengelolaan administrasi perpustakaan secara lebih terstruktur, cepat, dan akurat.

Penulis menyadari bahwa laporan ini masih dapat dikembangkan lebih lanjut, baik pada aspek teknis maupun penyajian ilmiah. Oleh karena itu, penulis mengharapkan kritik dan saran yang membangun untuk penyempurnaan di masa mendatang.

### 4. Abstrak

Perpustakaan memerlukan sistem informasi yang mampu membantu proses pengelolaan buku, anggota, transaksi peminjaman, pengembalian, dan penyusunan laporan secara efisien. Proses manual yang dilakukan menggunakan pencatatan konvensional berisiko menimbulkan kesalahan pencatatan, keterlambatan pelayanan, dan kesulitan dalam pelaporan. Oleh karena itu, dikembangkan sebuah aplikasi desktop Sistem Perpustakaan berbasis Java Swing dengan database MySQL.

Aplikasi ini menyediakan fitur login admin dan petugas, dashboard statistik, manajemen data buku, manajemen anggota, transaksi peminjaman, transaksi pengembalian, perhitungan denda otomatis, serta laporan perpustakaan. Implementasi dilakukan dengan pendekatan OOP menggunakan pemisahan lapisan model, DAO, service, util, dan UI. Koneksi ke database dilakukan melalui JDBC.

Hasil implementasi menunjukkan bahwa aplikasi mampu mendukung proses operasional perpustakaan secara lebih terstruktur. Sistem juga telah menerapkan validasi input, pembatasan hak akses berdasarkan role, dan otomatisasi stok buku saat proses peminjaman dan pengembalian. Dengan demikian, aplikasi ini dapat dijadikan solusi awal untuk digitalisasi layanan perpustakaan pada skala sekolah, kampus, atau lembaga kecil hingga menengah.

Kata kunci: sistem perpustakaan, Java Swing, MySQL, JDBC, aplikasi desktop, manajemen buku.

### 5. Abstract

Libraries require an information system that can support book management, member administration, borrowing transactions, return processing, and reporting activities efficiently. Manual processes using conventional records often lead to recording errors, slower service, and reporting difficulties. Therefore, a desktop-based Library Management System was developed using Java Swing and MySQL database.

This application provides administrator and staff login, dashboard statistics, book management, member management, borrowing transactions, return transactions, automatic fine calculation, and reporting modules. The implementation uses an object-oriented approach with separated layers for model, DAO, service, utility, and user interface. Database access is handled using JDBC.

The implementation result shows that the application can support library operations in a more structured way. The system also applies input validation, role-based access control, and automatic stock adjustment during borrowing and return processes. Therefore, this application can serve as an initial solution for library service digitization in schools, universities, or small to medium institutions.

Keywords: library system, Java Swing, MySQL, JDBC, desktop application, book management.

### 6. Daftar Isi

Format daftar isi yang dapat dipakai:

1. Halaman Judul
2. Lembar Pengesahan
3. Kata Pengantar
4. Abstrak
5. Abstract
6. Daftar Isi
7. BAB I Pendahuluan
8. BAB II Tinjauan Pustaka
9. BAB III Analisis dan Perancangan Sistem
10. BAB IV Implementasi dan Pengujian
11. BAB V Penutup
12. Daftar Pustaka
13. Lampiran

## BAB I PENDAHULUAN

### 1.1 Latar Belakang

Perkembangan teknologi informasi telah mendorong digitalisasi pada berbagai bidang, termasuk pengelolaan perpustakaan. Pada banyak institusi, pengelolaan data buku, data anggota, peminjaman, dan pengembalian masih dilakukan secara semi-manual. Kondisi tersebut menyebabkan proses pencarian data menjadi lambat, penyusunan laporan memerlukan waktu lebih lama, serta rawan terjadi kesalahan pencatatan.

Untuk mengatasi masalah tersebut, diperlukan sebuah aplikasi yang mampu mengelola proses perpustakaan secara terintegrasi. Aplikasi desktop dipilih karena sesuai untuk operasional lokal pada lingkungan sekolah atau kampus yang membutuhkan antarmuka sederhana, stabil, dan mudah digunakan oleh admin maupun petugas. Oleh sebab itu, dikembangkan aplikasi desktop Sistem Perpustakaan menggunakan Java Swing dan MySQL.

### 1.2 Rumusan Masalah

Rumusan masalah pada proyek ini adalah sebagai berikut:

1. Bagaimana merancang aplikasi desktop perpustakaan yang mudah digunakan oleh admin dan petugas?
2. Bagaimana mengelola data buku, anggota, peminjaman, pengembalian, dan laporan dalam satu sistem terintegrasi?
3. Bagaimana menerapkan validasi input, kontrol stok buku, dan perhitungan denda otomatis pada aplikasi desktop?

### 1.3 Batasan Masalah

Batasan masalah sistem ini adalah:

1. Aplikasi dibangun menggunakan Java Swing.
2. Database menggunakan MySQL.
3. Akses pengguna dibatasi pada role `ADMIN` dan `PETUGAS`.
4. Sistem fokus pada pengelolaan data buku, anggota, peminjaman, pengembalian, dan laporan.
5. Sistem belum mencakup modul reservasi online, notifikasi email, dan sinkronisasi multi-cabang.

### 1.4 Tujuan Penelitian / Pengembangan

Tujuan dari pembuatan aplikasi ini adalah:

1. Membangun aplikasi desktop perpustakaan yang modern, rapi, dan mudah digunakan.
2. Mempermudah proses pengelolaan buku, anggota, dan transaksi perpustakaan.
3. Mengurangi kesalahan pencatatan dengan sistem validasi dan perhitungan otomatis.
4. Menyediakan laporan perpustakaan secara cepat dan akurat.

### 1.5 Manfaat

Manfaat aplikasi ini adalah:

- Mempermudah admin dalam mengelola data master.
- Mempermudah petugas dalam melayani peminjaman dan pengembalian.
- Meningkatkan efisiensi proses pelaporan.
- Menjadi bahan pembelajaran penerapan Java Swing, JDBC, dan MySQL.

## BAB II TINJAUAN PUSTAKA

### 2.1 Sistem Informasi Perpustakaan

Sistem informasi perpustakaan adalah sistem yang dirancang untuk membantu proses pengelolaan koleksi, anggota, sirkulasi peminjaman, pengembalian, dan penyajian laporan secara terkomputerisasi.

### 2.2 Java

Java adalah bahasa pemrograman berorientasi objek yang bersifat multiplatform dan banyak digunakan dalam pengembangan aplikasi enterprise maupun desktop. Pada proyek ini, Java digunakan sebagai bahasa utama aplikasi.

### 2.3 Java Swing

Java Swing adalah pustaka GUI pada Java yang digunakan untuk membangun antarmuka desktop. Swing menyediakan komponen seperti `JFrame`, `JPanel`, `JTable`, `JButton`, `JTextField`, dan lain-lain.

### 2.4 JDBC

JDBC adalah API Java yang digunakan untuk menghubungkan aplikasi Java dengan database relasional. Dalam proyek ini, JDBC digunakan untuk menjalankan query ke MySQL.

### 2.5 MySQL

MySQL merupakan sistem manajemen basis data relasional yang populer, ringan, dan banyak dipakai dalam pengembangan aplikasi. MySQL digunakan sebagai media penyimpanan data buku, anggota, dan transaksi.

### 2.6 Konsep OOP

Pemrograman berorientasi objek diterapkan melalui pemisahan tanggung jawab ke dalam class dan package. Model merepresentasikan data, DAO menangani query database, service memuat aturan bisnis, dan UI menangani interaksi pengguna.

## BAB III ANALISIS DAN PERANCANGAN SISTEM

### 3.1 Analisis Kebutuhan Fungsional

Kebutuhan fungsional utama aplikasi meliputi:

1. Login admin dan petugas.
2. Dashboard statistik perpustakaan.
3. CRUD data buku.
4. CRUD data anggota.
5. Peminjaman buku.
6. Pengembalian buku.
7. Perhitungan denda otomatis.
8. Laporan transaksi dan statistik perpustakaan.

### 3.2 Analisis Kebutuhan Nonfungsional

Kebutuhan nonfungsional meliputi:

1. Antarmuka mudah digunakan.
2. Waktu respon cepat untuk pencarian data.
3. Data tersimpan dalam database terstruktur.
4. Sistem dapat dijalankan pada komputer operasional perpustakaan.

### 3.3 Perancangan Proses

Ringkasan alur proses:

1. Pengguna login ke sistem.
2. Sistem menampilkan dashboard.
3. Admin mengelola data buku dan anggota.
4. Petugas memproses peminjaman dan pengembalian.
5. Sistem mengelola stok serta menghitung denda otomatis.
6. Laporan ditampilkan atau dicetak sesuai kebutuhan.

Diagram formal pendukung tersedia di `docs/DIAGRAMS.md`.

### 3.4 Perancangan Basis Data

Basis data dirancang menggunakan lima tabel utama:

- `users`
- `books`
- `members`
- `loans`
- `returns`

Relasi:

- Satu `user` dapat memproses banyak `loan`.
- Satu `member` dapat memiliki banyak `loan`.
- Satu `book` dapat muncul pada banyak `loan`.
- Satu `loan` dapat memiliki nol atau satu `return`.

### 3.5 Perancangan Antarmuka

Antarmuka dirancang dengan pendekatan modern sederhana:

- Halaman login dengan komposisi dua area.
- Sidebar navigasi di halaman utama.
- Panel modular per fitur.
- Tabel data untuk pencarian dan pemilihan record.
- Form input dengan kontrol validasi dasar.

## BAB IV IMPLEMENTASI DAN PENGUJIAN

### 4.1 Implementasi Sistem

Implementasi aplikasi dilakukan pada struktur package berikut:

- `config`
- `model`
- `dao`
- `service`
- `ui`
- `util`

Bahasa pemrograman: Java 17

Framework GUI: Java Swing

Database: MySQL

Metode akses data: JDBC

### 4.2 Implementasi Modul

#### 4.2.1 Modul Login

Modul login memvalidasi username, password, dan role. Jika data sesuai, sistem membuat sesi aktif dan membuka halaman utama.

#### 4.2.2 Modul Dashboard

Dashboard menampilkan total buku, total anggota, total buku dipinjam, dan total stok tersedia.

#### 4.2.3 Modul Buku

Modul ini mendukung tambah, edit, hapus, dan cari buku.

#### 4.2.4 Modul Anggota

Modul ini mendukung tambah, edit, hapus, cari anggota, dan cetak kartu anggota.

#### 4.2.5 Modul Peminjaman

Modul peminjaman mendukung pemilihan anggota aktif, buku tersedia, tanggal pinjam, tanggal jatuh tempo, jumlah pinjam, dan cetak bukti.

#### 4.2.6 Modul Pengembalian

Modul pengembalian menghitung keterlambatan, menghitung denda otomatis, mengubah status transaksi, dan menambah stok buku kembali.

#### 4.2.7 Modul Laporan

Modul laporan menyediakan laporan peminjaman, pengembalian, denda, buku paling sering dipinjam, dan riwayat transaksi.

### 4.3 Pengujian Sistem

Pengujian yang dilakukan meliputi pengujian fungsional dasar.

Contoh skenario uji:

1. Login dengan akun admin.
2. Login dengan akun petugas.
3. Tambah buku baru.
4. Edit data buku.
5. Hapus data buku.
6. Tambah anggota baru.
7. Proses peminjaman dengan stok tersedia.
8. Uji penolakan pinjaman ketika stok tidak cukup.
9. Proses pengembalian tepat waktu.
10. Proses pengembalian terlambat dan verifikasi denda.
11. Tampilkan dan cetak laporan.

### 4.4 Hasil Pengujian

Secara umum, sistem telah memenuhi kebutuhan utama yang ditentukan. Validasi input berjalan, stok berubah otomatis, laporan dapat ditampilkan, dan akses pengguna telah dibedakan berdasarkan role.

## BAB V PENUTUP

### 5.1 Kesimpulan

Berdasarkan hasil perancangan dan implementasi, aplikasi desktop Sistem Perpustakaan menggunakan Java Swing dan MySQL berhasil dibangun sesuai kebutuhan utama. Sistem mampu mengelola data buku, data anggota, transaksi peminjaman, transaksi pengembalian, dan laporan dalam satu aplikasi terintegrasi. Fitur validasi input, hak akses berdasarkan role, pengurangan serta penambahan stok otomatis, dan perhitungan denda otomatis membantu meningkatkan efisiensi operasional perpustakaan.

### 5.2 Saran

Pengembangan lebih lanjut yang disarankan:

1. Menambahkan enkripsi atau hashing password.
2. Menambahkan modul manajemen user.
3. Menambahkan export laporan ke PDF atau Excel.
4. Menambahkan filter laporan berbasis tanggal.
5. Menambahkan grafik dashboard yang lebih interaktif.

## DAFTAR PUSTAKA

Contoh daftar pustaka yang dapat disesuaikan:

1. Deitel, P., dan Deitel, H. Java How to Program. Pearson.
2. Oracle. Java Documentation. https://docs.oracle.com
3. MySQL Documentation. https://dev.mysql.com/doc/
4. Pressman, R. Software Engineering: A Practitioner's Approach.

## LAMPIRAN

Lampiran yang disarankan:

1. Source code utama.
2. Struktur database MySQL.
3. Diagram ERD dan flowchart.
4. Screenshot antarmuka aplikasi.
5. Hasil pengujian sistem.

## Catatan Penyesuaian Akademik

Dokumen ini disusun dalam format formal agar mudah diubah menjadi laporan tugas proyek, tugas akhir, atau draft skripsi. Anda dapat menambahkan logo kampus, gaya sitasi yang diwajibkan, nomor halaman, daftar gambar, dan daftar tabel sesuai template institusi.