package tools;

import dao.PelangganDAO;
import dao.UserDAO;
import java.math.BigDecimal;
import java.sql.SQLException;
import security.Password;

/**
 * Mengisi akun dummy untuk mencoba login teknisi dan pelanggan.
 * Jalankan: {@code mvn exec:java -Dexec.mainClass=tools.SeedDummy}
 * Aman dijalankan berulang (username yang sudah ada dilewati).
 */
public final class SeedDummy {

    private SeedDummy() {
    }

    public static void main(String[] args) {
        UserDAO users = new UserDAO();
        PelangganDAO pelanggan = new PelangganDAO();

        String[][] teknisi = {
            {"teknisi1", "Teknisi Satu", "081234567010"},
            {"teknisi2", "Teknisi Dua", "081234567011"}
        };
        // username, sandi, nama, no hp, desa, paket, status, saldo, no langganan
        String[][] pelangganData = {
            {"pelanggan1", "pelanggan123", "Budi Santoso", "081234567001", "1", "1", "AKTIF", "0", "ISP-0001"},
            {"pelanggan2", "pelanggan123", "Siti Aminah", "081234567002", "2", "2", "ISOLIR", "150000", "ISP-0002"},
            {"pelanggan3", "pelanggan123", "Agus Salim", "081234567003", "3", "3", "AKTIF", "0", "ISP-0003"}
        };

        try {
            for (String[] t : teknisi) {
                if (!users.existsByUsername(t[0])) {
                    users.createUser(t[0], Password.hash("teknisi123".toCharArray()),
                            "TEKNISI", t[1], t[2], null, null);
                }
            }
            for (String[] p : pelangganData) {
                if (users.existsByUsername(p[0])) {
                    continue;
                }
                long userId = users.createPelangganAccount(p[0],
                        Password.hash(p[1].toCharArray()), p[2], p[3],
                        Integer.valueOf(p[4]), null);
                pelanggan.ubahProfilPelanggan(userId, Integer.valueOf(p[5]), p[8],
                        p[6], new BigDecimal(p[7]));
            }
            System.out.println("Akun dummy siap:");
            System.out.println("  ADMIN     : admin / admin123");
            System.out.println("  TEKNISI   : teknisi1 / teknisi123, teknisi2 / teknisi123");
            System.out.println("  PELANGGAN : pelanggan1 / pelanggan123, pelanggan2 / pelanggan123, pelanggan3 / pelanggan123");
        } catch (SQLException e) {
            System.err.println("Gagal membuat data dummy: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
