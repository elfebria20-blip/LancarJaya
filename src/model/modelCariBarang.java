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
public class modelCariBarang {
     public static List<modelDataBarang> cari(String keyword) {

        List<modelDataBarang> daftarBarang = new ArrayList<>();

        String sql = "SELECT kode_barang, nama_barang, kode_kategori, "
                + "satuan, harga_beli, harga_jual, stok, stok_minimum "
                + "FROM barang "
                + "WHERE kode_barang LIKE ? OR nama_barang LIKE ?";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftarBarang;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, "%" + keyword + "%");
                ps.setString(2, "%" + keyword + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        modelDataBarang barang = new modelDataBarang(
                                rs.getString("kode_barang"),
                                rs.getString("nama_barang"),
                                rs.getString("kode_kategori"),
                                rs.getString("satuan"),
                                rs.getBigDecimal("harga_beli"),
                                rs.getBigDecimal("harga_jual"),
                                rs.getInt("stok"),
                                rs.getInt("stok_minimum")
                        );

                        daftarBarang.add(barang);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari barang: " + e.getMessage());
        }

        return daftarBarang;
    }

}
