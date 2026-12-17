CREATE TABLE admin (
    id_admin SERIAL PRIMARY KEY,
    nama_admin VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    level VARCHAR(30) NOT NULL
);


CREATE TABLE anggota (
    id_anggota SERIAL PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    alamat TEXT,
    no_telepon VARCHAR(20),
    email VARCHAR(100)
);

CREATE TABLE buku (
    id_buku SERIAL PRIMARY KEY,
    judul_buku VARCHAR(200) NOT NULL,
    penulis VARCHAR(100),
    penerbit VARCHAR(100),
    tahun_terbit SMALLINT,
    stok INT NOT NULL DEFAULT 0
        CHECK (stok >= 0)
);

CREATE TABLE peminjaman (
    id_peminjaman SERIAL PRIMARY KEY,

    id_anggota INT NOT NULL,
    id_admin INT NOT NULL,

    tanggal_pinjam DATE NOT NULL DEFAULT CURRENT_DATE,
    tanggal_jatuh_tempo DATE NOT NULL,

    status_peminjaman VARCHAR(30)
        NOT NULL DEFAULT 'Dipinjam',

    CONSTRAINT fk_peminjaman_anggota
        FOREIGN KEY (id_anggota)
        REFERENCES anggota(id_anggota),

    CONSTRAINT fk_peminjaman_admin
        FOREIGN KEY (id_admin)
        REFERENCES admin(id_admin),

    CONSTRAINT cek_tanggal_pinjam
        CHECK (tanggal_jatuh_tempo >= tanggal_pinjam),

    CONSTRAINT cek_status_peminjaman
        CHECK (status_peminjaman IN ('Dipinjam', 'Selesai'))
);

CREATE TABLE detail_peminjaman (
    id_detail SERIAL PRIMARY KEY,

    id_peminjaman INT NOT NULL,
    id_buku INT NOT NULL,

    jumlah INT NOT NULL DEFAULT 1
        CHECK (jumlah > 0),

    CONSTRAINT fk_detail_peminjaman
        FOREIGN KEY (id_peminjaman)
        REFERENCES peminjaman(id_peminjaman),

    CONSTRAINT fk_detail_buku
        FOREIGN KEY (id_buku)
        REFERENCES buku(id_buku),

    CONSTRAINT unik_buku_per_transaksi
        UNIQUE (id_peminjaman, id_buku)
);

CREATE TABLE pengembalian (
    id_pengembalian SERIAL PRIMARY KEY,

    id_peminjaman INT NOT NULL UNIQUE,
    id_admin INT NOT NULL,

    tanggal_pengembalian DATE NOT NULL
        DEFAULT CURRENT_DATE,

    kondisi_buku VARCHAR(100),
    denda NUMERIC(12,2) NOT NULL DEFAULT 0
        CHECK (denda >= 0),

    CONSTRAINT fk_pengembalian_peminjaman
        FOREIGN KEY (id_peminjaman)
        REFERENCES peminjaman(id_peminjaman),

    CONSTRAINT fk_pengembalian_admin
        FOREIGN KEY (id_admin)
        REFERENCES admin(id_admin)
);

CREATE INDEX idx_peminjaman_anggota
ON peminjaman(id_anggota);

CREATE INDEX idx_peminjaman_admin
ON peminjaman(id_admin);

CREATE INDEX idx_detail_buku
ON detail_peminjaman(id_buku);

CREATE INDEX idx_pengembalian_admin
ON pengembalian(id_admin);
