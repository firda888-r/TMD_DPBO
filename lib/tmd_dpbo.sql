-- Create database
CREATE DATABASE IF NOT EXISTS tmd_dpbo;
USE tmd_dpbo;

CREATE Table If NOT EXISTS tbenefit (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    skor INT(11) NOT NULL,
    j_peluru INT(11) NOT NULL,
    sisa_peluru INT(11) NOT NULL,
)

INSERT INTO circuit (nama_circuit, location, length_km) VALUES 
('Last road', 'Mexico', 70);
