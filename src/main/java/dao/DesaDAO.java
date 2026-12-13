package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Desa;

/** Akses tabel {@code desa}. */
public class DesaDAO {

    public List<Desa> findAll() throws SQLException {
        String sql = "SELECT id, nama FROM desa ORDER BY nama";
        List<Desa> hasil = new ArrayList<>();
        try (Connection c = Database.getConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(new Desa(rs.getInt("id"), rs.getString("nama")));
            }
        }
        return hasil;
    }
}
