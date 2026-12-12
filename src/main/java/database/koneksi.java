package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/db_asysyifa_net";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getkoneksi() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Koneksi database gagal!\nPenyebab: " + e.getMessage(),
                "Kesalahan Koneksi",
                JOptionPane.ERROR_MESSAGE);
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getkoneksi()) {
            JOptionPane.showMessageDialog(null,
                "Koneksi database berhasil!",
                "Informasi",
                JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
