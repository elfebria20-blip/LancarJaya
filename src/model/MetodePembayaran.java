/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

import java.math.BigDecimal;

/**
 *
 * @author macproi52019
 */
public interface MetodePembayaran {
    
   String getNamaMetode();

    BigDecimal hitungKembalian(
            BigDecimal total,
            BigDecimal dibayar
    );

    boolean isTersedia();
}
    

