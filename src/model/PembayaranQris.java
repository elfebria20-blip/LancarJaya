/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.math.BigDecimal;

/**
 *
 * @author macproi52019
 */
public class PembayaranQris extends Pembayaran {

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }

    @Override
    public BigDecimal hitungKembalian(
            BigDecimal total,
            BigDecimal dibayar) {

        return BigDecimal.ZERO;
    }

}
