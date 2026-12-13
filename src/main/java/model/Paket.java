package model;

import java.math.BigDecimal;

/** Data paket internet pada tabel {@code paket}. */
public class Paket {

    private final int id;
    private final String nama;
    private final int kecepatanMbps;
    private final BigDecimal tarifBulanan;

    public Paket(int id, String nama, int kecepatanMbps, BigDecimal tarifBulanan) {
        this.id = id;
        this.nama = nama;
        this.kecepatanMbps = kecepatanMbps;
        this.tarifBulanan = tarifBulanan;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public int getKecepatanMbps() {
        return kecepatanMbps;
    }

    public BigDecimal getTarifBulanan() {
        return tarifBulanan;
    }

    @Override
    public String toString() {
        return nama + " (" + kecepatanMbps + " Mbps)";
    }
}
