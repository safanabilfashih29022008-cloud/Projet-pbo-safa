# Diagram Sistem Perpustakaan

## ERD Sederhana

```mermaid
erDiagram
    USERS ||--o{ LOANS : memproses
    MEMBERS ||--o{ LOANS : melakukan
    BOOKS ||--o{ LOANS : dipinjam
    LOANS ||--o| RETURNS : dikembalikan

    USERS {
        int id PK
        string full_name
        string username
        string password
        string role
    }

    BOOKS {
        int id PK
        string book_code
        string title
        string author
        string publisher
        int publish_year
        string category
        string rack_location
        int stock
        string status
    }

    MEMBERS {
        int id PK
        string member_code
        string name
        string address
        string phone
        date register_date
        string status
    }

    LOANS {
        int id PK
        string loan_code
        int member_id FK
        int book_id FK
        int user_id FK
        date loan_date
        date due_date
        int quantity
        string status
    }

    RETURNS {
        int id PK
        string return_code
        int loan_id FK
        date return_date
        int late_days
        decimal fine_per_day
        decimal total_fine
        string notes
    }
```

## Flowchart Sistem

```mermaid
flowchart TD
    A[Mulai] --> B[Login]
    B --> C{Username, Password, Role Valid?}
    C -- Tidak --> D[Tampilkan pesan gagal]
    D --> B
    C -- Ya --> E[Dashboard]
    E --> F[Kelola Buku]
    E --> G[Kelola Anggota]
    E --> H[Transaksi Peminjaman]
    E --> I[Transaksi Pengembalian]
    E --> J[Laporan]
    E --> K[Logout]

    H --> L{Stok tersedia?}
    L -- Tidak --> M[Tolak transaksi]
    L -- Ya --> N[Simpan peminjaman]
    N --> O[Kurangi stok]
    O --> P[Cetak bukti]

    I --> Q[Input tanggal kembali]
    Q --> R[Hitung hari terlambat]
    R --> S[Hitung denda = hari telat x tarif]
    S --> T[Simpan pengembalian]
    T --> U[Tambah stok buku]
    U --> V[Cetak bukti]

    J --> W[Filter jenis laporan]
    W --> X[Tampilkan data]
    X --> Y[Cetak laporan]
```

## Struktur Modul

```text
com.library
|-- Main.java
|-- config
|   |-- DatabaseConfig.java
|   `-- DatabaseConnection.java
|-- model
|-- dao
|-- service
|-- ui
|   |-- LoginFrame.java
|   |-- MainFrame.java
|   |-- component
|   `-- panel
`-- util
```

## Alur Hak Akses

- `ADMIN`: akses penuh ke dashboard, data buku, data anggota, transaksi, laporan, dan penghapusan data.
- `PETUGAS`: akses login, dashboard, pencarian data, transaksi, cetak bukti, dan laporan. Aksi CRUD master data dinonaktifkan pada form.