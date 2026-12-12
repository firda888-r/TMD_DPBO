
# Game Monster's World Destroyer

Game 2D bertema tembak-menembak yang dibuat dengan **Java Swing** dan **MySQL**. Pemain menggerakkan karakter kucing, menembak monster, dan menghindari serangan balik mereka. Skor setiap pemain disimpan di database dan ditampilkan sebagai leaderboard di menu utama.

Dibuat sebagai Tugas Masa Depan (TMD) mata kuliah **Desain dan Pemrograman Berorientasi Objek (DPBO)**.

## janji
Saya Firda Ridzki Utami dengan NIM 2401626 mengerjakan tugas besar dalam mata kuliah Desain pemograman berorientasi objelk untuk keberkahannya maka saya tidak melakukan kecurangan seperti yang telah fi spesifikasikan 

## Fitur

- Menu utama dengan input username dan leaderboard (klik baris tabel untuk memilih username yang sudah ada)
- Gerakan pemain dengan keyboard dan tembakan ke arah kursor mouse
- Lima monster muncul di layar, dan monster baru muncul setiap ada yang dikalahkan
- Monster menembak pemain secara berkala
- Skor, nyawa, dan sisa peluru tampil selama permainan
- Progres pemain (skor, peluru meleset, sisa peluru) tersimpan ke database
- Musik latar 8-bit

## Cara Bermain

| Kontrol | Fungsi |
|---|---|
| Tombol panah | Menggerakkan pemain |
| Klik mouse | Menembak ke arah kursor |
| SPACE | Pause, menyimpan progres, dan kembali ke menu |

Aturan singkat:

- Pemain punya **6 nyawa**. Permainan berakhir saat nyawa habis.
- Menembak monster menambah **2 poin**.
- Pemain hanya bisa menembak jika masih punya peluru. Peluru bertambah setiap peluru monster **meleset** dan keluar layar, jadi pemain perlu menghindar.
- Sisa peluru dari permainan sebelumnya dimuat kembali saat pemain yang sama bermain lagi.

## Arsitektur

Proyek ini menerapkan pola **MVVM** dengan prinsip pemrograman berorientasi objek.

```
src/
├── MainApp.java              # titik masuk program
├── models/                   # data dan logika game
│   ├── DB.java               # koneksi JDBC ke MySQL
│   ├── GameModel.java        # aturan game, tabrakan, spawn monster
│   ├── PlayerModel.java      # data pemain
│   ├── EnemyModel.java       # data monster
│   └── BallModel.java        # data peluru
├── views/                    # tampilan
│   ├── MenuView.java
│   └── GameView.java
├── ViewModel/                # penghubung model dan view
│   ├── MenuViewModel.java
│   └── GameViewModel.java    # game loop dan input
├── audio/
│   └── MusicGame.java        # pemutar musik
└── assets/                   # gambar dan musik
```

## Persiapan

**Kebutuhan:**

- JDK 14 atau lebih baru
- MySQL Server (misalnya lewat XAMPP)
- MySQL Connector/J 5.1.46 (`mysql-connector-java-5.1.46-bin.jar`)

**Langkah:**

1. Jalankan MySQL, lalu import file `db_game.sql` untuk membuat database `db_game` dan tabel `tbenefit`:
   ```bash
   mysql -u root < db_game.sql
   ```
2. Buat folder `lib` di dalam folder proyek, lalu letakkan file `mysql-connector-java-5.1.46-bin.jar` di dalamnya.
3. Koneksi database diatur di `src/models/DB.java`. Bawaannya `localhost:3306`, user `root`, tanpa password. Sesuaikan jika konfigurasi MySQL-mu berbeda.

## Cara Menjalankan

Jalankan perintah berikut dari folder proyek (folder yang berisi `src` dan `db_game.sql`), karena gambar dan musik dimuat lewat path relatif `src/assets/`.

**Windows:**

```bash
javac -cp lib/mysql-connector-java-5.1.46-bin.jar -d out src\MainApp.java src\audio\*.java src\views\*.java src\models\*.java src\ViewModel\*.java
java -cp "out;lib/mysql-connector-java-5.1.46-bin.jar" MainApp
```

**Linux / macOS:**

```bash
javac -cp lib/mysql-connector-java-5.1.46-bin.jar -d out src/MainApp.java src/audio/*.java src/views/*.java src/models/*.java src/ViewModel/*.java
java -cp "out:lib/mysql-connector-java-5.1.46-bin.jar" MainApp
```

## Struktur Database

Tabel `tbenefit`:

| Kolom | Tipe | Keterangan |
|---|---|---|
| `username` | VARCHAR(100) | Nama pemain |
| `skor` | INT | Total skor |
| `peluru_meleset` | INT | Jumlah peluru yang meleset |
| `sisa_peluru` | INT | Sisa peluru pemain |

## Kredit Aset

- **Peluru**: Freepik
- **Monster**: [Land Torn Monster Sprites](https://opengameart.org/content/land-torn-monster-sprites), OpenGameArt
- **Musik**: [Play the Game (8-bit)](https://opengameart.org/content/play-the-game-8bit), OpenGameArt
- **Background**: dibuat sendiri di Canva menggunakan elemen gratis

<img width="731" height="488" alt="Screenshot 2025-12-22 081101" src="https://github.com/user-attachments/assets/5cf0d38f-b2b8-46d4-a3e4-c976a6d956e5" />

