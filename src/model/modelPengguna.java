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

    private String id_pengguna;
    private String username;
    private String nama_pengguna;
    private String password;
    private String peran;

    public modelPengguna() {
    }

    public modelPengguna(String id_pengguna, String username,
            String nama_pengguna, String password, String peran) {

        this.id_pengguna = id_pengguna;
        this.username = username;
        this.nama_pengguna = nama_pengguna;
        this.password = password;
        this.peran = peran;
    }

    // GETTER DAN SETTER
    public String getId_pengguna() {
        return id_pengguna;
    }

    public void setId_pengguna() {
        this.id_pengguna = UUID.randomUUID().toString();
    }

    public void setId_pengguna(String id_pengguna) {
        this.id_pengguna = id_pengguna;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNama_pengguna() {
        return nama_pengguna;
    }

    public void setNama_pengguna(String nama_pengguna) {
        this.nama_pengguna = nama_pengguna;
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

    // TAMBAH PENGGUNA
    public boolean tambah() {

        String sql = "INSERT INTO pengguna "
                + "(id_pengguna, username, nama_pengguna, "
                + "password, peran) "
                + "VALUES (?, ?, ?, MD5(?), ?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, id_pengguna);
                ps.setString(2, username);
                ps.setString(3, nama_pengguna);
                ps.setString(4, password);
                ps.setString(5, peran);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah pengguna: " + e.getMessage());
            return false;
        }
    }

    // UBAH PENGGUNA
    public boolean ubah() {

        String sql;

        if (password == null || password.isEmpty()) {

            sql = "UPDATE pengguna SET "
                    + "username = ?, "
                    + "nama_pengguna = ?, "
                    + "peran = ? "
                    + "WHERE id_pengguna = ?";

            try (Connection conn = koneksi.getConnection()) {

                if (conn == null) {
                    return false;
                }

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, username);
                    ps.setString(2, nama_pengguna);
                    ps.setString(3, peran);
                    ps.setString(4, id_pengguna);

                    return ps.executeUpdate() > 0;
                }

            } catch (SQLException e) {
                System.out.println("Gagal mengubah pengguna: " + e.getMessage());
                return false;
            }

        } else {

            sql = "UPDATE pengguna SET "
                    + "username = ?, "
                    + "nama_pengguna = ?, "
                    + "password = MD5(?), "
                    + "peran = ? "
                    + "WHERE id_pengguna = ?";

            try (Connection conn = koneksi.getConnection()) {

                if (conn == null) {
                    return false;
                }

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, username);
                    ps.setString(2, nama_pengguna);
                    ps.setString(3, password);
                    ps.setString(4, peran);
                    ps.setString(5, id_pengguna);

                    return ps.executeUpdate() > 0;
                }

            } catch (SQLException e) {
                System.out.println("Gagal mengubah pengguna: " + e.getMessage());
                return false;
            }
        }
    }

    // HAPUS PENGGUNA
    public boolean hapus() {

        String sql = "DELETE FROM pengguna WHERE id_pengguna = ?";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, id_pengguna);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus pengguna: " + e.getMessage());
            return false;
        }
    }

    // TAMPIL SEMUA PENGGUNA
    public List<modelPengguna> tampilSemua() {

        List<modelPengguna> daftar = new ArrayList<>();

        String sql = "SELECT * FROM pengguna ORDER BY nama_pengguna ASC";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelPengguna pengguna = new modelPengguna(
                            rs.getString("id_pengguna"),
                            rs.getString("username"),
                            rs.getString("nama_pengguna"),
                            rs.getString("password"),
                            rs.getString("peran")
                    );

                    daftar.add(pengguna);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan pengguna: " + e.getMessage());
        }

        return daftar;
    }

    public String getNamaPenggunaById(String idPengguna) {

        String sql = "SELECT nama_pengguna FROM pengguna "
                + "WHERE id_pengguna = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, idPengguna);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("nama_pengguna");
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil nama pengguna: "
                    + e.getMessage());
        }

        return "Tidak diketahui";
    }

    // LOGIN
    public boolean login() {

        String sql = "SELECT * FROM pengguna "
                + "WHERE username = ? "
                + "AND password = MD5(?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, username);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        this.id_pengguna = rs.getString("id_pengguna");
                        this.username = rs.getString("username");
                        this.nama_pengguna = rs.getString("nama_pengguna");
                        this.peran = rs.getString("peran");

                        return true;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Login gagal: " + e.getMessage());
        }

        return false;
    }

}
