package models;
/********************************
 * File name  : BallModel.java
 * Programmer : Firda Ridzki Utami
 * Date       : 08-12-2025
 ********************************/

//class ballmodel digunakan sebagai penyimpanan data dari bolaa posisi dan pergerakan bola dan mendeteksi tabrakan bola dalam game menggunakan rectangle
import java.awt.Rectangle;
import java.util.Timer;
import java.util.TimerTask;

public class BallModel {

    private double x, y;
    private double vx, vy;
    private int speed;
    private boolean fromEnemy; //boolean (true or false)

    private Timer timer; // TIMER untuk gerakan bola
    
    //CONSTRUCTOR
    //inisialisasi seluruh atribut
    public BallModel(double x, double y, double vx, double vy, int speed, boolean fromEnemy) {
        this.x = x; //posisi awal
        this.y = y;
        this.vx = vx; //posisi gerak
        this.vy = vy;
        this.speed = speed;
        this.fromEnemy = fromEnemy;
        startMove(); // mulai gerak otomatis
    }

    // GERAK BOLA MENGGUNAKAN TIMER
    private void startMove() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                x += vx * speed;
                y += vy * speed;
            }
        }, 0, 16); // ±60 FPS
    }

    // DIGUNAKAN UNTUK MENGHENTIKAN BOLA (SAAT TABRAKAN / KELUAR LAYAR)
    public void stop() {
        if (timer != null) {
            timer.cancel();
        }
    }

    //from enemy or not, sehingga logika tabrakan bisa dibedakan
    //mengecek asal bola
    public boolean isFromEnemy() {
        return fromEnemy;
    }

    //GETTER
    public int getX() {
        return (int) x;
    }
    public int getY() {
        return (int) y;
    }
    public int getSpeed() {
        return speed;
    }

    public Rectangle getBounds() {
        return new Rectangle((int) x, (int) y, 20, 20);
    }
}
