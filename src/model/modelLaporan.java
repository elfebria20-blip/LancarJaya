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
public class modelLaporan {

    // Mengambil nama kolom sesuai jenis laporan
    public String[] getKolom(String jenis) {

        if (jenis.equals("Penjualan")) {
            return new String[]{
                "Tanggal",
                "No. Transaksi",
                "Nama Kasir",
                "Metode Pembayaran",
                "Total Belanja"
            };

        } else if (jenis.equals("Stok")) {
            return new String[]{
                "Tanggal",
                "Kode Barang",
                "Nama Barang",
                "Jenis Perubahan",
                "Jumlah",
                "Stok Sebelum",
                "Stok Sesudah"
            };

        } else {
            return new String[]{
                "Tanggal",
                "No. Barang Masuk",
                "Nama Barang",
                "Jumlah",
                "Satuan",
                "Harga Beli",
                "Total Modal",
                "Pengguna"
            };
        }
    }

    // Mengambil rincian laporan berdasarkan tanggal dan jenis
    public List<Object[]> rincian(
            String tanggal, String jenis, String metode) {

        List<Object[]> daftar = new ArrayList<>();
        String sql = "";

        if (jenis.equals("Penjualan")) {

            sql = "SELECT t.tanggal_transaksi, "
                    + "t.no_transaksi, "
                    + "p.nama_pengguna, "
                    + "t.metode_pembayaran, "
                    + "t.total_belanja "
                    + "FROM transaksi t "
                    + "LEFT JOIN pengguna p "
                    + "ON p.id_pengguna = t.username "
                    + "WHERE DATE(t.tanggal_transaksi) = ? "
                    + "AND t.status_transaksi = 'Selesai' "
                    + "AND (? = 'Semua' OR t.metode_pembayaran = ?) "
                    + "ORDER BY t.tanggal_transaksi ASC";

        } else if (jenis.equals("Stok")) {

            sql = "SELECT r.tanggal_perubahan, "
                    + "r.kode_barang, "
                    + "b.nama_barang, "
                    + "r.jenis_perubahan, "
                    + "r.jumlah, "
                    + "r.stok_sebelum, "
                    + "r.stok_sesudah "
                    + "FROM riwayat_stok r "
                    + "JOIN barang b "
                    + "ON b.kode_barang = r.kode_barang "
                    + "WHERE DATE(r.tanggal_perubahan) = ? "
                    + "ORDER BY r.tanggal_perubahan ASC";

        } else if (jenis.equals("Barang Masuk")) {

            sql = "SELECT bm.tanggal_masuk, "
                    + "bm.no_barang_masuk, "
                    + "b.nama_barang, "
                    + "bm.jumlah, "
                    + "bm.satuan, "
                    + "bm.harga_beli, "
                    + "(bm.jumlah * bm.harga_beli) AS total_modal, "
                    + "bm.username "
                    + "FROM barang_masuk bm "
                    + "JOIN barang b "
                    + "ON b.kode_barang = bm.kode_barang "
                    + "WHERE DATE(bm.tanggal_masuk) = ? "
                    + "ORDER BY bm.tanggal_masuk ASC";

        } else {
            return daftar;
        }

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tanggal);

            if (jenis.equals("Penjualan")) {
                ps.setString(2, metode);
                ps.setString(3, metode);
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    if (jenis.equals("Penjualan")) {

                        daftar.add(new Object[]{
                            rs.getTimestamp(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getBigDecimal(5)
                        });

                    } else if (jenis.equals("Stok")) {

                        daftar.add(new Object[]{
                            rs.getTimestamp(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getString(4),
                            rs.getInt(5),
                            rs.getInt(6),
                            rs.getInt(7)
                        });

                    } else {

                        daftar.add(new Object[]{
                            rs.getTimestamp(1),
                            rs.getString(2),
                            rs.getString(3),
                            rs.getInt(4),
                            rs.getString(5),
                            rs.getBigDecimal(6),
                            rs.getBigDecimal(7),
                            rs.getString(8)
                        });
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal mengambil laporan: " + e.getMessage()
            );
        }

        return daftar;
    }

    // Mengambil total pemasukan dan pengeluaran
    public Object[] total(
            String tanggal, String jenis, String metode) {

        Object[] hasil = {
            0.0,
            0.0
        };

        String sql = "";

        if (jenis.equals("Penjualan")) {

            sql = "SELECT "
                    + "COALESCE(SUM(total_belanja), 0) AS pemasukan, "
                    + "0 AS pengeluaran "
                    + "FROM transaksi "
                    + "WHERE DATE(tanggal_transaksi) = ? "
                    + "AND status_transaksi = 'Selesai' "
                    + "AND (? = 'Semua' OR metode_pembayaran = ?)";

        } else if (jenis.equals("Barang Masuk")) {

            sql = "SELECT "
                    + "0 AS pemasukan, "
                    + "COALESCE(SUM(jumlah * harga_beli), 0) "
                    + "AS pengeluaran "
                    + "FROM barang_masuk "
                    + "WHERE DATE(tanggal_masuk) = ?";

        } else if (jenis.equals("Stok")) {

            sql = "SELECT "
                    + "COALESCE(SUM(CASE "
                    + "WHEN jenis_perubahan = 'Barang Masuk' "
                    + "THEN jumlah ELSE 0 END), 0) AS pemasukan, "
                    + "COALESCE(SUM(CASE "
                    + "WHEN jenis_perubahan = 'Penjualan' "
                    + "THEN jumlah ELSE 0 END), 0) AS pengeluaran "
                    + "FROM riwayat_stok "
                    + "WHERE DATE(tanggal_perubahan) = ?";

        } else {
            return hasil;
        }

        try (Connection conn = koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, tanggal);

            if (jenis.equals("Penjualan")) {
                ps.setString(2, metode);
                ps.setString(3, metode);
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    hasil[0] = rs.getBigDecimal("pemasukan");
                    hasil[1] = rs.getBigDecimal("pengeluaran");
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal menghitung total: " + e.getMessage()
            );
        }

        return hasil;
    }

}