package model;

import java.math.BigDecimal;

/** Data pelanggan gabungan {@code users} + {@code pelanggan}. */
public class Pelanggan {

    private long id;
    private long userId;
    private String username;
    private String nama;
    private String noHp;
    private String noLangganan;
    private Integer paketId;
    private String paketNama;
    private String desaNama;
    private String alamat;
    private String status;
    private BigDecimal saldo;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public String getNoLangganan() {
        return noLangganan;
    }

    public void setNoLangganan(String noLangganan) {
        this.noLangganan = noLangganan;
    }

    public Integer getPaketId() {
        return paketId;
    }

    public void setPaketId(Integer paketId) {
        this.paketId = paketId;
    }

    public String getPaketNama() {
        return paketNama;
    }

    public void setPaketNama(String paketNama) {
        this.paketNama = paketNama;
    }

    public String getDesaNama() {
        return desaNama;
    }

    public void setDesaNama(String desaNama) {
        this.desaNama = desaNama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }
}
