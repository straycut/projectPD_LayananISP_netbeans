-- Skema database aplikasi layanan ISP Asysyifa.net
-- Import lewat phpMyAdmin: pilih database db_asysyifa_net, lalu Import file ini.

CREATE DATABASE IF NOT EXISTS db_asysyifa_net
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE db_asysyifa_net;

CREATE TABLE IF NOT EXISTS desa (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL UNIQUE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS paket (
    id_paket        INT AUTO_INCREMENT PRIMARY KEY,
    nama_paket      VARCHAR(50) NOT NULL,
    kecepatan_mbps  INT NOT NULL,
    tarif_bulanan   DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS users (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role          ENUM('ADMIN','TEKNISI','PELANGGAN') NOT NULL,
    nama          VARCHAR(100) NOT NULL,
    no_hp         VARCHAR(20) NULL,
    alamat        TEXT NULL,
    desa_id       INT NULL,
    aktif         TINYINT(1) NOT NULL DEFAULT 1,
    created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_users_desa FOREIGN KEY (desa_id) REFERENCES desa (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pelanggan (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id      BIGINT NOT NULL UNIQUE,
    no_langganan VARCHAR(30) NULL UNIQUE,
    paket_id     INT NULL,
    desa_id      INT NULL,
    alamat       TEXT NULL,
    saldo        DECIMAL(12,2) NOT NULL DEFAULT 0,
    status       ENUM('BARU','AKTIF','ISOLIR','NONAKTIF') NOT NULL DEFAULT 'BARU',
    tgl_daftar   DATE NOT NULL,
    CONSTRAINT fk_pelanggan_user  FOREIGN KEY (user_id)  REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pelanggan_paket FOREIGN KEY (paket_id) REFERENCES paket (id_paket)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pelanggan_desa  FOREIGN KEY (desa_id)  REFERENCES desa (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

-- Kolom tambahan untuk data pelanggan (aman bila tabel sudah ada)
ALTER TABLE pelanggan
    ADD COLUMN IF NOT EXISTS saldo DECIMAL(12,2) NOT NULL DEFAULT 0;

CREATE TABLE IF NOT EXISTS pengajuan (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id       BIGINT NOT NULL,
    paket_id      INT NOT NULL,
    desa_id       INT NULL,
    alamat        TEXT NULL,
    status        ENUM('MENUNGGU','DISETUJUI','DITOLAK','TERPASANG') NOT NULL DEFAULT 'MENUNGGU',
    catatan_admin TEXT NULL,
    created_at    TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pengajuan_user  FOREIGN KEY (user_id)  REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pengajuan_paket FOREIGN KEY (paket_id) REFERENCES paket (id_paket)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pengajuan_desa  FOREIGN KEY (desa_id)  REFERENCES desa (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pemasangan (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    pengajuan_id BIGINT NOT NULL,
    teknisi_id   BIGINT NULL,
    jadwal       DATETIME NULL,
    status       ENUM('TERJADWAL','PROSES','SELESAI','GAGAL') NOT NULL DEFAULT 'TERJADWAL',
    catatan      TEXT NULL,
    CONSTRAINT fk_pemasangan_pengajuan FOREIGN KEY (pengajuan_id) REFERENCES pengajuan (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pemasangan_teknisi   FOREIGN KEY (teknisi_id)   REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tagihan (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    pelanggan_id BIGINT NOT NULL,
    periode      CHAR(7) NOT NULL,
    jumlah       DECIMAL(12,2) NOT NULL,
    jatuh_tempo  DATE NOT NULL,
    status       ENUM('BELUM_BAYAR','LUNAS') NOT NULL DEFAULT 'BELUM_BAYAR',
    created_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_tagihan_pelanggan FOREIGN KEY (pelanggan_id) REFERENCES pelanggan (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT uq_tagihan_periode UNIQUE (pelanggan_id, periode)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS pembayaran (
    id                BIGINT AUTO_INCREMENT PRIMARY KEY,
    tagihan_id        BIGINT NOT NULL,
    jumlah            DECIMAL(12,2) NOT NULL,
    metode            ENUM('CASH','TRANSFER','QRIS') NOT NULL DEFAULT 'CASH',
    bukti_path        VARCHAR(255) NULL,
    tanggal           TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    diverifikasi_oleh BIGINT NULL,
    CONSTRAINT fk_pembayaran_tagihan FOREIGN KEY (tagihan_id) REFERENCES tagihan (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_pembayaran_user    FOREIGN KEY (diverifikasi_oleh) REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tiket (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    pelanggan_id BIGINT NOT NULL,
    judul        VARCHAR(150) NOT NULL,
    deskripsi    TEXT NULL,
    status       ENUM('BUKA','DIPROSES','SELESAI','TUTUP') NOT NULL DEFAULT 'BUKA',
    prioritas    ENUM('RENDAH','SEDANG','TINGGI') NOT NULL DEFAULT 'SEDANG',
    teknisi_id   BIGINT NULL,
    created_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at   TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_tiket_pelanggan FOREIGN KEY (pelanggan_id) REFERENCES pelanggan (id)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT fk_tiket_teknisi   FOREIGN KEY (teknisi_id)   REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tiket_komentar (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    tiket_id   BIGINT NOT NULL,
    user_id    BIGINT NOT NULL,
    isi        TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_komentar_tiket FOREIGN KEY (tiket_id) REFERENCES tiket (id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_komentar_user  FOREIGN KEY (user_id)  REFERENCES users (id)
        ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB;

CREATE INDEX IF NOT EXISTS idx_tiket_status    ON tiket (pelanggan_id, status);
CREATE INDEX IF NOT EXISTS idx_tagihan_status  ON tagihan (pelanggan_id, status);

-- Data awal (aman dijalankan berulang)
INSERT IGNORE INTO desa (nama) VALUES ('Desa Sukamaju'), ('Desa Makmur'), ('Desa Harapan');
INSERT INTO paket (nama_paket, kecepatan_mbps, tarif_bulanan)
SELECT 'Paket 10 Mbps', 10, 150000.00 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM paket WHERE nama_paket = 'Paket 10 Mbps');
INSERT INTO paket (nama_paket, kecepatan_mbps, tarif_bulanan)
SELECT 'Paket 20 Mbps', 20, 250000.00 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM paket WHERE nama_paket = 'Paket 20 Mbps');
INSERT INTO paket (nama_paket, kecepatan_mbps, tarif_bulanan)
SELECT 'Paket 50 Mbps', 50, 450000.00 FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM paket WHERE nama_paket = 'Paket 50 Mbps');

-- Akun admin dibuat lewat tools/SeedAdmin.java (kata sandi di-hash).
