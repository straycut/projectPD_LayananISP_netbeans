package security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Hash kata sandi PBKDF2WithHmacSHA256. Format simpan:
 * {@code pbkdf2$<iterasi>$<saltBase64>$<hashBase64>}.
 */
public final class Password {

    private static final String ALGORITMA = "PBKDF2WithHmacSHA256";
    private static final int ITERASI = 120_000;
    private static final int PANJANG_SALT = 16;
    private static final int PANJANG_HASH = 32;

    private Password() {
    }

    public static String hash(char[] sandi) {
        byte[] salt = new byte[PANJANG_SALT];
        new SecureRandom().nextBytes(salt);
        byte[] hasil = turunkan(sandi, salt, ITERASI, PANJANG_HASH);
        return "pbkdf2$" + ITERASI + "$"
                + Base64.getEncoder().encodeToString(salt) + "$"
                + Base64.getEncoder().encodeToString(hasil);
    }

    public static boolean verify(char[] sandi, String tersimpan) {
        if (tersimpan == null) {
            return false;
        }
        String[] bagian = tersimpan.split("\\$");
        if (bagian.length != 4 || !"pbkdf2".equals(bagian[0])) {
            return false;
        }
        try {
            int iterasi = Integer.parseInt(bagian[1]);
            byte[] salt = Base64.getDecoder().decode(bagian[2]);
            byte[] target = Base64.getDecoder().decode(bagian[3]);
            byte[] hasil = turunkan(sandi, salt, iterasi, target.length);
            return MessageDigest.isEqual(target, hasil);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private static byte[] turunkan(char[] sandi, byte[] salt, int iterasi, int panjang) {
        try {
            PBEKeySpec spec = new PBEKeySpec(sandi, salt, iterasi, panjang * 8);
            return SecretKeyFactory.getInstance(ALGORITMA).generateSecret(spec).getEncoded();
        } catch (java.security.GeneralSecurityException e) {
            throw new IllegalStateException("Gagal menghitung hash kata sandi: " + e.getMessage(), e);
        }
    }
}
