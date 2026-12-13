package service;

import model.User;

/** Menyimpan user yang sedang login untuk dipakai panel profil. */
public final class Session {

    private static User current;

    private Session() {
    }

    public static void setCurrent(User user) {
        current = user;
    }

    public static User getCurrent() {
        return current;
    }

    public static void clear() {
        current = null;
    }
}
