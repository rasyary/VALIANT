# VLT Library — Java Swing + PostgreSQL
Project desktop Java Swing dengan pemisahan package `view`, `dao`, `config`, dan `util`.

## Menjalankan
1. Gunakan JDK 25 (LTS) dan NetBeans.
2. Buat database PostgreSQL bernama `vlt_library`.
3. Jalankan `database/schema.sql`.
4. Buka folder project sebagai Maven Project di NetBeans.
5. Sesuaikan `DB_URL`, `DB_USER`, `DB_PASSWORD` pada environment variable bila diperlukan. Default password PostgreSQL adalah `postgres`.
6. Jalankan `id.vlt.library.App`.

Login awal: `admin` / `admin123`.

Catatan: autentikasi contoh ini menyimpan password secara plain text; gunakan hashing password untuk aplikasi produksi. Form transaksi peminjaman/pengembalian masih disediakan pada DAO, tetapi antarmuka transaksi lengkap perlu ditambahkan sesuai kebutuhan skema/ERD final.
