# Dokumentasi Operasional Sistem Perpustakaan

## 1. Tujuan Dokumen

Dokumen ini menjelaskan cara penggunaan aplikasi dalam operasional harian perpustakaan oleh admin dan petugas, termasuk SOP dasar, pembagian tugas, pencatatan transaksi, backup, dan penanganan masalah umum.

## 2. Peran Pengguna

### Admin

Tanggung jawab utama:

- Mengelola data buku.
- Mengelola data anggota.
- Memantau dashboard dan laporan.
- Mengawasi konsistensi data transaksi.
- Menentukan kebijakan denda dan operasional.

### Petugas

Tanggung jawab utama:

- Login ke aplikasi sesuai role petugas.
- Melayani peminjaman buku.
- Melayani pengembalian buku.
- Mencetak bukti transaksi.
- Menampilkan laporan operasional bila diperlukan.

## 3. SOP Sebelum Operasional Harian

Sebelum perpustakaan dibuka:

1. Pastikan komputer dan printer menyala.
2. Pastikan koneksi ke database MySQL aktif.
3. Jalankan aplikasi.
4. Login sesuai akun masing-masing.
5. Cek dashboard untuk memastikan data tampil normal.

Checklist harian pembukaan:

- Aplikasi dapat dibuka.
- Login berhasil.
- Menu dashboard tampil.
- Data buku dan anggota dapat dimuat.
- Printer siap bila diperlukan untuk cetak bukti.

## 4. SOP Login

Langkah penggunaan:

1. Buka aplikasi.
2. Masukkan username.
3. Masukkan password.
4. Pilih role sesuai akun.
5. Tekan tombol login.

Ketentuan:

- Jangan berbagi akun admin kepada petugas.
- Gunakan role sesuai kewenangan.
- Jika login gagal, periksa kembali username, password, dan role.

## 5. SOP Pengelolaan Data Buku

Menu: `Master Data > Data Buku`

### Tambah buku

1. Buka menu Data Buku.
2. Isi kode buku.
3. Isi judul, penulis, penerbit, tahun terbit, kategori, rak, dan stok.
4. Simpan data.

### Edit buku

1. Cari buku dari tabel.
2. Pilih salah satu baris.
3. Ubah data yang diperlukan.
4. Simpan kembali.

### Hapus buku

1. Pilih buku dari tabel.
2. Klik hapus.
3. Konfirmasi penghapusan.

Aturan operasional:

- Gunakan kode buku yang konsisten.
- Pastikan stok fisik sesuai data sistem.
- Jangan hapus buku yang masih terkait transaksi aktif tanpa verifikasi data.

## 6. SOP Pengelolaan Anggota

Menu: `Master Data > Data Anggota`

### Tambah anggota

1. Isi kode anggota.
2. Isi nama, alamat, nomor HP, tanggal daftar, dan status.
3. Simpan data.

### Edit anggota

1. Cari anggota.
2. Pilih data pada tabel.
3. Lakukan perubahan.
4. Simpan.

### Hapus anggota

1. Pilih anggota.
2. Klik hapus.
3. Konfirmasi.

### Cetak kartu anggota

1. Pilih data anggota.
2. Klik `Cetak Kartu`.
3. Pastikan printer aktif.

Aturan operasional:

- Hanya anggota aktif yang boleh dilayani untuk peminjaman.
- Jika keanggotaan sudah tidak berlaku, ubah status menjadi `NONAKTIF`.

## 7. SOP Peminjaman Buku

Menu: `Transaksi > Peminjaman`

Langkah:

1. Pilih anggota aktif.
2. Pilih buku yang tersedia.
3. Isi tanggal pinjam.
4. Isi batas pengembalian.
5. Isi jumlah pinjam.
6. Klik `Simpan Transaksi`.
7. Klik `Cetak Bukti` bila diperlukan.

Pemeriksaan petugas sebelum menyimpan:

- Anggota yang dipilih benar.
- Buku yang dipilih benar.
- Jumlah pinjam masuk akal.
- Batas pengembalian sesuai kebijakan perpustakaan.

Aturan sistem:

- Sistem otomatis mengurangi stok.
- Sistem menolak transaksi jika stok tidak mencukupi.

## 8. SOP Pengembalian Buku

Menu: `Transaksi > Pengembalian`

Langkah:

1. Pilih transaksi pinjam aktif.
2. Isi tanggal pengembalian.
3. Klik `Preview Denda`.
4. Periksa hari terlambat dan nilai denda.
5. Isi catatan bila perlu.
6. Klik `Proses Pengembalian`.
7. Klik `Cetak Bukti` bila diperlukan.

Aturan sistem:

- Sistem menghitung keterlambatan otomatis.
- Sistem menghitung denda otomatis.
- Sistem menambah stok buku kembali.

Rumus denda:

`Denda = Hari Terlambat x Tarif Denda`

## 9. SOP Laporan

