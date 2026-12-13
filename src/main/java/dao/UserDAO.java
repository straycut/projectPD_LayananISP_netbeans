package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.User;

/** Akses tabel {@code users} dan pembuatan akun pelanggan. */
public class UserDAO {

    private static final String KOLOM
            = "id, username, password_hash, role, nama, no_hp, alamat, desa_id, aktif";

    public Optional<User> findByUsername(String username) throws SQLException {
        String sql = "SELECT " + KOLOM + " FROM users WHERE username = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        }
    }

    public boolean existsByUsername(String username) throws SQLException {
        String sql = "SELECT 1 FROM users WHERE username = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    /** Membuat akun tanpa data pelanggan (ADMIN/TEKNISI). */
    public void createUser(String username, String passwordHash, String role,
            String nama, String noHp, String alamat, Integer desaId) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, role, nama, no_hp, alamat, desa_id, aktif) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, passwordHash);
            ps.setString(3, role);
            ps.setString(4, nama);
            ps.setString(5, noHp);
            ps.setString(6, alamat);
            if (desaId == null) {
                ps.setNull(7, java.sql.Types.INTEGER);
            } else {
                ps.setInt(7, desaId);
            }
            ps.executeUpdate();
        }
    }

    /**
     * Registrasi pelanggan: insert {@code users} + {@code pelanggan} dalam satu
     * transaksi. Mengembalikan id user baru.
     */
    public long createPelangganAccount(String username, String passwordHash,
            String nama, String noHp, Integer desaId, String alamat) throws SQLException {
        String sqlUser = "INSERT INTO users (username, password_hash, role, nama, no_hp, alamat, desa_id, aktif) "
                + "VALUES (?, ?, 'PELANGGAN', ?, ?, ?, ?, 1)";
        String sqlPelanggan = "INSERT INTO pelanggan (user_id, desa_id, alamat, status, tgl_daftar) "
                + "VALUES (?, ?, ?, 'BARU', CURDATE())";

        try (Connection c = Database.getConnection()) {
            try {
                c.setAutoCommit(false);
                long userId;
                try (PreparedStatement ps = c.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, username);
                    ps.setString(2, passwordHash);
                    ps.setString(3, nama);
                    ps.setString(4, noHp);
                    ps.setString(5, alamat);
                    if (desaId == null) {
                        ps.setNull(6, java.sql.Types.INTEGER);
                    } else {
                        ps.setInt(6, desaId);
                    }
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Gagal mendapatkan id user baru");
                        }
                        userId = keys.getLong(1);
                    }
                }
                try (PreparedStatement ps = c.prepareStatement(sqlPelanggan)) {
                    ps.setLong(1, userId);
                    if (desaId == null) {
                        ps.setNull(2, java.sql.Types.INTEGER);
                    } else {
                        ps.setInt(2, desaId);
                    }
                    ps.setString(3, alamat);
                    ps.executeUpdate();
                }
                c.commit();
                return userId;
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public List<User> listByRole(String role) throws SQLException {
        String sql = "SELECT " + KOLOM + " FROM users WHERE role = ? ORDER BY username";
        List<User> hasil = new ArrayList<>();
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, role);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(map(rs));
                }
            }
        }
        return hasil;
    }

    public void setAktif(long id, boolean aktif) throws SQLException {
        String sql = "UPDATE users SET aktif = ? WHERE id = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setBoolean(1, aktif);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    private User map(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getLong("id"));
        u.setUsername(rs.getString("username"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setRole(rs.getString("role"));
        u.setNama(rs.getString("nama"));
        u.setNoHp(rs.getString("no_hp"));
        u.setAlamat(rs.getString("alamat"));
        int desa = rs.getInt("desa_id");
        u.setDesaId(rs.wasNull() ? null : desa);
        u.setAktif(rs.getBoolean("aktif"));
        return u;
    }
}
