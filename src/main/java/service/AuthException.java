package service;

/** Kesalahan autentikasi/registrasi dengan pesan siap tampil ke pengguna. */
public class AuthException extends Exception {

    public AuthException(String message) {
        super(message);
    }

    public AuthException(String message, Throwable cause) {
        super(message, cause);
    }
}
