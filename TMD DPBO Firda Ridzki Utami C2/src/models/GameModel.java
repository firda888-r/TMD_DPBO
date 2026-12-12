package models;
/*Tugas utama GameModel:
 * 1. Menyimpan seluruh data inti game (player, enemy, peluru), Mengatur aturan permainan (collision, skor, damage), Mengubah state game (update kondisi tiap frame)
*/
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameModel {
   // Menyimpan data player (posisi, nyawa, skor, dll)
    private PlayerModel player;

    // Menyimpan semua musuh yang aktif di game
    private List<EnemyModel> enemies;

    // Menyimpan semua peluru (baik dari player maupun enemy)
    private List<BallModel> balls;

    // Digunakan untuk menghasilkan angka acak (spawn enemy)
    private Random rand;

    //UKURAN GAME
    private final int width = 800;
    private final int height = 600;

    //CONSTRUCTOR
    public GameModel(String username) {
        // Membuat player dengan username dan batas area game
        player = new PlayerModel(username, width, height);
        //menggunakan copyonwrite agar mudah diakses (remove dan add saat game sedang berjalan)
        enemies = new CopyOnWriteArrayList<>();
        balls = new CopyOnWriteArrayList<>();
        //Inisialisasi Random untuk menghasilkan enemy dan ball yang keuluar dan bergerak secara random 
        rand = new Random();
    }

    //GETTER
    public PlayerModel getPlayer() {
        return player;
    }
    public List<EnemyModel> getEnemies() {
        return enemies;
    }
    public List<BallModel> getBalls() {
        return balls;
    }

    // Method ini berfungsi untuk membuat 1 enemy baru
    // Enemy akan muncul di posisi acak (bagian atas layar)
    // dan dipastikan TIDAK bertabrakan dengan enemy lain
    public void spawnEnemy() {
        int x, y;
        boolean bentrok;
         do {
            bentrok = false;    // anggap awalnya tidak bentrok

            // Menentukan posisi X secara acak
            // width - 60 digunakan agar enemy tidak keluar layar
            x = rand.nextInt(width - 60);
            y = 50;

            EnemyModel calon = new EnemyModel(x, y, 0);

            // Mengecek apakah calon enemy bertabrakan
            // dengan enemy lain yang sudah ada
            for (EnemyModel e : enemies) {
                if (calon.getBounds().intersects(e.getBounds())) {
                    bentrok = true; // jika bentrok, ulangi pencarian posisi
                }
            }
        } while (bentrok);

        enemies.add(new EnemyModel(x, y, 0));
    }

    /*menambahkan peluru baru ke dalam permainan. Peluru dibuat berdasarkan posisi awal, arah pergerakan, kecepatan, serta penanda apakah 
    peluru tersebut berasal dari player atau musuh, lalu disimpan ke dalam list balls agar dapat diproses pada game loop. */
    public void addBall(double x, double y, double vx, double vy, int speed, boolean fromEnemy) {
        balls.add(new BallModel(x, y, vx, vy, speed, fromEnemy));
    }

    public void updateGameState() {
        //PLAYER TEMBAK ENEMY
        //untuk mengecek kondisi peluru yang ditembakkan oleh player, 
        // lalu memastikan bahwa peluru tersebut bukan berasal dari musuh.
        for (BallModel b : balls) {
            if (!b.isFromEnemy()) {
                for (EnemyModel e : enemies) {
                    if (b.getBounds().intersects(e.getBounds())) {

                        e.setActive(false); // hentikan enemy (timer)
                        b.stop();  //musuh akan dihentikan, peluru juga dihentikan, dan keduanya dihapus dari permainan. Selanjutnya skor player akan bertambah, 

                        enemies.remove(e);
                        balls.remove(b);

                        player.tambahSkor(2);  //lalu sistem akan memunculkan satu musuh baru untuk menjaga jumlah musuh di dalam game.
                        spawnEnemy();
                        return;
                    }
                }
            }
        }
        // ENEMY TEMBAK PLAYER
        //mengecek apakah peluru yang ditembakkan oleh musuh mengenai player, lalu memastikan bahwa peluru tersebut berasal dari enemy
        //Jika peluru tersebut bertabrakan dengan player, maka peluru akan dihentikan dan dihapus dari permainan.
        for (BallModel b : balls) {
            if (b.isFromEnemy()) {
                if (b.getBounds().intersects(player.getBounds())) {

                    b.stop(); // hentikan bola
                    balls.remove(b);

                    player.kenaSerang();
                    return;
                }
            }
        }

        // BOLA KELUAR LAYAR
        for (BallModel b : balls) {
            boolean keluarLayar =
            //atas jarak Bola muncul benar-benar sudah jauh dari layar
                    b.getX() < -50 || b.getX() > width + 50 || 
                    b.getY() < -50 || b.getY() > height + 50;

            if (keluarLayar) {
                if (b.isFromEnemy()) {
                    player.peluruEnemyMeleset();
                }

                b.stop(); // WAJIB
                balls.remove(b);
                return;
            }
        }
    }
}
