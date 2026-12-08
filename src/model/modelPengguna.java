/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author macproi52019
 */
public class modelPengguna {
    public String namaLengkap, username, passwordHash, role;
    public int idUser, statusAktif;
    
    public modelPengguna() {
    }
    
    public modelPengguna(int idUser, String namaLengkap, String username, String passwordHash, String role, int statusAktif) {
        this.idUser = idUser;
        this.namaLengkap = namaLengkap;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.statusAktif = statusAktif;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public int getStatusAktif() {
        return statusAktif;
    }

    public void setStatusAktif(int statusAktif) {
        this.statusAktif = statusAktif;
    }
    
    public modelPengguna login(String username, String passwordHash) {
        String sql = "SELECT * FROM pengguna WHERE username = ? AND password_hash = ? AND status_aktif = 1";
        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, passwordHash);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new modelPengguna(
                        rs.getInt("id_user"),
                        rs.getString("nama_lengkap"),
                        rs.getString("username"),
                        rs.getString("password_hash"),
                        rs.getString("role"),
                        rs.getInt("status_aktif")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal login pengguna: " + e.getMessage());
        }
        return null;
    }
    
    public List<modelPengguna> getPengguna() {
        List<modelPengguna> list = new ArrayList<>();
        String sql = "SELECT * FROM pengguna ORDER BY id_user ASC";
        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelPengguna p = new modelPengguna(
                    rs.getInt("id_user"),
                    rs.getString("nama_lengkap"),
                    rs.getString("username"),
                    rs.getString("password_hash"),
                    rs.getString("role"),
                    rs.getInt("status_aktif")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data pengguna: " + e.getMessage());
        }
        return list;
    }
    
    public boolean tambahPengguna(modelPengguna p) {
        String sql = "INSERT INTO pengguna (nama_lengkap, username, password_hash, role, status_aktif) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaLengkap());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getPasswordHash());
            ps.setString(4, p.getRole());
            ps.setInt(5, p.getStatusAktif());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah pengguna: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updatePengguna(modelPengguna p) {
        String sql = "UPDATE pengguna SET nama_lengkap = ?, username = ?, password_hash = ?, role = ?, status_aktif = ? WHERE id_user = ?";
        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getNamaLengkap());
            ps.setString(2, p.getUsername());
            ps.setString(3, p.getPasswordHash());
            ps.setString(4, p.getRole());
            ps.setInt(5, p.getStatusAktif());
            ps.setInt(6, p.getIdUser());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data pengguna: " + e.getMessage());
            return false;
        }
    }
    
    public boolean hapusPengguna(int idUser) {
        String sql = "DELETE FROM pengguna WHERE id_user = ?";
        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus pengguna: " + e.getMessage());
            return false;
        }
    }
}
