package ViewModel;

import models.*;
import views.GameView;
import views.MenuView;

import javax.swing.*;
import java.awt.event.*;
import java.util.Random;

/*pengontrol utama permainan yang menjalankan game loop, mengatur input dari pemain
serta menghubungkan logika game dengan tampilan. Kelas 
ini juga mengatur waktu tembakan musuh menggunakan sistem delay agar permainan
berjalan seimbang dan tidak terlalu cepat. */

public class GameViewModel implements Runnable {

    // Mengatur tampilan game (render / repaint)
    private GameView view;
    // Digunakan untuk akses database (misalnya skor)
    private DB db;
    // Menyimpan logika dan state utama game
    private GameModel gameModel;
    // Referensi langsung ke player
    private PlayerModel player;

    private boolean running = true; //penanda game masih jalan = true
    private Thread gameThread; //untuk game loop

    private Random rand = new Random();

    // INPUT STATE
    // Menyimpan kondisi tombol yang sedang ditekan
    // true = tombol ditekan, false = tidak ditekan
    private boolean left, right, up, down;

    // ENEMY SHOOT TIMER
   // Menyimpan waktu terakhir enemy menembak
    private long lastEnemyShootTime = 0;

    // Jeda waktu tembakan enemy (dalam milidetik)
    // Enemy hanya bisa menembak setiap 1,5 detik
    private final int ENEMY_SHOOT_DELAY = 1500;

    public GameViewModel(GameView view, String username) {
        this.view = view;  //menyimpan ke view

        /*menyiapkan kondisi awal permainan dengan menghubungkan tampilan, membuat koneksi database, serta membangun model game dan player
        constructor ini memuat data sisa peluru terakhir player dari database agar progres permainan dapat dilanjutkan*/
        try {
            db = new DB();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
            view, "Koneksi database gagal!", "Database Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //GameModel dibuat sebagai pusat logika game, Player diambil dari GameModel agar mudah diakses, 
        //Username digunakan untuk menghubungkan data player dengan database//
        gameModel = new GameModel(username);
        player = gameModel.getPlayer();

        //LOAD SISA PELURU TERAKHIR
      // Load sisa peluru terakhir jika ada
        try {
            String q = String.format(
                "SELECT sisa_peluru FROM tbenefit WHERE username = '%s'", username
            );

            db.createQuery(q);
            var rs = db.getResult();

            if (rs != null && rs.next()) {
                player.setSisaPeluru(rs.getInt("sisa_peluru"));
            }
            // kalau tidak ada data maka BIARKAN default (0)
        } catch (Exception e) {
            e.printStackTrace();
            // error database maka BIARKAN default (0)
        }


        // SPAWN AWAL
        for (int i = 0; i < 5; i++) {
            gameModel.spawnEnemy();
        }

        view.setModel(gameModel);

        initInput();
        startThread();
    }

    // GAME LOOP
    private void startThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (running) {
            updateGame();
            view.refresh();

            try {
                Thread.sleep(16); //
            } catch (InterruptedException ignored) {}
        }
    }

    private void updateGame() {
        // PLAYER MOVE
        if (left)  player.moveLeft();
        if (right) player.moveRight();
        if (up)    player.moveUp();
        if (down)  player.moveDown();

        // UPDATE LOGIC GAME
        gameModel.updateGameState();

        // RESPAWN ENEMY
        if (gameModel.getEnemies().isEmpty()) {
            for (int i = 0; i < 5; i++) {
                gameModel.spawnEnemy();
            }
            lastEnemyShootTime = System.currentTimeMillis();
            return; // STOP agar tidak nembak di frame ini
        }

        // ENEMY SHOOT (COOLDOWN BENAR)
        long now = System.currentTimeMillis();
        if (now - lastEnemyShootTime >= ENEMY_SHOOT_DELAY) {
            enemyShoot();
            lastEnemyShootTime = now; //
        }

        if (player.isDead()) {
            gameOver();
        }
    }

