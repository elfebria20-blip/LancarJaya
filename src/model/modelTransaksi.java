/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.util.List;


/**
 *
 * @author macproi52019
 */
public class modelTransaksi {

    private Connection conn;

    public modelTransaksi() {
        conn = koneksi.getConnection();
    }

    // Menyimpan data transaksi
    public boolean simpanTransaksi(
            String noTransaksi,
            String username,
            BigDecimal totalBelanja,
            String metodePembayaran,
            BigDecimal uangDibayar,
            BigDecimal kembalian,
            List<Object[]> keranjang) {

        String sqlTransaksi = "INSERT INTO transaksi "
                + "(no_transaksi, username, total_belanja, "
                + "metode_pembayaran, uang_dibayar, kembalian) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String sqlDetail = "INSERT INTO detail_transaksi "
                + "(no_transaksi, kode_barang, jumlah, "
                + "harga_satuan, subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";

        try {
            conn.setAutoCommit(false);

            // Simpan transaksi utama
            try (PreparedStatement ps = conn.prepareStatement(sqlTransaksi)) {

                ps.setString(1, noTransaksi);
                ps.setString(2, username);
                ps.setBigDecimal(3, totalBelanja);
                ps.setString(4, metodePembayaran);
                ps.setBigDecimal(5, uangDibayar);
                ps.setBigDecimal(6, kembalian);

                ps.executeUpdate();
            }

            // Simpan detail barang
            try (PreparedStatement ps = conn.prepareStatement(sqlDetail)) {

                for (Object[] item : keranjang) {

                    ps.setString(1, noTransaksi);
                    ps.setString(2, item[0].toString());
                    ps.setInt(3, ((Number) item[2]).intValue());
                    ps.setBigDecimal(4, (BigDecimal) item[3]);
                    ps.setBigDecimal(5, (BigDecimal) item[4]);

                    ps.addBatch();
                }

                ps.executeBatch();
            }

            conn.commit();
            return true;

        } catch (SQLException | RuntimeException e) {

            try {
                conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println("Gagal menyimpan transaksi: " + e.getMessage());
            return false;

        } finally {

            try {
                conn.setAutoCommit(true);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

