package com.mycompany.projekpbo;

public class Projekpbo {

    // Main method: Titik awal jalannya aplikasi
    public static void main(String[] args) {
        System.out.println("Sistem Informasi Manajemen Pegawai siap dijalankan...");
        
        // Langsung panggil form login pertama kali
        java.awt.EventQueue.invokeLater(() -> {
            new FormLogin().setVisible(true);
        });
    }
}
