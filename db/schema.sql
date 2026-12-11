-- Skema database aplikasi Blooms.
-- Jalankan dengan: mysql -u root -p < db/schema.sql

CREATE DATABASE IF NOT EXISTS blooms
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE blooms;

CREATE TABLE IF NOT EXISTS tanaman (
    id_tanaman   VARCHAR(10)  NOT NULL,
    nama_tanaman VARCHAR(100) NOT NULL,
    deskripsi    TEXT,
    harga        INT          NOT NULL DEFAULT 0,
    stok         INT          NOT NULL DEFAULT 0,
    PRIMARY KEY (id_tanaman),
    CONSTRAINT chk_tanaman_harga CHECK (harga >= 0),
    CONSTRAINT chk_tanaman_stok CHECK (stok >= 0)
) ENGINE = InnoDB;

CREATE TABLE IF NOT EXISTS ulasan (
    id_ulasan  INT          NOT NULL AUTO_INCREMENT,
    id_tanaman VARCHAR(10)  NOT NULL,
    ulasan     TEXT,
    rating     TINYINT      NOT NULL,
    PRIMARY KEY (id_ulasan),
    KEY idx_ulasan_tanaman (id_tanaman),
    CONSTRAINT fk_ulasan_tanaman
        FOREIGN KEY (id_tanaman) REFERENCES tanaman (id_tanaman)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT chk_ulasan_rating CHECK (rating BETWEEN 1 AND 5)
) ENGINE = InnoDB;
