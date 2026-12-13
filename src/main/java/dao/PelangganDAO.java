package dao;

import config.Database;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Pelanggan;

/** Akses data pelanggan gabungan tabel {@code pelanggan} dan {@code users}. */
public class PelangganDAO {

    private static final String SELECT
            = "SELECT p.id, p.user_id, u.username, u.nama, u.no_hp, p.no_langganan, "
            + "p.paket_id, pk.nama_paket, d.nama AS desa, p.alamat, p.status, "
            + "p.saldo "
            + "FROM pelanggan p "
            + "JOIN users u ON u.id = p.user_id "
            + "LEFT JOIN paket pk ON pk.id_paket = p.paket_id "
            + "LEFT JOIN desa d ON d.id = p.desa_id ";

    public List<Pelanggan> cari(String kataKunci) throws SQLException {
        String sql = SELECT + "WHERE u.nama LIKE ? OR u.username LIKE ? "
                + "OR u.no_hp LIKE ? OR p.alamat LIKE ? ORDER BY u.nama";
        String pola = "%" + (kataKunci == null ? "" : kataKunci.trim()) + "%";
        List<Pelanggan> hasil = new ArrayList<>();
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, pola);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    hasil.add(map(rs));
                }
            }
        }
        return hasil;
    }

    /**
     * Ubah id, nama, paket, status, dan saldo pelanggan. Nama disimpan pada
     * tabel {@code users}; id pada tabel {@code pelanggan}. Satu transaksi.
     */
    public void ubah(long id, long idBaru, String nama, Integer paketId, String status,
            BigDecimal saldo) throws SQLException {
        String sqlNama = "UPDATE users u JOIN pelanggan p ON p.user_id = u.id "
                + "SET u.nama = ? WHERE p.id = ?";
        String sqlPelanggan = "UPDATE pelanggan SET id = ?, paket_id = ?, status = ?, "
                + "saldo = ? WHERE id = ?";
        try (Connection c = Database.getConnection()) {
            try {
                c.setAutoCommit(false);
                try (PreparedStatement ps = c.prepareStatement(sqlNama)) {
                    ps.setString(1, nama);
                    ps.setLong(2, id);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = c.prepareStatement(sqlPelanggan)) {
                    ps.setLong(1, idBaru);
                    if (paketId == null) {
                        ps.setNull(2, java.sql.Types.INTEGER);
                    } else {
                        ps.setInt(2, paketId);
                    }
                    ps.setString(3, status);
                    ps.setBigDecimal(4, saldo);
                    ps.setLong(5, id);
                    ps.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    /** Dipakai seed dummy: mengisi paket/status/saldo berdasarkan id user. */
    public void ubahProfilPelanggan(long userId, Integer paketId, String noLangganan,
            String status, BigDecimal saldo) throws SQLException {
        String sql = "UPDATE pelanggan SET paket_id = ?, no_langganan = ?, status = ?, "
                + "saldo = ? WHERE user_id = ?";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)) {
            if (paketId == null) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, paketId);
            }
            ps.setString(2, noLangganan);
            ps.setString(3, status);
            ps.setBigDecimal(4, saldo);
            ps.setLong(5, userId);
            ps.executeUpdate();
        }
    }

    /** Hapus akun pelanggan beserta akun login-nya dalam satu transaksi. */
    public void hapus(long id) throws SQLException {
        String sqlAmbilUser = "SELECT user_id FROM pelanggan WHERE id = ?";
        try (Connection c = Database.getConnection()) {
            try {
                c.setAutoCommit(false);
                long userId;
                try (PreparedStatement ps = c.prepareStatement(sqlAmbilUser)) {
                    ps.setLong(1, id);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException("Data pelanggan tidak ditemukan.");
                        }
                        userId = rs.getLong(1);
                    }
                }
                try (PreparedStatement ps = c.prepareStatement("DELETE FROM pelanggan WHERE id = ?")) {
                    ps.setLong(1, id);
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = c.prepareStatement("DELETE FROM users WHERE id = ?")) {
                    ps.setLong(1, userId);
                    ps.executeUpdate();
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        }
    }

    public Statistik statistik() throws SQLException {
        String sql = "SELECT COUNT(*) AS total, "
                + "COALESCE(SUM(status = 'AKTIF'), 0) AS aktif, "
                + "COALESCE(SUM(status = 'ISOLIR'), 0) AS isolir, "
                + "COALESCE(SUM(saldo), 0) AS saldo FROM pelanggan";
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            rs.next();
            return new Statistik(rs.getLong("total"), rs.getLong("aktif"),
                    rs.getLong("isolir"), rs.getBigDecimal("saldo"));
        }
    }

    private Pelanggan map(ResultSet rs) throws SQLException {
        Pelanggan p = new Pelanggan();
        p.setId(rs.getLong("id"));
        p.setUserId(rs.getLong("user_id"));
        p.setUsername(rs.getString("username"));
        p.setNama(rs.getString("nama"));
        p.setNoHp(rs.getString("no_hp"));
        p.setNoLangganan(rs.getString("no_langganan"));
        int paket = rs.getInt("paket_id");
        p.setPaketId(rs.wasNull() ? null : paket);
        p.setPaketNama(rs.getString("nama_paket"));
        p.setDesaNama(rs.getString("desa"));
        p.setAlamat(rs.getString("alamat"));
        p.setStatus(rs.getString("status"));
        p.setSaldo(rs.getBigDecimal("saldo"));
        return p;
    }

    /** Angka ringkasan untuk kartu statistik pada panel admin. */
    public static class Statistik {

        public final long total;
        public final long aktif;
        public final long isolir;
        public final BigDecimal saldo;

        Statistik(long total, long aktif, long isolir, BigDecimal saldo) {
            this.total = total;
            this.aktif = aktif;
            this.isolir = isolir;
            this.saldo = saldo;
        }
    }
}
