-- Create database
CREATE DATABASE IF NOT EXISTS db_game;
USE db_game;

CREATE TABLE IF NOT EXISTS tbenefit (
    username VARCHAR(100) NOT NULL,
    skor INT NOT NULL,
    peluru_meleset INT NOT NULL,
    sisa_peluru INT NOT NULL
);

INSERT INTO tbenefit (username, skor, peluru_meleset, sisa_peluru) VALUES
('yooxxchan', 200, 6, 2);
