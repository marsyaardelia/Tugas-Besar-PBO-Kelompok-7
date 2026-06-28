package com.mycompany.binwise;

import java.sql.Timestamp;

public class LaporanModel {
    private int id, userId;
    private String namaUser, jenisSampah, lokasi, keterangan, status;
    private double beratKg;
    private Timestamp tanggalLaporan;

    public LaporanModel() {}
    public LaporanModel(int id, int userId, String namaUser, String jenisSampah,
                        double beratKg, String lokasi, String keterangan,
                        String status, Timestamp tanggalLaporan) {
        this.id = id; this.userId = userId; this.namaUser = namaUser;
        this.jenisSampah = jenisSampah; this.beratKg = beratKg;
        this.lokasi = lokasi; this.keterangan = keterangan;
        this.status = status; this.tanggalLaporan = tanggalLaporan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getNamaUser() { return namaUser; }
    public void setNamaUser(String namaUser) { this.namaUser = namaUser; }
    public String getJenisSampah() { return jenisSampah; }
    public void setJenisSampah(String jenisSampah) { this.jenisSampah = jenisSampah; }
    public double getBeratKg() { return beratKg; }
    public void setBeratKg(double beratKg) { this.beratKg = beratKg; }
    public String getLokasi() { return lokasi; }
    public void setLokasi(String lokasi) { this.lokasi = lokasi; }
    public String getKeterangan() { return keterangan; }
    public void setKeterangan(String keterangan) { this.keterangan = keterangan; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Timestamp getTanggalLaporan() { return tanggalLaporan; }
    public void setTanggalLaporan(Timestamp t) { this.tanggalLaporan = t; }
}
