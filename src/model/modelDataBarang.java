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
public class modelDataBarang {
    private String kodeBarang, kodeKategori, namaKategori, namaBarang, satuan;
    private double hargaBeli, hargaJual;
    private int stok, stokMinimum;

    public modelDataBarang() {
    }

    public modelDataBarang(String kodeBarang, String kodeKategori, String namaKategori,
                           String namaBarang, String satuan, double hargaBeli,
                           double hargaJual, int stok, int stokMinimum) {
        this.kodeBarang = kodeBarang;
        this.kodeKategori = kodeKategori;
        this.namaKategori = namaKategori;
        this.namaBarang = namaBarang;
        this.satuan = satuan;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        this.stok = stok;
        this.stokMinimum = stokMinimum;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public void setKodeBarang(String kodeBarang) {
        this.kodeBarang = kodeBarang;
    }

    public String getKodeKategori() {
        return kodeKategori;
    }

    public void setKodeKategori(String kodeKategori) {
        this.kodeKategori = kodeKategori;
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

    public int getStokMinimum() {
        return stokMinimum;
    }

    public void setStokMinimum(int stokMinimum) {
        this.stokMinimum = stokMinimum;
    }

    public List<modelDataBarang> getAllBarang() {
        List<modelDataBarang> list = new ArrayList<>();
        String sql = "SELECT b.kode_barang, b.kode_kategori, k.nama_kategori, "
                   + "b.nama_barang, b.satuan, b.harga_beli, b.harga_jual, b.stok, b.stok_minimum "
                   + "FROM barang b "
                   + "LEFT JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                   + "ORDER BY b.kode_barang ASC";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new modelDataBarang(
                    rs.getString("kode_barang"),
                    rs.getString("kode_kategori"),
                    rs.getString("nama_kategori"),
                    rs.getString("nama_barang"),
                    rs.getString("satuan"),
                    rs.getDouble("harga_beli"),
                    rs.getDouble("harga_jual"),
                    rs.getInt("stok"),
                    rs.getInt("stok_minimum")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data barang: " + e.getMessage());
        }
        return list;
    }

    public List<modelDataBarang> cariBarang(String keyword) {
        List<modelDataBarang> list = new ArrayList<>();
        String sql = "SELECT b.kode_barang, b.kode_kategori, k.nama_kategori, "
                   + "b.nama_barang, b.satuan, b.harga_beli, b.harga_jual, b.stok, b.stok_minimum "
                   + "FROM barang b "
                   + "LEFT JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                   + "WHERE b.kode_barang LIKE ? OR b.nama_barang LIKE ? "
                   + "ORDER BY b.kode_barang ASC";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new modelDataBarang(
                        rs.getString("kode_barang"),
                        rs.getString("kode_kategori"),
                        rs.getString("nama_kategori"),
                        rs.getString("nama_barang"),
                        rs.getString("satuan"),
                        rs.getDouble("harga_beli"),
                        rs.getDouble("harga_jual"),
                        rs.getInt("stok"),
                        rs.getInt("stok_minimum")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari data barang: " + e.getMessage());
        }
        return list;
    }

    public boolean tambahBarang(modelDataBarang b) {
        String sql = "INSERT INTO barang (kode_barang, kode_kategori, nama_barang, satuan, harga_beli, harga_jual, stok, stok_minimum) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getKodeBarang());
            ps.setString(2, b.getKodeKategori());
            ps.setString(3, b.getNamaBarang());
            ps.setString(4, b.getSatuan());
            ps.setDouble(5, b.getHargaBeli());
            ps.setDouble(6, b.getHargaJual());
            ps.setInt(7, b.getStok());
            ps.setInt(8, b.getStokMinimum());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah barang: " + e.getMessage());
            return false;
        }
    }

    public boolean updateBarang(modelDataBarang b) {
        String sql = "UPDATE barang SET kode_kategori = ?, nama_barang = ?, satuan = ?, "
                   + "harga_beli = ?, harga_jual = ?, stok = ?, stok_minimum = ? WHERE kode_barang = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, b.getKodeKategori());
            ps.setString(2, b.getNamaBarang());
            ps.setString(3, b.getSatuan());
            ps.setDouble(4, b.getHargaBeli());
            ps.setDouble(5, b.getHargaJual());
            ps.setInt(6, b.getStok());
            ps.setInt(7, b.getStokMinimum());
            ps.setString(8, b.getKodeBarang());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengubah data barang: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusBarang(String kodeBarang) {
        String sql = "DELETE FROM barang WHERE kode_barang = ?";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kodeBarang);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus barang: " + e.getMessage());
            return false;
        }
    }
    
    public String generateKodeBarang() {
        String prefix = "BRG";
        int angkaTerbesar = 0;
        String sql = "SELECT kode_barang FROM barang WHERE kode_barang LIKE 'BRG%'";

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String kode = rs.getString("kode_barang");
                if (kode != null && kode.startsWith(prefix)) {
                    String bagianAngka = kode.substring(prefix.length()).replaceAll("[^0-9]", "");
                    if (!bagianAngka.isEmpty()) {
                        int angka = Integer.parseInt(bagianAngka);
                        if (angka > angkaTerbesar) {
                            angkaTerbesar = angka;
                        }
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Gagal membuat kode barang otomatis: " + e.getMessage());
        }

        return String.format("%s%03d", prefix, angkaTerbesar + 1);
    }
}