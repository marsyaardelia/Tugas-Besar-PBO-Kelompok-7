package com.mycompany.binwise;

import java.sql.*;
import java.util.*;

public class LaporanController {

    public boolean tambahLaporan(LaporanModel l) {
        String sql = "INSERT INTO laporan (user_id, jenis_sampah, berat_kg, lokasi, keterangan) VALUES (?,?,?,?,?)";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, l.getUserId()); ps.setString(2, l.getJenisSampah());
            ps.setDouble(3, l.getBeratKg()); ps.setString(4, l.getLokasi());
            ps.setString(5, l.getKeterangan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { System.err.println("Error tambah: " + e.getMessage()); return false; }
    }

    public List<LaporanModel> getRiwayatByUser(int userId) {
        List<LaporanModel> list = new ArrayList<>();
        String sql = "SELECT l.*, u.nama FROM laporan l JOIN users u ON l.user_id=u.id WHERE l.user_id=? ORDER BY l.tanggal_laporan DESC";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new LaporanModel(rs.getInt("id"), rs.getInt("user_id"),
                        rs.getString("nama"), rs.getString("jenis_sampah"),
                        rs.getDouble("berat_kg"), rs.getString("lokasi"),
                        rs.getString("keterangan"), rs.getString("status"),
                        rs.getTimestamp("tanggal_laporan")));
            }
        } catch (SQLException e) { System.err.println("Error riwayat: " + e.getMessage()); }
        return list;
    }

    public int getTotalLaporan(int userId) {
        String sql = "SELECT COUNT(*) FROM laporan WHERE user_id=?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId); ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return 0;
    }

    public int getLaporanDiproses(int userId) {
        String sql = "SELECT COUNT(*) FROM laporan WHERE user_id=? AND status='Diproses'";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId); ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return 0;
    }

    public int getLaporanSelesai(int userId) {
        String sql = "SELECT COUNT(*) FROM laporan WHERE user_id=? AND status='Selesai'";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId); ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) { System.err.println(e.getMessage()); }
        return 0;
    }

    public boolean hapusLaporan(int id) {
        String sql = "DELETE FROM laporan WHERE id=?";
        try (Connection conn = KoneksiDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { return false; }
    }
}
