package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Paket;

/** Akses tabel {@code paket}. */
public class PaketDAO {

    public List<Paket> findAll() throws SQLException {
        String sql = "SELECT id_paket, nama_paket, kecepatan_mbps, tarif_bulanan "
                + "FROM paket ORDER BY kecepatan_mbps";
        List<Paket> hasil = new ArrayList<>();
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Paket(rs.getInt("id_paket"), rs.getString("nama_paket"),
                        rs.getInt("kecepatan_mbps"), rs.getBigDecimal("tarif_bulanan")));
            }
        }
        return hasil;
    }
}
