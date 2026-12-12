package models;
/********************************
 * File name  : EnemyModel.java
 * Programmer : Firda Ridzki Utami
 * Date       : 13-12-2025
 ********************************/

import java.awt.Rectangle;
import java.util.Timer;
import java.util.TimerTask;

public class EnemyModel {

    private int x;
    private int y;
    private int speed;
    private boolean active;

    private Timer timer; // TIMER untuk animasi enemy

    public EnemyModel(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed; 
        this.active = true; //penanda apakah musuh masih aktif di dalam permainan atau sudah dikalahkan.
        startMove(); // mulai gerak otomatis
    }

    // GERAK ENEMY MENGGUNAKAN TIMER
    private void startMove() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (active) {
                    y += speed; // enemy bergerak ke bawah
                } else {
                    timer.cancel(); // hentikan timer jika enemy mati
                }
            }
        }, 0, 16); // jalan tiap ±16 ms (~60 FPS)
    }

    // GETTER
    public int getX() { return x; }
    public int getY() { return y; }
    public int getSpeed() { return speed; }
    public boolean isActive() { return active; }

    // SETTER
    public void setActive(boolean active) {
        this.active = active;
        if (!active && timer != null) {
            timer.cancel(); // hentikan timer saat enemy mati
        }
    }

    // AREA TABRAKAN
    public Rectangle getBounds() {
        return new Rectangle(x, y, 60, 60);
    }
}
