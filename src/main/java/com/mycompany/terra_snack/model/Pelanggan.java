package com.mycompany.terra_snack.model;

/**
 * SRP (Single Responsibility Principle):
 * Entitas domain model (POJO/DTO) yang hanya merepresentasikan data pelanggan,
 * terpisah dari logika database (PelangganDAO) dan tampilan UI (PelangganForm).
 */
public class Pelanggan {
    private int pelangganId;
    private String nama;
    private String email;
    private String alamat;
    private String noHp;

    public Pelanggan() {
    }

    public Pelanggan(int pelangganId, String nama,
                     String alamat, String noHp) {
        this(pelangganId, nama, null, alamat, noHp);
    }

    public Pelanggan(int pelangganId, String nama, String email,
                     String alamat, String noHp) {
        this.pelangganId = pelangganId;
        this.nama = nama;
        this.email = email;
        this.alamat = alamat;
        this.noHp = noHp;
    }

    public int getPelangganId() {
        return pelangganId;
    }

    public void setPelangganId(int pelangganId) {
        this.pelangganId = pelangganId;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }
}
