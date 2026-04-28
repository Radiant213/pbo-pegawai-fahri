package com.mycompany.projekpbo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    // Pengaturan database
    private static final String DATABASE_URL = "jdbc:mysql://localhost:3306/db_pegawai";
    private static final String DATABASE_USER = "root";
    private static final String DATABASE_PASS = "";
    
    // Method buat dapetin koneksi
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(DATABASE_URL, DATABASE_USER, DATABASE_PASS);
        return conn;
    }
    
    // Cek koneksi di sini
    public static void main(String[] args) {
        try {
            Connection tesKoneksi = getConnection();
            if (tesKoneksi != null) {
                System.out.println("Sip! Koneksi database sukses bro!");
            }
        } catch (SQLException ex) {
            System.err.println("Waduh, koneksi gagal nih: " + ex.getMessage());
        }
    }
}
