package com.mycompany.binwise;

import java.sql.*;

public class UserController {

    public UserModel login(String email, String password) {
        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new UserModel(rs.getInt("id"), rs.getString("nama"),
                        rs.getString("email"), rs.getString("username"),
                        rs.getString("password"), rs.getString("alamat"),
                        rs.getString("no_telepon"));
            }
        } catch (SQLException e) { System.err.println("Error login: " + e.getMessage()); }
        return null;
    }

    public boolean register(UserModel user) {
        String sql = "INSERT INTO users (nama, email, username, password, alamat, no_telepon) VALUES (?,?,?,?,?,?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getNama());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getEmail()); // username = email
            ps.setString(4, user.getPassword());
            ps.setString(5, user.getAlamat());
            ps.setString(6, user.getNoTelepon());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.err.println("Error register: " + e.getMessage()); return false; }
    }

    public boolean isEmailExist(String email) {
        String sql = "SELECT id FROM users WHERE email = ?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            return ps.executeQuery().next();
        } catch (SQLException e) { return false; }
    }
}
