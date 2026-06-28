package com.mycompany.binwise;

public class UserModel {
    private int id;
    private String nama, email, username, password, alamat, noTelepon;

    public UserModel() {}
    public UserModel(int id, String nama, String email, String username,
                     String password, String alamat, String noTelepon) {
        this.id = id; this.nama = nama; this.email = email;
        this.username = username; this.password = password;
        this.alamat = alamat; this.noTelepon = noTelepon;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }
    public String getNoTelepon() { return noTelepon; }
    public void setNoTelepon(String noTelepon) { this.noTelepon = noTelepon; }
}
