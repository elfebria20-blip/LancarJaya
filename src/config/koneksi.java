/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 *
 * @author macproi52019
 */
public class koneksi {
    
   public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/toko_lancarjaya?noAccessToProcedureBodies=true";
            String user = "app_lancarjaya";
            String password = "lancarJaya2026#";

            Connection conn = DriverManager.getConnection(url, user, password);

            System.out.println("Koneksi database berhasil!");
            return conn;

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Detail koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}