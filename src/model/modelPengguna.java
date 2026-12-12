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


/**
 *
 * @author macproi52019
 */
public class modelPengguna {

    private String username;
    private String password;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public boolean login() {

        String sql = "SELECT * FROM pengguna "
                + "WHERE username = ? AND password = MD5(?)";

        try (Connection conn = koneksi.getConnection()) {

            if (conn == null) {
                System.out.println("Koneksi database gagal!");
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, username);
                ps.setString(2, password);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        return true;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Login gagal: " + e.getMessage());
        }

        return false;
    }
}