Menu: `Laporan`

Jenis laporan yang tersedia:

- Laporan peminjaman
- Laporan pengembalian
- Laporan denda
- Buku paling sering dipinjam
- Riwayat transaksi

Langkah penggunaan:

1. Buka menu laporan.
2. Pilih jenis laporan.
3. Klik `Tampilkan`.
4. Periksa data.
5. Klik `Cetak Laporan` bila perlu.

Kegunaan operasional:

- Monitoring aktivitas harian.
- Rekap bulanan perpustakaan.
- Evaluasi koleksi buku populer.
- Audit transaksi dan denda.

## 10. SOP Logout dan Penutupan Harian

Sebelum tutup operasional:

1. Pastikan semua transaksi hari itu sudah dicatat.
2. Cetak atau simpan laporan bila diperlukan.
3. Logout dari aplikasi.
4. Tutup aplikasi dengan benar.
5. Lakukan backup database jika ini jadwal backup.

Checklist penutupan harian:

- Tidak ada transaksi tertunda.
- Bukti transaksi penting sudah dicetak bila dibutuhkan.
- Laporan harian sudah diperiksa.
- Data sudah dibackup sesuai jadwal.

## 11. Kebijakan Data yang Disarankan

### Buku

- Gunakan format kode buku yang seragam, misalnya `BK001`, `BK002`, dan seterusnya.
- Perubahan stok manual hanya dilakukan bila ada audit fisik atau koreksi data.

### Anggota

- Gunakan format kode anggota yang seragam, misalnya `AG001`, `AG002`, dan seterusnya.
- Perbarui alamat atau nomor HP jika ada perubahan.

### Transaksi

- Satu transaksi harus diverifikasi sebelum disimpan.
- Pengembalian harus dicatat di hari buku diterima kembali.

## 12. Penanganan Masalah Operasional

### Kasus: petugas tidak bisa login

Tindakan:

1. Periksa apakah role yang dipilih sudah benar.
2. Coba ulang username dan password.
3. Jika masih gagal, admin memeriksa data akun pada database.

### Kasus: buku tidak muncul saat peminjaman

Kemungkinan penyebab:

- Stok habis.
- Data buku belum tersimpan.

Tindakan:

1. Cek menu Data Buku.
2. Pastikan stok lebih dari 0.
3. Refresh data pada form peminjaman.

### Kasus: anggota tidak muncul saat peminjaman

Kemungkinan penyebab:

- Status anggota `NONAKTIF`.

Tindakan:

1. Cek menu Data Anggota.
2. Pastikan status `AKTIF`.
3. Refresh data pada form peminjaman.

### Kasus: printer tidak mencetak bukti

Tindakan:

1. Periksa printer menyala.
2. Periksa koneksi printer ke komputer.
3. Coba cetak dokumen lain dari Windows.
4. Ulangi proses cetak dari aplikasi.

### Kasus: data tidak tampil

Tindakan:

1. Cek koneksi MySQL.
2. Tutup dan buka kembali aplikasi.
3. Hubungi admin teknis jika error berulang.

## 13. Jadwal Operasional yang Disarankan

### Harian

- Cek aplikasi saat buka layanan.
- Verifikasi transaksi sebelum tutup.
- Backup jika volume transaksi tinggi.

### Mingguan

- Audit sampel stok buku.
- Evaluasi anggota nonaktif.
- Cek laporan denda dan keterlambatan.

### Bulanan

- Rekap buku paling sering dipinjam.
- Evaluasi kebijakan denda.
- Uji restore dari file backup.

## 14. Backup Operasional

Rekomendasi minimum:

- Backup database setiap hari setelah jam operasional.
- Simpan satu salinan backup di media eksternal atau cloud internal.
- Beri nama file backup berdasarkan tanggal.

Contoh penamaan file backup:

- `library_system_2026-05-23.sql`

## 15. Tanggung Jawab Tim

Pembagian yang disarankan:

- Admin aplikasi: mengelola master data dan supervisi laporan.
- Petugas sirkulasi: menangani pinjam dan kembali.
- Operator teknis atau IT: backup, restore, dan perbaikan koneksi sistem.

## 16. Formulir Pemeriksaan Harian

Template singkat yang bisa dipakai:

```text
Tanggal:
Petugas Jaga:

[ ] Aplikasi berjalan normal
[ ] Login berhasil
[ ] Dashboard tampil normal
[ ] Printer siap
[ ] Transaksi peminjaman berjalan
[ ] Transaksi pengembalian berjalan
[ ] Backup dilakukan

Catatan:
```

## 17. Standar Layanan yang Disarankan

- Setiap transaksi dicatat langsung pada saat layanan berlangsung.
- Bukti transaksi diberikan saat diminta atau sesuai kebijakan perpustakaan.
- Koreksi data dilakukan oleh admin atau petugas yang berwenang.
- Semua pengguna wajib logout setelah selesai memakai aplikasi.