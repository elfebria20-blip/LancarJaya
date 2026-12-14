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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author macproi52019
 */
public class modelDataBarang {
    private String kode_barang;
    private String nama_barang;
    private String kategori;
    private String satuan;
    private BigDecimal harga_beli;
    private BigDecimal harga_jual;
    private int stok;
    private int stok_minimum;

    public modelDataBarang() {
    }

    public modelDataBarang(String kode_barang, String nama_barang,
            String kategori, String satuan, BigDecimal harga_beli,
            BigDecimal harga_jual, int stok, int stok_minimum) {

        this.kode_barang = kode_barang;
        this.nama_barang = nama_barang;
        this.kategori = kategori;
        this.satuan = satuan;
        this.harga_beli = harga_beli;
        this.harga_jual = harga_jual;
        this.stok = stok;
        this.stok_minimum = stok_minimum;
    }

    // GETTER DAN SETTER

    public String getKode_barang() {
        return kode_barang;
    }

    public void setKode_barang(String kode_barang) {
        this.kode_barang = kode_barang;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public void setNama_barang(String nama_barang) {
        this.nama_barang = nama_barang;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public BigDecimal getHarga_beli() {
        return harga_beli;
    }

    public void setHarga_beli(BigDecimal harga_beli) {
        this.harga_beli = harga_beli;
    }

    public BigDecimal getHarga_jual() {
        return harga_jual;
    }

    public void setHarga_jual(BigDecimal harga_jual) {
        this.harga_jual = harga_jual;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public int getStok_minimum() {
        return stok_minimum;
    }

    public void setStok_minimum(int stok_minimum) {
        this.stok_minimum = stok_minimum;
    }

    // TAMBAH BARANG

    public boolean tambah() {

        String sql = "INSERT INTO barang "
                + "(kode_barang, nama_barang, kode_kategori, satuan, "
                + "harga_beli, harga_jual, stok, stok_minimum) "
                + "SELECT ?, ?, kode_kategori, ?, ?, ?, ?, ? "
                + "FROM kategori WHERE nama_kategori = ?";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, kode_barang);
                ps.setString(2, nama_barang);
                ps.setString(3, satuan);
                ps.setBigDecimal(4, harga_beli);
                ps.setBigDecimal(5, harga_jual);
                ps.setInt(6, stok);
                ps.setInt(7, stok_minimum);
                ps.setString(8, kategori);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah barang: " + e.getMessage());
            return false;
        }
    }

    // UBAH BARANG

    public boolean ubah() {
    String sql = "UPDATE barang SET "
            + "nama_barang = ?, "
            + "kode_kategori = (SELECT kode_kategori FROM kategori "
            + "WHERE nama_kategori = ?), "
            + "satuan = ?, "
            + "harga_beli = ?, "
            + "harga_jual = ?, "
            + "stok_minimum = ? "
            + "WHERE kode_barang = ?";

    try (Connection conn = koneksi.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setString(1, nama_barang);
        pst.setString(2, kategori);
        pst.setString(3, satuan);
        pst.setBigDecimal(4, harga_beli);
        pst.setBigDecimal(5, harga_jual);
        pst.setInt(6, stok_minimum);
        pst.setString(7, kode_barang);

        return pst.executeUpdate() > 0;

    } catch (SQLException e) {
        System.out.println("Gagal mengubah data barang: " + e.getMessage());
        return false;
    }
}
    // HAPUS BARANG

    public boolean hapus() {

        String sql = "DELETE FROM barang WHERE kode_barang = ?";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, kode_barang);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus barang: " + e.getMessage());
            return false;
        }
    }

    // TAMPIL SEMUA BARANG

    public List<modelDataBarang> tampilSemua() {

        List<modelDataBarang> daftar = new ArrayList<>();

        String sql = "SELECT b.*, k.nama_kategori "
                + "FROM barang b "
                + "JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                + "ORDER BY b.nama_barang ASC";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    modelDataBarang barang = new modelDataBarang(
                            rs.getString("kode_barang"),
                            rs.getString("nama_barang"),
                            rs.getString("nama_kategori"),
                            rs.getString("satuan"),
                            rs.getBigDecimal("harga_beli"),
                            rs.getBigDecimal("harga_jual"),
                            rs.getInt("stok"),
                            rs.getInt("stok_minimum")
                    );

                    daftar.add(barang);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan barang: " + e.getMessage());
        }

        return daftar;
    }

    // CARI BARANG

    public List<modelDataBarang> cari(String keyword) {

        List<modelDataBarang> daftar = new ArrayList<>();

        String sql = "SELECT b.*, k.nama_kategori "
                + "FROM barang b "
                + "JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                + "WHERE b.kode_barang LIKE ? "
                + "OR b.nama_barang LIKE ? "
                + "ORDER BY b.nama_barang ASC";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftar;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        modelDataBarang barang = new modelDataBarang(
                                rs.getString("kode_barang"),
                                rs.getString("nama_barang"),
                                rs.getString("nama_kategori"),
                                rs.getString("satuan"),
                                rs.getBigDecimal("harga_beli"),
                                rs.getBigDecimal("harga_jual"),
                                rs.getInt("stok"),
                                rs.getInt("stok_minimum")
                        );

                        daftar.add(barang);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari barang: " + e.getMessage());
        }

        return daftar;
    }
    
    public List<String> tampilKategori() {
    List<String> daftarKategori = new ArrayList<>();

    String sql = "SELECT nama_kategori FROM kategori ORDER BY nama_kategori ASC";

    try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            daftarKategori.add(rs.getString("nama_kategori"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return daftarKategori;
}
    
    public modelDataBarang cariByKode(String kode) {
    String sql = "SELECT b.*, k.nama_kategori "
            + "FROM barang b "
            + "JOIN kategori k ON b.kode_kategori = k.kode_kategori "
            + "WHERE b.kode_barang = ?";

    try (Connection conn = koneksi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, kode);

        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return new modelDataBarang(
                        rs.getString("kode_barang"),
                        rs.getString("nama_barang"),
                        rs.getString("nama_kategori"),
                        rs.getString("satuan"),
                        rs.getBigDecimal("harga_beli"),
                        rs.getBigDecimal("harga_jual"),
                        rs.getInt("stok"),
                        rs.getInt("stok_minimum")
                );
            }
        }

    } catch (SQLException e) {
        System.out.println("Gagal mencari barang: " + e.getMessage());
    }

    return null;
}
}
