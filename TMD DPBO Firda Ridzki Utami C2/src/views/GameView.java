package views;
/*menggambar seluruh elemen visual dalam permainan, mulai dari background, player,
musuh,peluruhingga informasi permainan seperti skor dan sisa peluru. */

import models.*;
import ViewModel.GameViewModel;
import audio.MusicGame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class GameView extends JFrame {
  
    private GameViewModel viewModel;
    private GameModel gameModel;
    private GamePanel panel;
    private MusicGame music;

    // ASSETS GAMBAR
    private Image backgroundImg;
    private Image playerImg;
    private Image enemyImg;
    private Image bulletPlayerImg;
    private Image bulletEnemyImg;

    public GameView(String username) {

        setTitle("Monster World Destroyer - Player: " + username);
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        //music
        music = new MusicGame();
        music.playLoop("src/assets/mvrasseli_play_the_game.wav");

        // Memuat seluruh gambar game
        loadImages();

        // Inisialisasi panel game
        panel = new GamePanel();
        add(panel);
        // Inisialisasi ViewModel dan hubungkan dengan View
        viewModel = new GameViewModel(this, username);
        // Mengatur tombol pause (SPACE)
        setupPauseKey(viewModel);
        // Menampilkan window game
        setVisible(true);
    }

    private void setupPauseKey(GameViewModel viewModel) {
        //mendeteksi input user
        InputMap im = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getRootPane().getActionMap();

        //saat tombol SPACE ditekan, permainan akan dihentikan sementara dan pemain diarahkan ke menu pause
        im.put(KeyStroke.getKeyStroke("SPACE"), "pauseGame");

        am.put("pauseGame", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                viewModel.pauseToMenu();
            }
        });
    }

    public void showGameOver(int skor) {
        stopMusic();
        int panelWidth = 300;
        int panelHeight = 200;

        // ukuran window game
        int frameWidth = getWidth();
        int frameHeight = getHeight();

        // posisi tengah
        int x = (frameWidth - panelWidth) / 2;
        int y = (frameHeight - panelHeight) / 2;
        JPanel gameOverPanel = new JPanel();
        gameOverPanel.setLayout(null);
        gameOverPanel.setBounds(x, y, panelWidth, panelHeight);
        gameOverPanel.setBackground(new Color(0, 0, 0, 190));

       //GAMEOVER
        JLabel lbl = new JLabel("GAME OVER", SwingConstants.CENTER);
        lbl.setFont(new Font("CASTELLAR", Font.BOLD, 20));
        lbl.setForeground(Color.WHITE);
        lbl.setBounds(0, 20, gameOverPanel.getWidth(), 30);
        gameOverPanel.add(lbl);

        //SCORE
        JLabel scoreLbl = new JLabel("Skor: " + skor, SwingConstants.CENTER);
        scoreLbl.setFont(new Font("CASTELLAR", Font.PLAIN, 16));
        scoreLbl.setForeground(Color.WHITE);
        scoreLbl.setBounds(0, 60, gameOverPanel.getWidth(), 25);
        gameOverPanel.add(scoreLbl);

        // MENU BUTTON
        JButton menuBtn = new JButton("MENU");
        menuBtn.setFont(new Font("CASTELLAR", Font.BOLD, 13));
        menuBtn.setBounds(40, 120, 90, 30);
        menuBtn.setBackground(new Color(60, 180, 75));
        menuBtn.setForeground(Color.WHITE);
        menuBtn.setOpaque(true);
        menuBtn.setBorderPainted(false);
        menuBtn.setFocusPainted(false);

        gameOverPanel.add(menuBtn);

        // QUIT BUTTON
        JButton quitBtn = new JButton("QUIT");
        quitBtn.setFont(new Font("CASTELLAR", Font.BOLD, 13));
        quitBtn.setBounds(170, 120, 90, 30);
        quitBtn.setBackground(new Color(200, 50, 50));
        quitBtn.setForeground(Color.WHITE);
        quitBtn.setOpaque(true);
        quitBtn.setBorderPainted(false);
        quitBtn.setFocusPainted(false);

        gameOverPanel.add(quitBtn);

        // ACTION MENU
        menuBtn.addActionListener(e -> {
            dispose();        // tutup game
            new MenuView();   // balik ke menu
        });

        // ACTION QUIT
        quitBtn.addActionListener(e -> System.exit(0));

        // TEMPEL KE GAME
        getLayeredPane().add(gameOverPanel, JLayeredPane.POPUP_LAYER);
        repaint();
    }

    public void setModel(GameModel model) {
        this.gameModel = model;
    }

    public void stopMusic() {
        if (music != null) {
            music.stop();
        }
    }

    public void refresh() {
        panel.repaint();
    }

    private void loadImages() {
        backgroundImg = new ImageIcon("src/assets/background.png").getImage();
        playerImg = new ImageIcon("src/assets/kucing1.png").getImage();
        enemyImg = new ImageIcon("src/assets/enemy1.png").getImage();

        bulletPlayerImg = new ImageIcon("src/assets/ballfire1.png").getImage();
        bulletEnemyImg = new ImageIcon("src/assets/ballfire2.png").getImage();
    }

    private class GamePanel extends JPanel {
        public GamePanel() {
            setDoubleBuffered(true);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (gameModel == null) return;

            PlayerModel p = gameModel.getPlayer();

            g.drawImage(backgroundImg, 0, 0, getWidth(), getHeight(), null);
            g.drawImage(playerImg, p.getX(), p.getY(), 70, 70, null);

            for (EnemyModel e : gameModel.getEnemies()) {
                g.drawImage(enemyImg, e.getX(), e.getY(), 50, 50, null);
            }

            for (BallModel b : gameModel.getBalls()) {
                if (b.isFromEnemy()) {
                    g.drawImage(bulletEnemyImg, b.getX(), b.getY(), 20, 20, null);
                } else {
                    g.drawImage(bulletPlayerImg, b.getX(), b.getY(), 20, 20, null);
                }
            }
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Sisa Peluru: " + p.getSisaPeluru(), 20, 30);
            g.drawString("Peluru meleset : " + p.getPeluruEnemyMeleset(), 20, 50);
            g.drawString("Skor: " + p.getSkor(), 20, 70);
        }
    }
}
