CREATE DATABASE IF NOT EXISTS binwise_db;
USE binwise_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    alamat VARCHAR(200),
    no_telepon VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS laporan (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    jenis_sampah VARCHAR(100) NOT NULL,
    berat_kg DECIMAL(10,2) NOT NULL,
    lokasi VARCHAR(200) NOT NULL,
    keterangan TEXT,
    status ENUM('Menunggu','Diproses','Selesai') DEFAULT 'Menunggu',
    tanggal_laporan TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);
