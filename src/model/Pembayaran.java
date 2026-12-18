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
public abstract class Pembayaran implements MetodePembayaran {

    @Override
    public boolean isTersedia() {
        return true;
    }
}
