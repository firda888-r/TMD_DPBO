package ViewModel;
/*Mengelola koneksi database pada menu
Memuat dan menampilkan leaderboard
Menangani input pengguna (Play & klik tabel)*/

import models.DB;
import views.GameView;
import views.MenuView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class MenuViewModel {
    private MenuView view;
    private DB db;
    private String selectedUsername = null;

    public MenuViewModel(MenuView view) {
        //ViewModel menyimpan referensi View
        this.view = view;
        try {
            this.db = new DB();
        } catch (Exception e) {  //lalu mencoba menghubungkan aplikasi ke database. Jika koneksi gagal, aplikasi menampilkan pesan error dan menghentikan proses
            JOptionPane.showMessageDialog( view, "Koneksi database gagal!", "Database Error", JOptionPane.ERROR_MESSAGE );
            e.printStackTrace();
            return;
        }
        loadLeaderboard(); //Jika berhasil, sistem langsung memuat data leaderboard untuk ditampilkan di menu

        view.setPlayListener(e -> onPlay());
        view.setTableClickListener(e -> onTableRowSelected());
    }

    public void onTableRowSelected() {

        // Mengambil komponen tabel leaderboard dari View
        JTable table = view.getTable();
        // Mengambil indeks baris yang sedang dipilih oleh user
        int row = table.getSelectedRow();
        
        // Mengecek apakah ada baris yang benar-benar dipilih
        // (nilai -1 berarti tidak ada baris yang dipilih)
        if (row >= 0) {

            // Mengambil nilai pada kolom pertama (username)
            // dari baris yang dipilih
            selectedUsername = table.getValueAt(row, 0).toString();

            // Mengisi input username di tampilan
            // sesuai dengan baris yang dipilih
            view.setUsernameInput(selectedUsername); //sehingga pengguna tidak perlu mengetik ulang username secara manual//
        }
    }

    public void onPlay() {

        String username;

        // Mengecek apakah user memilih username dari tabel leaderboard
        if (selectedUsername != null && !selectedUsername.isEmpty()) {

            // Jika ada, gunakan username yang dipilih
            username = selectedUsername;

        } else {

            // Jika tidak, ambil username dari input text field
            username = view.getUsernameInput();
        }

        // Validasi: username tidak boleh kosong
        if (username == null || username.trim().isEmpty()) {

            // Menampilkan pesan peringatan ke user
            view.showMessage("Username harus diisi atau dipilih!");
            return; // menghentikan proses jika username tidak valid
        }

        // Mengecek apakah username sudah ada di database
        if (!isUsernameExist(username)) {

            // Jika belum ada, buat data user baru
            createNewUser(username);
        }
        view.close(); 
        new GameView(username); //menentukan username pemain, melakukan validasi agar username tidak kosong, baru memulai permainan.
    }

    private boolean isUsernameExist(String username) {
        try {
            db.createQuery(
                "SELECT username FROM tbenefit WHERE username = '" + username + "'"
            );
            ResultSet rs = db.getResult();
            return rs != null && rs.next();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private void createNewUser(String username) {
        String query = String.format( "INSERT INTO tbenefit (username, skor, peluru_meleset, sisa_peluru) " + "VALUES ('%s', 0, 0, 0)", username );
        try {
            db.createUpdate(query);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadLeaderboard() {
        try {
            db.createQuery( "SELECT username, skor, peluru_meleset, sisa_peluru FROM tbenefit" );

            ResultSet rs = db.getResult();

            DefaultTableModel model = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Username", "Skor", "Meleset", "Sisa Peluru"}
            );

            while (rs != null && rs.next()) {
                model.addRow(new Object[]{ 
                  rs.getString("username"), rs.getInt("skor"), rs.getInt("peluru_meleset"), rs.getInt("sisa_peluru")
                });
            }

            view.getTable().setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Gagal memuat leaderboard");
        }
    }
}
