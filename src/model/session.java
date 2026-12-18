/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author macproi52019
 */
public class session {

    public static String idPengguna;
    public static String namaPengguna;
    public static String username;
    public static String role;

    public static boolean isLogin() {
        return idPengguna != null;
    }

    public static boolean isPemilik() {
    return "Pemilik".equalsIgnoreCase(role)
            || "Pemilik Toko".equalsIgnoreCase(role);
}

    public static boolean isKasir() {
        return "Kasir".equalsIgnoreCase(role);
    }

    public static void logout() {
        idPengguna = null;
        namaPengguna = null;
        username = null;
        role = null;
    }
}
