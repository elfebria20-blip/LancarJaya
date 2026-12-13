/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/**
 *
 * @author macproi52019
 */
public class FormatUang {

    private static final NumberFormat formatRupiah
            = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public static String formatRupiah(BigDecimal nominal) {
        if (nominal == null) {
            nominal = BigDecimal.ZERO;
        }

        return formatRupiah.format(nominal);
    }
}
