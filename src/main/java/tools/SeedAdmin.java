package tools;

import dao.UserDAO;
import java.sql.SQLException;
import security.Password;

/**
 * Membuat akun admin awal bila belum ada.
 * Jalankan: {@code mvn exec:java -Dexec.mainClass=tools.SeedAdmin}
 * Login: admin / admin123 (ganti setelah login pertama).
 */
public final class SeedAdmin {

    private SeedAdmin() {
    }

    public static void main(String[] args) {
        UserDAO users = new UserDAO();
        try {
            if (users.existsByUsername("admin")) {
                System.out.println("Akun admin sudah ada, tidak dibuat ulang.");
                return;
            }
            users.createUser("admin", Password.hash("admin123".toCharArray()),
                    "ADMIN", "Administrator", null, null, null);
            System.out.println("Akun admin dibuat: admin / admin123");
        } catch (SQLException e) {
            System.err.println("Gagal membuat akun admin: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
