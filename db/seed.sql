-- Data contoh untuk pengujian.
-- Jalankan setelah db/schema.sql: mysql -u root -p < db/seed.sql

USE blooms;

INSERT INTO tanaman (id_tanaman, nama_tanaman, deskripsi, harga, stok) VALUES
    ('T001', 'Monstera Deliciosa', 'Tanaman hias daun lebar, cocok untuk dalam ruangan.', 185000, 12),
    ('T002', 'Lidah Mertua', 'Tahan cuaca kering dan mudah dirawat.', 65000, 30),
    ('T003', 'Kaktus Mini', 'Kaktus kecil dalam pot keramik.', 35000, 50);

INSERT INTO ulasan (id_tanaman, ulasan, rating) VALUES
    ('T001', 'Daunnya segar dan pengiriman cepat.', 5),
    ('T002', 'Tanaman sampai dengan selamat.', 4),
    ('T003', 'Lucu, tapi potnya sedikit penyok.', 4);