    // INPUT
    private void initInput() {
        view.setFocusable(true);
        view.requestFocusInWindow();

        view.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT  -> left  = true;
                    case KeyEvent.VK_RIGHT -> right = true;
                    case KeyEvent.VK_UP    -> up    = true;
                    case KeyEvent.VK_DOWN  -> down  = true;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT  -> left  = false;
                    case KeyEvent.VK_RIGHT -> right = false;
                    case KeyEvent.VK_UP    -> up    = false;
                    case KeyEvent.VK_DOWN  -> down  = false;
                }
            }
        });
        view.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                shoot(e.getX(), e.getY());
            }
        });
    }

    // PLAYER SHOOT
    private void shoot(int targetX, int targetY) {
        if (player.getSisaPeluru() <= 0) return;

        player.pakaiPeluru();

        int startX = player.getX() + 35; //titik awal peluru (munculnya)
        int startY = player.getY();

        int dx = targetX - startX;
        int dy = targetY - startY;  //hitung selisis arah tembak peluru -> mouse

        double len = Math.sqrt(dx * dx + dy * dy);
        if (len == 0) return;

        gameModel.addBall(startX, startY, dx / len, dy / len, 8, false);
    }

    // ENEMY SHOOT
    private void enemyShoot() {
        if (!running) return;

        var enemies = gameModel.getEnemies();
        if (enemies.isEmpty()) return;

        EnemyModel enemy = enemies.get(rand.nextInt(enemies.size()));

        int startX = enemy.getX() + 30;
        int startY = enemy.getY() + 40;

        int targetX = player.getX() + 35;
        int targetY = player.getY() + 35;

        int dx = targetX - startX;
        int dy = targetY - startY;

        double len = Math.sqrt(dx * dx + dy * dy);
        if (len == 0) return;

        gameModel.addBall(startX, startY, dx / len, dy / len, 4, true);
    }

    //PAUSE GAME
    public void pauseToMenu() {
        saveScore(); //MENYIMPAN SKORE saat pause game
        running = false;      // stop game loop
        view.stopMusic();     // stop musik
        view.dispose();       // tutup game window
        new MenuView();       // balik ke menu
    }

    // GAME OVER, Method ini dipanggil ketika kondisi game berakhir
    private void gameOver() {
        // Menghentikan game loop agar game tidak terus berjalan
        running = false;
        // Menyimpan hasil permainan (skor, peluru) ke database
        saveScore();
        // Menampilkan layar Game Over beserta skor terakhir pemain
        view.showGameOver(player.getSkor());
    }

    /*menyimpan progres pemain ke database. Sistem terlebih dahulu mengecek apakah username pemain sudah ada di tabel tbenefit. 
    Jika data pemain sudah ada, maka data seperti skor dan jumlah peluru meleset akan ditambahkan ke data sebelumnya, sedangkan 
    sisa peluru diperbarui sesuai kondisi terakhir. Jika data pemain belum ada, maka sistem akan membuat data baru menggunakan 
    perintah INSERT. */
    private void saveScore() {
        try {
            String check = String.format("SELECT username FROM tbenefit WHERE username = '%s'", player.getUsername());

            db.createQuery(check);
            var rs = db.getResult();

            String q;

            if (rs != null && rs.next()) {
                q = String.format("UPDATE tbenefit SET " + "skor = skor + %d, " + "peluru_meleset = peluru_meleset + %d, " + "sisa_peluru = %d " + "WHERE username = '%s'",
                player.getSkor(), player.getPeluruMeleset(), player.getSisaPeluru(), player.getUsername());
            } else {
                q = String.format("INSERT INTO tbenefit VALUES ('%s', %d, %d, %d)",
                player.getUsername(), player.getSkor(), player.getPeluruMeleset(), player.getSisaPeluru());
            }
            db.executeUpdate(q);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
