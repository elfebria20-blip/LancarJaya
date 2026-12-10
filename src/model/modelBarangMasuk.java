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
public class modelBarangMasuk {
    private String no_barang_masuk, tanggal_masuk, kode_barang, username, satuan, harga_beli, keterangan;
    int jumlah;
    
    public modelBarangMasuk(){
}
    //constructor
    public modelBarangMasuk(String no_barang_masuk, String tanggal_masuk, String kode_barang, String username, String satuan, String harga_beli, String keterangan, int jumlah) {
        this.no_barang_masuk = no_barang_masuk;
        this.tanggal_masuk = tanggal_masuk;
        this.kode_barang = kode_barang;
        this.username = username;
        this.satuan = satuan;
        this.harga_beli = harga_beli;
        this.keterangan = keterangan;
        this.jumlah = jumlah;
    }
    
    //setter dan getter

    public String getNo_barang_masuk() {
        return no_barang_masuk;
    }

    public void setNo_barang_masuk(String no_barang_masuk) {
        this.no_barang_masuk = no_barang_masuk;
    }

    public String getTanggal_masuk() {
        return tanggal_masuk;
    }

    public void setTanggal_masuk(String tanggal_masuk) {
        this.tanggal_masuk = tanggal_masuk;
    }

    public String getKode_barang() {
        return kode_barang;
    }

    public void setKode_barang(String kode_barang) {
        this.kode_barang = kode_barang;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public String getHarga_beli() {
        return harga_beli;
    }

    public void setHarga_beli(String harga_beli) {
        this.harga_beli = harga_beli;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    public boolean tambah() {
        String sql = "INSERT INTO barang_masuk "
                + "(no_barang_masuk, tanggal_masuk, kode_barang, username, "
                + "satuan, harga_beli, keterangan, jumlah) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, no_barang_masuk);
            ps.setString(2, tanggal_masuk);
            ps.setString(3, kode_barang);
            ps.setString(4, username);
            ps.setString(5, satuan);
            ps.setString(6, harga_beli);
            ps.setString(7, keterangan);
            ps.setInt(8, jumlah);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambah barang masuk: " + e.getMessage());
            return false;
        }
    }
    
    public boolean ubah() {
        String sql = "UPDATE barang_masuk SET "
                + "tanggal_masuk = ?, "
                + "kode_barang = ?, "
                + "username = ?, "
                + "satuan = ?, "
                + "harga_beli = ?, "
                + "keterangan = ?, "
                + "jumlah = ? "
                + "WHERE no_barang_masuk = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tanggal_masuk);
            ps.setString(2, kode_barang);
            ps.setString(3, username);
            ps.setString(4, satuan);
            ps.setString(5, harga_beli);
            ps.setString(6, keterangan);
            ps.setInt(7, jumlah);
            ps.setString(8, no_barang_masuk);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah barang masuk: " + e.getMessage());
            return false;
        }
    }
    
    public boolean hapus() {
        String sql = "DELETE FROM barang_masuk WHERE no_barang_masuk = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, no_barang_masuk);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus barang masuk: " + e.getMessage());
            return false;
        }
    }
    
    public List<modelBarangMasuk> tampilSemua() {
        List<modelBarangMasuk> daftar = new ArrayList<>();

        String sql = "SELECT * FROM barang_masuk ORDER BY tanggal_masuk DESC";

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                modelBarangMasuk barangMasuk = new modelBarangMasuk(
                        rs.getString("no_barang_masuk"),
                        rs.getString("tanggal_masuk"),
                        rs.getString("kode_barang"),
                        rs.getString("username"),
                        rs.getString("satuan"),
                        rs.getString("harga_beli"),
                        rs.getString("keterangan"),
                        rs.getInt("jumlah")
                );

                daftar.add(barangMasuk);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan barang masuk: " + e.getMessage());
        }

        return daftar;
    }
}
