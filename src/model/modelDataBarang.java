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
public class modelDataBarang {
    private String kodeBarang, idKategori, namaKategori, namaBarang, satuan;
    private double hargaBeli, hargaJual;
    private int stok;
    
    public modelDataBarang() {
    }
    
    public modelDataBarang(String kodeBarang, String idKategori, String namaKategori,
                           String namaBarang, String satuan, double hargaBeli,
                           double hargaJual, int stok) {
        this.kodeBarang = kodeBarang;
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.namaBarang = namaBarang;
        this.satuan = satuan;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        this.stok = stok;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public String getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(String idKategori) {
        this.idKategori = idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public double getHargaBeli() {
        return hargaBeli;
    }

    public void setHargaBeli(double hargaBeli) {
        this.hargaBeli = hargaBeli;
    }

    public double getHargaJual() {
        return hargaJual;
    }

    public void setHargaJual(double hargaJual) {
        this.hargaJual = hargaJual;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
    
    public List<modelDataBarang> getAllBarang() {
        List<modelDataBarang> list = new ArrayList<>();
        String sql = "SELECT p.kode_barang, p.id_kategori, k.nama_kategori, "
                   + "p.nama_barang, p.satuan, p.harga_beli, p.harga_jual, p.stok "
                   + "FROM produk p "
                   + "LEFT JOIN kategori k ON p.id_kategori = k.id_kategori "
                   + "ORDER BY p.kode_barang ASC";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new modelDataBarang(
                    rs.getString("kode_barang"),
                    rs.getString("id_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("nama_barang"),
                    rs.getString("satuan"),
                    rs.getDouble("harga_beli"),
                    rs.getDouble("harga_jual"),
                    rs.getInt("stok")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data barang: " + e.getMessage());
        }
        return list;
    }
    
    public List<modelDataBarang> cariBarang(String keyword) {
        List<modelDataBarang> list = new ArrayList<>();
        String sql = "SELECT p.kode_barang, p.id_kategori, k.nama_kategori, "
                   + "p.nama_barang, p.satuan, p.harga_beli, p.harga_jual, p.stok "
                   + "FROM produk p "
                   + "LEFT JOIN kategori k ON p.id_kategori = k.id_kategori "
                   + "WHERE p.kode_barang LIKE ? OR p.nama_barang LIKE ? "
                   + "ORDER BY p.kode_barang ASC";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new modelDataBarang(
                        rs.getString("kode_barang"),
                        rs.getString("id_kategori"),
                        rs.getString("nama_kategori"),
                        rs.getString("nama_barang"),
                        rs.getString("satuan"),
                        rs.getDouble("harga_beli"),
                        rs.getDouble("harga_jual"),
                        rs.getInt("stok")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data barang: " + e.getMessage());
        }
        return list;
    }
    
    public boolean tambahBarang(modelDataBarang b) {
        String sql = "INSERT INTO produk (kode_barang, id_kategori, nama_barang, satuan, harga_beli, harga_jual, stok) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getKodeBarang());
            ps.setString(2, b.getIdKategori());
            ps.setString(3, b.getNamaBarang());
            ps.setString(4, b.getSatuan());
            ps.setDouble(5, b.getHargaBeli());
            ps.setDouble(6, b.getHargaJual());
            ps.setInt(7, b.getStok());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah barang: " + e.getMessage());
            return false;
        }
    }
    
    public boolean updateBarang(modelDataBarang b) {
        String sql = "UPDATE produk SET id_kategori = ?, nama_barang = ?, satuan = ?, "
                   + "harga_beli = ?, harga_jual = ?, stok = ? WHERE kode_barang = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getIdKategori());
            ps.setString(2, b.getNamaBarang());
            ps.setString(3, b.getSatuan());
            ps.setDouble(4, b.getHargaBeli());
            ps.setDouble(5, b.getHargaJual());
            ps.setInt(6, b.getStok());
            ps.setString(7, b.getKodeBarang());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data barang: " + e.getMessage());
            return false;
        }
    }
    
    public boolean hapusBarang(String kodeBarang) {
        String sql = "DELETE FROM produk WHERE kode_barang = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeBarang);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus barang: " + e.getMessage());
            return false;
        }
    }
}
