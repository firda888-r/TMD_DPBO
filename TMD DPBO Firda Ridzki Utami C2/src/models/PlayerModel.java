package models;

import java.awt.Rectangle;

public class PlayerModel {

    // Identitas dan statistik player
    private String username;       // Nama player
    private int skor;              // Skor yang diperoleh player
    private int peluruMeleset;      // Jumlah peluru player yang meleset
    private int sisaPeluru;         // Sisa peluru yang dimiliki player

    // Posisi player di layar
    private int x;                 // Posisi X player
    private int y;                 // Posisi Y player
    private int speed = 8;         // Kecepatan pergerakan player
    private int nyawa = 6;          // Jumlah nyawa player

    // Statistik tambahan
    private int peluruEnemyMeleset = 0; // Jumlah peluru musuh yang meleset
    private boolean shooting = false;   // Status apakah player sedang menembak

    // Ukuran player (digunakan untuk render dan collision)
    private final int PLAYER_WIDTH = 70;
    private final int PLAYER_HEIGHT = 70;

    // UKURAN LAYAR
    private final int SCREEN_WIDTH;
    private final int SCREEN_HEIGHT;

    // CONSTRUCTOR
    public PlayerModel(String username, int screenWidth, int screenHeight) {
        this.username = username;
        this.skor = 0;
        this.peluruMeleset = 0;

        this.SCREEN_WIDTH = screenWidth;
        this.SCREEN_HEIGHT = screenHeight;

        // posisi awal (tengah bawah)
        this.x = screenWidth / 2 - PLAYER_WIDTH / 2;
        this.y = screenHeight - PLAYER_HEIGHT - 20;
    }

    // PERGERAKAN PLAYER -Tidak keluar layar
    public void moveLeft() {
        x = Math.max(0, x - speed);
    }
    public void moveRight() {
        x = Math.min(SCREEN_WIDTH - PLAYER_WIDTH, x + speed);
    }
    public void moveUp() {
        y = Math.max(0, y - speed);
    }
    public void moveDown() {
        y = Math.min(SCREEN_HEIGHT - PLAYER_HEIGHT, y + speed);
    }

    // MENEMBAK
    // Mengecek apakah player masih bisa menembak
    // Player hanya bisa menembak jika sisa peluru masih ada
    public boolean canShoot() {
        return sisaPeluru > 0;
    }

    // Digunakan saat player menembak
    // Jika peluru masih tersedia, jumlah peluru dikurangi
    // dan status shooting diaktifkan
    public void pakaiPeluru() {
        if (sisaPeluru > 0) {
            sisaPeluru--;     // mengurangi jumlah peluru
            shooting = true;  // menandakan player sedang menembak
        }
    }

    public void stopShooting() {
        shooting = false;
    }

    // PLAYER KENA SERANG
    public void kenaSerang() {
        nyawa--;
    }

    public boolean isDead() {
        return nyawa <= 0;
    }

    // PELURU MUSUH MELESET
    public void peluruEnemyMeleset() {
        peluruEnemyMeleset++;
        sisaPeluru++;
    }

    // UPDATE STATE
    public void tambahSkor(int nilai) {
        skor += nilai;
    }

    public void peluruMeleset() {
        peluruMeleset++;
    }

    // GETTER
    public String getUsername() { return username; }
    public int getSkor() { return skor; }
    public int getSisaPeluru() { return sisaPeluru; }
    public int getPeluruMeleset() { return peluruMeleset; }
    public int getPeluruEnemyMeleset() { return peluruEnemyMeleset; }
    public boolean isShooting() { return shooting; }
    public int getNyawa() { return nyawa; }
    public int getX() { return x; }
    public int getY() { return y; }

    //untuk membuat dan mengembalikan area persegi panjang yang mewakili hitbox player. Area ini digunakan dalam proses pendeteksian tabrakan 
    // dengan musuh maupun peluru di dalam permainan
    public Rectangle getBounds() {
        return new Rectangle(x, y, PLAYER_WIDTH, PLAYER_HEIGHT);
    }

    // SETTER
    public void setSisaPeluru(int sisaPeluru) {
        this.sisaPeluru = sisaPeluru;
    }
}
