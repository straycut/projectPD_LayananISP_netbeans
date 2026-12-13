package service;

import dao.UserDAO;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.Optional;
import model.User;
import security.Password;

/** Logika login dan registrasi. View tidak menyentuh SQL sama sekali. */
public class AuthService {

    private final UserDAO users = new UserDAO();

    public User login(String username, char[] password) throws AuthException {
        if (username == null || username.isBlank() || password == null || password.length == 0) {
            throw new AuthException("Username dan kata sandi wajib diisi.");
        }
        try {
            Optional<User> ditemukan = users.findByUsername(username.trim());
            if (ditemukan.isEmpty() || !Password.verify(password, ditemukan.get().getPasswordHash())) {
                throw new AuthException("Username atau kata sandi salah.");
            }
            User u = ditemukan.get();
            if (!u.isAktif()) {
                throw new AuthException("Akun Anda nonaktif. Hubungi admin.");
            }
            return u;
        } catch (SQLException e) {
            throw new AuthException("Gagal terhubung ke database: " + e.getMessage(), e);
        }
    }

    /** Register khusus pelanggan. Akun teknisi dibuat admin. */
    public void registerPelanggan(String username, char[] password, String noHp,
            Integer desaId, String alamat) throws AuthException {
        String uname = username == null ? "" : username.trim();
        if (uname.isEmpty() || password == null || password.length < 6) {
            throw new AuthException("Username wajib diisi dan kata sandi minimal 6 karakter.");
        }
        if (desaId == null) {
            throw new AuthException("Pilih lokasi desa terlebih dahulu.");
        }
        if (noHp == null || noHp.isBlank()) {
            throw new AuthException("Nomor HP wajib diisi.");
        }
        try {
            if (users.existsByUsername(uname)) {
                throw new AuthException("Username sudah dipakai, gunakan username lain.");
            }
            users.createPelangganAccount(uname, Password.hash(password), uname,
                    noHp.trim(), desaId, alamat == null ? null : alamat.trim());
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new AuthException("Username sudah dipakai, gunakan username lain.", e);
        } catch (SQLException e) {
            throw new AuthException("Gagal menyimpan data ke database: " + e.getMessage(), e);
        }
    }

    /** Dipakai panel Pengguna (admin) untuk menambah akun teknisi. */
    public void addTeknisi(String username, char[] password, String nama,
            String noHp, String alamat) throws AuthException {
        String uname = username == null ? "" : username.trim();
        if (uname.isEmpty() || password == null || password.length < 6) {
            throw new AuthException("Username wajib diisi dan kata sandi minimal 6 karakter.");
        }
        if (nama == null || nama.isBlank()) {
            throw new AuthException("Nama teknisi wajib diisi.");
        }
        try {
            if (users.existsByUsername(uname)) {
                throw new AuthException("Username sudah dipakai, gunakan username lain.");
            }
            users.createUser(uname, Password.hash(password), "TEKNISI", nama.trim(),
                    noHp == null ? null : noHp.trim(),
                    alamat == null ? null : alamat.trim(), null);
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new AuthException("Username sudah dipakai, gunakan username lain.", e);
        } catch (SQLException e) {
            throw new AuthException("Gagal menyimpan data ke database: " + e.getMessage(), e);
        }
    }
}
