package com.mycompany.projectpembayaran;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Ganti "Koneksi" menjadi "koneksi" dengan k kecil sesuai nama filemu
public class koneksi { 
    private static Connection mysqlkonek;
    
    public static Connection koneksiDB() {
        if (mysqlkonek == null) {
            try {
                // Sesuaikan port MySQL kamu (3306 atau 3300)
                String url = "jdbc:mysql://localhost:3306/db_pembayaran"; 
                String user = "root"; 
                String pass = "";     
                
                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
                mysqlkonek = DriverManager.getConnection(url, user, pass);
                System.out.println("Koneksi Database Berhasil!");
            } catch (SQLException e) {
                System.err.println("Koneksi Gagal: " + e.getMessage());
            }
        }
        return mysqlkonek;
    }
}