/********************************
 * File name  : EnemyModel.java
 * Programmer : Firda Ridzki Utami
 * Date       : 18-12-2025
 ********************************/
/*Saya Firda Ridzki Utami dengan NIM 2401626 mengerjakan Tugas Masa Depan dalam mata Kuliah Desain Pemograman 
Berorientasi Objek untuk keberkahannya maka saya tidak melakukan kecurangan sperti yang telah dispesifikasikan. Aaminn  */
import javax.swing.*;
import views.MenuView;

public class MainApp {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        SwingUtilities.invokeLater(() -> {
            new MenuView();
        });


    }
}
