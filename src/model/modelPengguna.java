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
/**
 *
 * @author macproi52019
 */
public class modelPengguna {
    public String idPengguna;
    public String username;
    public String namaPengguna;
    public String password;
    public String peran;

    public modelPengguna() {
    }

    public modelPengguna(String idPengguna, String username, String namaPengguna, String password, String peran) {
        this.idPengguna = idPengguna;
        this.username = username;
        this.namaPengguna = namaPengguna;
        this.password = password;
        this.peran = peran;
    }

    public String getIdPengguna() {
        return idPengguna;
    }

    public void setIdPengguna(String idPengguna) {
        this.idPengguna = idPengguna;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNamaPengguna() {
        return namaPengguna;
    }

    public void setNamaPengguna(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPeran() {
        return peran;
    }

    public void setPeran(String peran) {
        this.peran = peran;
    }
    
    }
}
    public String generateIdOtomatis() {
    String sql = "SELECT id_pengguna FROM pengguna ORDER BY id_pengguna DESC LIMIT 1";
    int nomorBerikutnya = 1;

    try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        if (rs.next()) {
            String terakhir = rs.getString("id_pengguna");
            if (terakhir != null) {
                String angkaSaja = terakhir.replaceAll("\\D+", "");
                if (!angkaSaja.isEmpty()) {
                    nomorBerikutnya = Integer.parseInt(angkaSaja) + 1;
                }
            }
        }
    } catch (SQLException e) {
        System.err.println("Gagal generate ID pengguna: " + e.getMessage());
    }

    return String.format("USR%02d", nomorBerikutnya);
}

    public boolean Tambah() {
        String sql = "INSERT INTO pengguna (id_pengguna, username, nama_pengguna, password, peran) "
                   + "VALUES (?, ?, ?, md5(?), ?)";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idPengguna);
            ps.setString(2, username);
            ps.setString(3, namaPengguna);
            ps.setString(4, password);
            ps.setString(5, peran);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah pengguna: " + e.getMessage());
            return false;
        }
    }

    public modelPengguna login() {
        String sql = "SELECT id_pengguna, username, nama_pengguna, password, peran "
                   + "FROM pengguna WHERE username = ? AND password = md5(?)";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new modelPengguna(
                        rs.getString("id_pengguna"),
                        rs.getString("username"),
                        rs.getString("nama_pengguna"),
                        rs.getString("password"),
                        rs.getString("peran")
                    );
                }
                return null;
            }
        } catch (SQLException e) {
            System.err.println("Gagal login pengguna: " + e.getMessage());
            return null;
        }
    }

    public boolean ubah() {
        boolean gantiPassword = (password != null && !password.isEmpty());
        String sql = gantiPassword
                ? "UPDATE pengguna SET username = ?, nama_pengguna = ?, password = md5(?), peran = ? WHERE id_pengguna = ?"
                : "UPDATE pengguna SET username = ?, nama_pengguna = ?, peran = ? WHERE id_pengguna = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, namaPengguna);

            if (gantiPassword) {
                ps.setString(3, password);
                ps.setString(4, peran);
                ps.setString(5, idPengguna);
            } else {
                ps.setString(3, peran);
                ps.setString(4, idPengguna);
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah pengguna: " + e.getMessage());
            return false;
        }
    }

    public boolean hapus() {
        String sql = "DELETE FROM pengguna WHERE id_pengguna = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idPengguna);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus pengguna: " + e.getMessage());
            return false;
        }
    }

    public List<modelPengguna> tampilSemua() {
        List<modelPengguna> daftar = new ArrayList<>();
        String sql = "SELECT id_pengguna, username, nama_pengguna, password, peran "
                   + "FROM pengguna ORDER BY id_pengguna ASC";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftar.add(new modelPengguna(
                    rs.getString("id_pengguna"),
                    rs.getString("username"),
                    rs.getString("nama_pengguna"),
                    rs.getString("password"),
                    rs.getString("peran")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal menampilkan pengguna: " + e.getMessage());
        }

        return daftar;
