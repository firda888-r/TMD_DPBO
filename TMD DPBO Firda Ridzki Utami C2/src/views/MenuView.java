package views;

import javax.swing.*;
import java.awt.*;
import ViewModel.MenuViewModel;

public class MenuView extends JFrame {

    private JPanel panel1;
    private JButton playButton;
    private JTextField usernameField;
    private JTable table;
    private MenuViewModel viewModel;

    public MenuView() {

        setTitle("Monster's World Destroyer");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        //BACKGROUND
        BackgroundPanel bg = new BackgroundPanel();
        bg.setLayout(null);
        setContentPane(bg);

        initUI();

        viewModel = new MenuViewModel(this);
        setVisible(true);
    }

    private void initUI() {
        //PANEL SHADOW TRANSPARAN
        panel1 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(new Color(0, 0, 0, 150));// transparan
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                super.paintComponent(g);
            }
        };
        panel1.setLayout(null);
        panel1.setBounds(80, 50, 640, 280);
        panel1.setOpaque(false);

        //tambah ke CONTENT PANE (BACKGROUND)
        getContentPane().add(panel1);

        //TITLE
        JLabel title = new JLabel("Monster's World Destroyer");
        title.setFont(new Font("CASTELLAR", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setBounds(20, 10, 400, 30);
        panel1.add(title);

        //USERNAME
        JLabel label = new JLabel("Username ");
        label.setFont(new Font("CASTELLAR", Font.BOLD, 13));
        label.setForeground(Color.WHITE);
        label.setBounds(30, 60, 100, 25);
        panel1.add(label);

        usernameField = new JTextField();
        usernameField.setBounds(120, 60, 160, 25);
        panel1.add(usernameField);

        //PLAY BUTTON
        playButton = new JButton("PLAY");
        playButton.setFont(new Font("CASTELLAR", Font.BOLD, 17));
        playButton.setBounds(120, 100, 160, 35);
        playButton.setBackground(new Color(60, 180, 75));
        playButton.setForeground(Color.WHITE);
        playButton.setOpaque(true);
        playButton.setBorderPainted(false);
        playButton.setFocusPainted(false);
        panel1.add(playButton);

        //QUIT BUTTON
        JButton quitButton = new JButton("QUIT");
        quitButton.setFont(new Font("CASTELLAR", Font.BOLD, 17));
        quitButton.setBounds(120, 150, 160, 35);
        quitButton.setBackground(new Color(200, 50, 50));
        quitButton.setForeground(Color.WHITE);
        quitButton.setOpaque(true);
        quitButton.setBorderPainted(false);
        quitButton.setFocusPainted(false);
        quitButton.addActionListener(e -> {
            System.exit(0); // keluar dari aplikasi
        });
        panel1.add(quitButton);

        //TABLE
        table = new JTable(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"Username", "Skor", "Meleset", "Sisa Peluru"}
        ));
        table.setRowHeight(24);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(320, 50, 350, 230);
        panel1.add(scroll);

        table.setOpaque(false);
        table.setBackground(new Color(0,0,0,0));
        table.setForeground(Color.WHITE);

        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
    }

    //LISTENER
    public void setPlayListener(java.awt.event.ActionListener listener) {
        playButton.addActionListener(listener);
    }

    public void setTableClickListener(javax.swing.event.ListSelectionListener listener) {
        table.getSelectionModel().addListSelectionListener(listener);
    }


    //GETTER & SETTER
    public JTable getTable() {
        return table;
    }
    public String getUsernameInput() {
        return usernameField.getText();
    }
    public void setUsernameInput(String username) {
        usernameField.setText(username);
    }
    public void showMessage(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
    public void close() {
        dispose();
    }

    //BACKGROUND PANEL
    class BackgroundPanel extends JPanel {
        private Image bg;

        public BackgroundPanel() {
            bg = new ImageIcon("src/assets/background.png").getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
