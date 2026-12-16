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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
/**
 *
 * @author macproi52019
 */
public class modelBarangMasuk {

    private String no_barang_masuk;
    private Date tanggal_masuk;
    private String kode_barang;
    private String username;
    private int jumlah;
    private String satuan;
    private java.math.BigDecimal harga_beli;
    private String keterangan;

    public modelBarangMasuk() {
    }

    public modelBarangMasuk(String no_barang_masuk, Date tanggal_masuk,
            String kode_barang, String username, int jumlah,
            String satuan, java.math.BigDecimal harga_beli,
            String keterangan) {

        this.no_barang_masuk = no_barang_masuk;
        this.tanggal_masuk = tanggal_masuk;
        this.kode_barang = kode_barang;
        this.username = username;
        this.jumlah = jumlah;
        this.satuan = satuan;
        this.harga_beli = harga_beli;
        this.keterangan = keterangan;
    }

    // GETTER DAN SETTER

    public String getNo_barang_masuk() {
        return no_barang_masuk;
    }

    public Date getTanggal_masuk() {
        return tanggal_masuk;
    }

    public void setTanggal_masuk(Date tanggal_masuk) {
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

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public java.math.BigDecimal getHarga_beli() {
        return harga_beli;
    }

    public void setHarga_beli(java.math.BigDecimal harga_beli) {
        this.harga_beli = harga_beli;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // TAMBAH BARANG MASUK

    public boolean tambah() {

        String sql = "INSERT INTO barang_masuk "
                + "(no_barang_masuk, tanggal_masuk, kode_barang, "
                + "username, jumlah, satuan, harga_beli, keterangan) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                // Nomor barang masuk otomatis
                String nomor = "BM" + System.currentTimeMillis();

                ps.setString(1, nomor);
                ps.setTimestamp(2, new Timestamp(tanggal_masuk.getTime()));
                ps.setString(3, kode_barang);

                // Kolom username pada database merujuk ke id_pengguna
                ps.setString(4, username);

                ps.setInt(5, jumlah);
                ps.setString(6, satuan);
                ps.setBigDecimal(7, harga_beli);
                ps.setString(8, keterangan);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah barang masuk: "
                    + e.getMessage());
            return false;
        }
    }

    // TAMPIL RIWAYAT BARANG MASUK

    public List<modelBarangMasuk> tampilSemua() {

        List<modelBarangMasuk> daftar = new ArrayList<>();

        String sql = "SELECT bm.*, b.nama_barang "
                + "FROM barang_masuk bm "
                + "JOIN barang b ON bm.kode_barang = b.kode_barang "
                + "ORDER BY bm.tanggal_masuk DESC";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelBarangMasuk barang = new modelBarangMasuk(
                            rs.getString("no_barang_masuk"),
                            rs.getTimestamp("tanggal_masuk"),
                            rs.getString("kode_barang"),
                            rs.getString("username"),
                            rs.getInt("jumlah"),
                            rs.getString("satuan"),
                            rs.getBigDecimal("harga_beli"),
                            rs.getString("keterangan")
                    );

                    daftar.add(barang);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan barang masuk: "
                    + e.getMessage());
        }

        return daftar;
    }
    
   
}
