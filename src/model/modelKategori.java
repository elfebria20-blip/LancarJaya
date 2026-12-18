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
public class modelKategori {

    private String kode_kategori, nama_kategori;
    private String status_kategori = "Aktif";

    public modelKategori() {
    }

    public modelKategori(String kode_kategori, String nama_kategori,
            String status_kategori) {
        this.kode_kategori = kode_kategori;
        this.nama_kategori = nama_kategori;
        this.status_kategori = status_kategori;
    }

    public String getKode_kategori() {
        return kode_kategori;
    }

    public void setKode_kategori() {
        this.kode_kategori = UUID.randomUUID().toString();
    }

    public String getNama_kategori() {
        return nama_kategori;
    }

    public void setNama_kategori(String nama_kategori) {
        this.nama_kategori = nama_kategori;
    }

    public String getStatus_kategori() {
        return status_kategori;
    }

    public void setStatus_kategori(String status_kategori) {
        this.status_kategori = status_kategori;
    }

    public boolean tambah() {
        String sql = "INSERT INTO kategori "
                + "(kode_kategori, nama_kategori) "
                + "VALUES (?, ?)";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode_kategori);
            ps.setString(2, nama_kategori);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah() {
        String sql = "UPDATE kategori SET "
                + "nama_kategori = ? "
                + "WHERE kode_kategori = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nama_kategori);
            ps.setString(2, kode_kategori);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah kategori: " + e.getMessage());
            return false;
        }
    }

    public boolean ubahStatus(String status) {
        String sql = "UPDATE kategori SET status_kategori = ? "
                + "WHERE kode_kategori = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, kode_kategori);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah status kategori: "
                    + e.getMessage());
            return false;
        }
    }

    public List<modelKategori> tampilSemua() {
        List<modelKategori> daftar = new ArrayList<>();

        String sql = "SELECT * FROM kategori ORDER BY nama_kategori ASC";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                modelKategori kategori = new modelKategori(
                        rs.getString("kode_kategori"),
                        rs.getString("nama_kategori"),
                        rs.getString("status_kategori")
                );

                daftar.add(kategori);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan kategori: " + e.getMessage());
        }

        return daftar;
    }

}
