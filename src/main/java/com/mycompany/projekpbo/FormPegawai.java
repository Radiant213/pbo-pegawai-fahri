/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.projekpbo;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;
    

public class FormPegawai extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormPegawai.class.getName());

    public FormPegawai() {
        initComponents();
        isiComboDivisi();
        isiComboJabatan();
        tampilData();
        kosong();
    }

    private void isiComboDivisi() {
        try {
            String kueriDivisi = "SELECT * FROM divisi";
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.Statement stat = kon.createStatement();
            java.sql.ResultSet res = stat.executeQuery(kueriDivisi);
            
            while(res.next()){
                String divId = res.getString("id_divisi");
                String divNama = res.getString("nama_divisi");
                
                cbDivisi.addItem(new ItemCombo(divId, divNama));
            }
        } catch (Exception ex) {
            System.err.println("Duh, gagal load divisi nih: " + ex.getMessage());
        }
    }
    
    private void isiComboJabatan() {
        try {
            String kueriJabatan = "SELECT * FROM jabatan";
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.Statement stat = kon.createStatement();
            java.sql.ResultSet res = stat.executeQuery(kueriJabatan);
            
            while(res.next()){
                String jabId = res.getString("id_jabatan");
                String jabNama = res.getString("jabatan");
                cbJabatan.addItem(new ItemCombo(jabId, jabNama));
            }
        } catch (Exception ex) {
            System.err.println("Duh, gagal load jabatan nih: " + ex.getMessage());
        }
    }
    
    private void kosong() {
        txtNIP.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtUsia.setText("");
        
        // Reset pilihan combobox ke urutan pertama
        if (cbDivisi.getItemCount() > 0) cbDivisi.setSelectedIndex(0);
        if (cbJabatan.getItemCount() > 0) cbJabatan.setSelectedIndex(0);
        
        // NIP di-enable lagi pas nambah data baru
        txtNIP.setEditable(true);
        txtNIP.requestFocus(); // Balikin fokus ke NIP
    }
    
    private void tampilData() {
        DefaultTableModel modelTbl = new DefaultTableModel();
        modelTbl.addColumn("NIP");         
        modelTbl.addColumn("NAMA");        
        modelTbl.addColumn("DIVISI");      
        modelTbl.addColumn("JABATAN");     
        modelTbl.addColumn("ALAMAT");      
        modelTbl.addColumn("USIA");        

        try {
            // Join tabel biar nama divisi sama jabatan yang muncul
            String kueriTampil = "SELECT pegawai.*, divisi.nama_divisi, jabatan.jabatan " +
                         "FROM pegawai " +
                         "INNER JOIN divisi ON pegawai.id_divisi = divisi.id_divisi " +
                         "INNER JOIN jabatan ON pegawai.id_jabatan = jabatan.id_jabatan";
                         
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.Statement stat = kon.createStatement();
            java.sql.ResultSet res = stat.executeQuery(kueriTampil);

            while (res.next()) {
                modelTbl.addRow(new Object[]{
                    res.getString("id_pegawai"),   
                    res.getString("nama"),         
                    res.getString("nama_divisi"),  
                    res.getString("jabatan"),      
                    res.getString("alamat"),
                    res.getString("usia")
                });
            }
            tablePegawai.setModel(modelTbl);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Yah, Gagal Tampil Data bro: " + ex.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtUsia = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        txtNama = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtNIP = new javax.swing.JTextField();
        txtAlamat = new javax.swing.JTextField();
        btnUpdate = new javax.swing.JButton();
        cbDivisi = new javax.swing.JComboBox<>();
        cbJabatan = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePegawai = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("JABATAN");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("ALAMAT");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("USIA");

        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnClose.setText("CLOSE");
        btnClose.addActionListener(this::btnCloseActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("NIP");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("NAMA");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("DIVISI");

        txtNIP.addActionListener(this::txtNIPActionPerformed);

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        cbJabatan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));

        tablePegawai.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tablePegawai.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tablePegawaiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tablePegawai);

        jMenu1.setText("Form Pegawai");
        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 709, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(38, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNIP)
                            .addComponent(txtUsia)
                            .addComponent(txtAlamat)
                            .addComponent(txtNama)
                            .addComponent(cbDivisi, 0, 288, Short.MAX_VALUE)
                            .addComponent(cbJabatan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(125, 125, 125)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(57, 57, 57))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtNIP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel4))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cbDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(cbJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(17, 17, 17)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtUsia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // Aksi pas tombol simpan diklik
        try {
            String qInsert = "INSERT INTO pegawai (id_pegawai, id_divisi, id_jabatan, nama, alamat, usia) VALUES (?,?,?,?,?,?)";
            
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.PreparedStatement pStat = kon.prepareStatement(qInsert);
            
            // 1. Ambil NIP
            pStat.setString(1, txtNIP.getText());
            
            // 2. Ambil ID Divisi Tersembunyi dari ComboBox pake methode baru getIdItem()
            ItemCombo cbDiv = (ItemCombo) cbDivisi.getSelectedItem();
            pStat.setString(2, cbDiv.getIdItem());
            
            // 3. Ambil ID Jabatan Tersembunyi pake methode baru getIdItem()
            ItemCombo cbJab = (ItemCombo) cbJabatan.getSelectedItem();
            pStat.setString(3, cbJab.getIdItem());
            
            // 4. Sisa data text biasa
            pStat.setString(4, txtNama.getText());
            pStat.setString(5, txtAlamat.getText());
            pStat.setString(6, txtUsia.getText());
            
            pStat.execute();
            
            JOptionPane.showMessageDialog(null, "Oke mantap! Data Pegawai udah kesimpen.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Yahh Gagal Simpan nih: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // Cek dulu udah pilih data belom
        if (txtNIP.getText().isEmpty()) {
             JOptionPane.showMessageDialog(this, "Bro, pilih data dulu di tabel!");
             return;
        }
        
        // Kasih popup konfirmasi
        int nanya = JOptionPane.showConfirmDialog(null, "Lu beneran mau hapus pegawai ini?", "Pastiin dulu", JOptionPane.YES_NO_OPTION);
        if (nanya == JOptionPane.YES_OPTION) {
            try {
                String qHapus = "DELETE FROM pegawai WHERE id_pegawai=?";
                java.sql.Connection kon = Koneksi.getConnection();
                java.sql.PreparedStatement pStat = kon.prepareStatement(qHapus);
                pStat.setString(1, txtNIP.getText());
                pStat.execute();
                
                JOptionPane.showMessageDialog(null, "Sip, Berhasil Dihapus!");
                tampilData();
                kosong();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal Hapus bro: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        // Balik ke menu utama
        this.dispose();
        FormMenu formMnu = new FormMenu();
        formMnu.setVisible(true);
    }//GEN-LAST:event_btnCloseActionPerformed

    private void txtNIPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNIPActionPerformed
        // Dikosongin
    }//GEN-LAST:event_txtNIPActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // Pastiin ada NIP yang dipilih
        if (txtNIP.getText().isEmpty()) {
             JOptionPane.showMessageDialog(this, "Pilih data dulu di tabel bang sebelum update!");
             return;
        }
        
        try {
            String qUpdate = "UPDATE pegawai SET id_divisi=?, id_jabatan=?, nama=?, alamat=?, usia=? WHERE id_pegawai=?";
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.PreparedStatement pStat = kon.prepareStatement(qUpdate);
            
            // Ambil ID dari Combo pake getIdItem()
            ItemCombo cbDiv = (ItemCombo) cbDivisi.getSelectedItem();
            pStat.setString(1, cbDiv.getIdItem());
            
            ItemCombo cbJab = (ItemCombo) cbJabatan.getSelectedItem();
            pStat.setString(2, cbJab.getIdItem());
            
            pStat.setString(3, txtNama.getText());
            pStat.setString(4, txtAlamat.getText());
            pStat.setString(5, txtUsia.getText());
            pStat.setString(6, txtNIP.getText()); // Ini buat WHERE nya
            
            pStat.execute();
            JOptionPane.showMessageDialog(null, "Mantap! Data Berhasil Diupdate.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Waduh Gagal Update nih: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void tablePegawaiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tablePegawaiMouseClicked
        // Aksi pas klik tabel pegawai
        int barisAktif = tablePegawai.getSelectedRow();
        
        if (barisAktif != -1) {
            txtNIP.setText(tablePegawai.getValueAt(barisAktif, 0).toString());
            txtNama.setText(tablePegawai.getValueAt(barisAktif, 1).toString());
            
            String divTabel = tablePegawai.getValueAt(barisAktif, 2).toString();
            String jabTabel = tablePegawai.getValueAt(barisAktif, 3).toString();
            
            txtAlamat.setText(tablePegawai.getValueAt(barisAktif, 4).toString());
            txtUsia.setText(tablePegawai.getValueAt(barisAktif, 5).toString());
            
            txtNIP.setEditable(false); // NIP dilock pas update
            
            // Logika nyari teks combobox biar sinkron sama tabel
            
            // Sinkronin Combo Divisi
            for (int i = 0; i < cbDivisi.getItemCount(); i++) {
                if (cbDivisi.getItemAt(i).toString().equals(divTabel)) {
                    cbDivisi.setSelectedIndex(i);
                    break;
                }
            }
            
            // Sinkronin Combo Jabatan
            for (int j = 0; j < cbJabatan.getItemCount(); j++) {
                if (cbJabatan.getItemAt(j).toString().equals(jabTabel)) {
                    cbJabatan.setSelectedIndex(j);
                    break;
                }
            }
        }
    }//GEN-LAST:event_tablePegawaiMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormPegawai().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<Object> cbDivisi;
    private javax.swing.JComboBox<Object> cbJabatan;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tablePegawai;
    private javax.swing.JTextField txtAlamat;
    private javax.swing.JTextField txtNIP;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtUsia;
    // End of variables declaration//GEN-END:variables
}
