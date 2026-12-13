package config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Sumber koneksi tunggal ke database. Konfigurasi dibaca dari
 * {@code /db.properties} di classpath, bukan di-hardcode.
 */
public final class Database {

    private static final Properties PROPS = muatProperti();

    private Database() {
    }

    private static Properties muatProperti() {
        try (InputStream in = Database.class.getResourceAsStream("/db.properties")) {
            if (in == null) {
                throw new IllegalStateException("db.properties tidak ditemukan di classpath");
            }
            Properties p = new Properties();
            p.load(in);
            return p;
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca db.properties: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        String driver = PROPS.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC tidak ditemukan: " + driver, e);
        }
        return DriverManager.getConnection(
                PROPS.getProperty("db.url"),
                PROPS.getProperty("db.user"),
                PROPS.getProperty("db.password", ""));
    }
}
