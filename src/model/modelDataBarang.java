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
    private String status_barang;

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

    public String getStatus_barang() {
        return status_barang;
    }

    public void setStatus_barang(String status_barang) {
        this.status_barang = status_barang;
    }

    public boolean tambah(String idPengguna) {

        String sqlBarang = "INSERT INTO barang "
                + "(kode_barang, nama_barang, kode_kategori, satuan, "
                + "harga_beli, harga_jual, stok, stok_minimum) "
                + "SELECT ?, ?, kode_kategori, ?, ?, ?, ?, ? "
                + "FROM kategori WHERE nama_kategori = ?";

        String sqlRiwayat = "INSERT INTO riwayat_stok "
                + "(kode_barang, username, jenis_perubahan, jumlah, "
                + "stok_sebelum, stok_sesudah) "
                + "VALUES (?, ?, 'Penyesuaian', ?, 0, ?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            conn.setAutoCommit(false);

            try {
                // Simpan data barang
                try (PreparedStatement ps = conn.prepareStatement(sqlBarang)) {

                    ps.setString(1, kode_barang);
                    ps.setString(2, nama_barang);
                    ps.setString(3, satuan);
                    ps.setBigDecimal(4, harga_beli);
                    ps.setBigDecimal(5, harga_jual);
                    ps.setInt(6, stok);
                    ps.setInt(7, stok_minimum);
                    ps.setString(8, kategori);

                    int hasil = ps.executeUpdate();

                    if (hasil == 0) {
                        conn.rollback();
                        return false;
                    }
                }

                // Catat riwayat jika stok awal lebih dari 0
                if (stok > 0) {

                    try (PreparedStatement ps = conn.prepareStatement(sqlRiwayat)) {

                        ps.setString(1, kode_barang);
                        ps.setString(2, idPengguna);
                        ps.setInt(3, stok);
                        ps.setInt(4, stok);

                        ps.executeUpdate();
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah barang: " + e.getMessage());
            return false;
        }
    }

    public boolean ubah(String idPengguna) {

        String sqlAmbilStok
                = "SELECT stok FROM barang WHERE kode_barang = ? FOR UPDATE";

        String sqlUpdate = "UPDATE barang SET "
                + "nama_barang = ?, "
                + "kode_kategori = (SELECT kode_kategori FROM kategori "
                + "WHERE nama_kategori = ?), "
                + "satuan = ?, "
                + "harga_beli = ?, "
                + "harga_jual = ?, "
                + "stok = ?, "
                + "stok_minimum = ? "
                + "WHERE kode_barang = ?";

        String sqlRiwayat = "INSERT INTO riwayat_stok "
                + "(kode_barang, username, jenis_perubahan, jumlah, "
                + "stok_sebelum, stok_sesudah) "
                + "VALUES (?, ?, 'Penyesuaian', ?, ?, ?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return false;
            }

            conn.setAutoCommit(false);

            try {
                int stokSebelum;

                try (PreparedStatement ps = conn.prepareStatement(sqlAmbilStok)) {
                    ps.setString(1, kode_barang);

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            conn.rollback();
                            return false;
                        }

                        stokSebelum = rs.getInt("stok");
                    }
                }

                try (PreparedStatement ps = conn.prepareStatement(sqlUpdate)) {
                    ps.setString(1, nama_barang);
                    ps.setString(2, kategori);
                    ps.setString(3, satuan);
                    ps.setBigDecimal(4, harga_beli);
                    ps.setBigDecimal(5, harga_jual);
                    ps.setInt(6, stok);
                    ps.setInt(7, stok_minimum);
                    ps.setString(8, kode_barang);

                    ps.executeUpdate();
                }

                if (stok != stokSebelum) {
                    try (PreparedStatement ps = conn.prepareStatement(sqlRiwayat)) {
                        ps.setString(1, kode_barang);
                        ps.setString(2, idPengguna);
                        ps.setInt(3, Math.abs(stok - stokSebelum));
                        ps.setInt(4, stokSebelum);
                        ps.setInt(5, stok);

                        ps.executeUpdate();
                    }
                }

                conn.commit();
                return true;

            } catch (SQLException e) {
                conn.rollback();
                throw e;

            } finally {
                conn.setAutoCommit(true);
            }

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

    public boolean ubahStatus(String status) {
        String sql = "UPDATE barang SET status_barang = ? WHERE kode_barang = ?";
        Connection conn = koneksi.getConnection();

        if (conn == null) {
            return false;
        }

        try (Connection c = conn; PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setString(2, kode_barang);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah status barang: " + e.getMessage());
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

            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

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

                    barang.setStatus_barang(rs.getString("status_barang"));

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

                        barang.setStatus_barang(rs.getString("status_barang"));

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

        String sql = "SELECT nama_kategori FROM kategori "
                + "WHERE status_kategori = 'Aktif' "
                + "ORDER BY nama_kategori ASC";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftarKategori.add(rs.getString("nama_kategori"));
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan kategori: " + e.getMessage());
        }

        return daftarKategori;
    }

    public List<String> tampilSemuaKategori() {
        List<String> daftarKategori = new ArrayList<>();

        String sql = "SELECT nama_kategori FROM kategori "
                + "ORDER BY nama_kategori ASC";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                daftarKategori.add(rs.getString("nama_kategori"));
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan semua kategori: " + e.getMessage());
        }

        return daftarKategori;
    }

    public modelDataBarang cariByKode(String kode) {
        String sql = "SELECT b.*, k.nama_kategori "
                + "FROM barang b "
                + "JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                + "WHERE b.kode_barang = ?";

        try (Connection conn = koneksi.getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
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

                    barang.setStatus_barang(rs.getString("status_barang"));

                    return barang;
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari barang: " + e.getMessage());
        }

        return null;
    }
}
