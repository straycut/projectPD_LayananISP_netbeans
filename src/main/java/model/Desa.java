package model;

/** Data desa untuk combo lokasi pada form register. */
public class Desa {

    private final int id;
    private final String nama;

    public Desa(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public String toString() {
        return nama;
    }
}
