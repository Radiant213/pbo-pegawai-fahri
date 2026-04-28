package com.mycompany.projekpbo;

public class ItemCombo {
    
    // Properti buat simpan data dari database
    private String idItem;
    private String namaItem;

    // Konstruktor utama
    public ItemCombo(String idItem, String namaItem) {
        this.idItem = idItem;
        this.namaItem = namaItem;
    }

    // Getter untuk ID
    public String getIdItem() {
        return idItem;
    }

    // Getter untuk Nama
    public String getNamaItem() {
        return namaItem;
    }

    // Override fungsi toString buat nampilin nama aja di JComboBox
    @Override
    public String toString() {
        return this.namaItem;
    }
}