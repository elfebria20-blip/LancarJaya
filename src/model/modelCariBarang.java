package model;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class modelCariBarang {

    public static List<modelDataBarang> cari(String keyword) {

        List<modelDataBarang> daftarBarang = new ArrayList<>();
        String safeKeyword = (keyword == null) ? "" : keyword.trim();

        String sql = "SELECT b.kode_barang, b.kode_kategori, k.nama_kategori, "
                + "b.nama_barang, b.satuan, b.harga_beli, b.harga_jual, b.stok, b.stok_minimum "
                + "FROM barang b "
                + "LEFT JOIN kategori k ON b.kode_kategori = k.kode_kategori "
                + "WHERE b.kode_barang LIKE ? OR b.nama_barang LIKE ? "
                + "ORDER BY b.kode_barang ASC";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                return daftarBarang;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                String pattern = "%" + safeKeyword + "%";
                ps.setString(1, pattern);
                ps.setString(2, pattern);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        daftarBarang.add(new modelDataBarang(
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
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari barang: " + e.getMessage());
        }

        return daftarBarang;
    }
}