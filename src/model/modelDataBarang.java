/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package model;

import java.math.BigDecimal;

public class modelDataBarang {

    private String kode_barang;
    private String nama_barang;
    private String kode_kategori;
    private String satuan;
    private BigDecimal harga_beli;
    private BigDecimal harga_jual;
    private int stok;
    private int stok_minimum;

    // CONSTRUCTOR
    public modelDataBarang(
            String kode_barang,
            String nama_barang,
            String kode_kategori,
            String satuan,
            BigDecimal harga_beli,
            BigDecimal harga_jual,
            int stok,
            int stok_minimum) {

        this.kode_barang = kode_barang;
        this.nama_barang = nama_barang;
        this.kode_kategori = kode_kategori;
        this.satuan = satuan;
        this.harga_beli = harga_beli;
        this.harga_jual = harga_jual;
        this.stok = stok;
        this.stok_minimum = stok_minimum;
    }

    // GETTER
    public String getKode_barang() {
        return kode_barang;
    }

    public String getNama_barang() {
        return nama_barang;
    }

    public String getKode_kategori() {
        return kode_kategori;
    }

    public String getSatuan() {
        return satuan;
    }

    public BigDecimal getHarga_beli() {
        return harga_beli;
    }

    public BigDecimal getHarga_jual() {
        return harga_jual;
    }

    public int getStok() {
        return stok;
    }

    public int getStok_minimum() {
        return stok_minimum;
    }

    // SETTER
    public void setKode_barang(String kode_barang) {
        this.kode_barang = kode_barang;
    }

    public void setNama_barang(String nama_barang) {
        this.nama_barang = nama_barang;
    }

    public void setKode_kategori(String kode_kategori) {
        this.kode_kategori = kode_kategori;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public void setHarga_beli(BigDecimal harga_beli) {
        this.harga_beli = harga_beli;
    }

    public void setHarga_jual(BigDecimal harga_jual) {
        this.harga_jual = harga_jual;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public void setStok_minimum(int stok_minimum) {
        this.stok_minimum = stok_minimum;
    }
}
