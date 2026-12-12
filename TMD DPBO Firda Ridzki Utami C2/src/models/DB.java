package models;
//Class DB berfungsi sebagai pengelola koneksi/ penghubung program ke database
//import library digunakan sebagai koneksi database, menjalankan query dan mengelola hasil query
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DB {
    // ALAMAT KONEKSI DATABASE
    private final String ConAddress ="jdbc:mysql://localhost:3306/db_game?user=root&password=&useSSL=false";
    private Connection conn = null;
    private Statement stmt  = null;
    private ResultSet rs    = null;

    // CONSTRUCTOR
    public DB() throws Exception {
        try {
            Class.forName("com.mysql.jdbc.Driver").newInstance();

            conn = DriverManager.getConnection(ConAddress);
            conn.setTransactionIsolation(Connection.TRANSACTION_READ_UNCOMMITTED);

            System.out.println("DB CONNECTED");
        } catch (SQLException e) {
            System.out.println("Koneksi database gagal");
            throw e; // PENTING (sama seperti DB lama)
        }
    }

    // SELECT (mengambil data dari database)
    public void createQuery(String query) throws SQLException {
        stmt = conn.createStatement(); //mengirim penrintah menggunakan stmt
        if (stmt.execute(query)) {     //menjalankan perintah yang diminta menggunakan execute
            rs = stmt.getResultSet();  //menyimpan hasil nya di rs
        } 
    }

    //INSERT, UPDATE, DELETE (methode untuk menjalankan perintah mengubah ataupun menambah data)
    public void createUpdate(String query) throws SQLException {
        stmt = conn.createStatement();
        stmt.executeUpdate(query);
    }

    // GET RESULT (mengambil hasil data, yang sebelumnya disimpan di rs)
    public ResultSet getResult() {
        return rs;
    }

    // MENGUPDATE DATA DI DB ()
    public int executeUpdate(String query) {
        try {
            stmt = conn.createStatement();
            return stmt.executeUpdate(query);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    // CLOSE RESULT (membersihkan data yang sudah dipakai)
    public void closeResult() throws SQLException {
        if (rs != null) rs.close();
        if (stmt != null) stmt.close();
    }

    //MENUTUP KONEKSI
    public void closeConnection() throws SQLException {
        if (conn != null) conn.close();
    }
}
