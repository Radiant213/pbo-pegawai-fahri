/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.projekpbo;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

;
public class FormJabatan extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormJabatan.class.getName());

    /**
     * Creates new form FormJabatan
     */
    public FormJabatan() {
        initComponents();
        kosong();
        tampilData();
    }
    
    public void kosong() {
        txtIdJabatan.setText("");
        txtJabatan.setText("");
        txtGajiPokok.setText("");
        txtTunjanganJabatan.setText("");
        txtTunjanganAnak.setText("");
        txtTunjanganKesehatan.setText("");
        txtPerjalananDinas.setText("");
        
        // Disable id input
        txtIdJabatan.setEditable(false);
        txtJabatan.requestFocus(); // Balik ke nama jabatan
    }
    
    public void tampilData() {
        DefaultTableModel modelTbl = new DefaultTableModel();
        modelTbl.addColumn("ID JABATAN");      
        modelTbl.addColumn("NAMA JABATAN");    
        modelTbl.addColumn("GAJI POKOK");      
        modelTbl.addColumn("TUNJ. JABATAN");   
        modelTbl.addColumn("TUNJ. ANAK");      
        modelTbl.addColumn("TUNJ. KESEHATAN"); 
        modelTbl.addColumn("PERJ. DINAS");     
        
        try {
            String kueriData = "SELECT * FROM jabatan";
            java.sql.Connection koneksi = Koneksi.getConnection();
            java.sql.Statement stat = koneksi.createStatement();
            java.sql.ResultSet res = stat.executeQuery(kueriData);
            
            while(res.next()){
                modelTbl.addRow(new Object[]{
                    res.getString("id_jabatan"),
                    res.getString("jabatan"),
                    res.getString("gaji_pokok"),
                    res.getString("tunj_jabatan"),
                    res.getString("tunj_anak"),
                    res.getString("tunj_kesehatan"),
                    res.getString("perj_dinas")
                });
            }
            tableJabatan.setModel(modelTbl);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Waduh, Gagal Tampil Data nih bro: " + ex);
        }
        
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtJabatan = new javax.swing.JTextField();
        txtGajiPokok = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtIdJabatan = new javax.swing.JTextField();
        txtTunjanganAnak = new javax.swing.JTextField();
        txtPerjalananDinas = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtTunjanganJabatan = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTunjanganKesehatan = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableJabatan = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("ID JABATAN");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("JABATAN");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("GAJI POKOK");

        txtIdJabatan.addActionListener(this::txtIdJabatanActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setText("TUNJANGAN JABATAN");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("TUNJANGAN ANAK");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("TUNJANGAN KESEHATAN");

        txtTunjanganJabatan.addActionListener(this::txtTunjanganJabatanActionPerformed);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("PERJALANAN DINAS");

        btnSimpan.setText("SIMPAN");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnClose.setText("CLOSE");
        btnClose.addActionListener(this::btnCloseActionPerformed);

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        tableJabatan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tableJabatan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableJabatanMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableJabatan);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(47, 47, 47)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 762, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 57, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4))
                                .addGap(104, 104, 104)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtIdJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTunjanganJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtGajiPokok, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTunjanganKesehatan, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtPerjalananDinas, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtTunjanganAnak, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 129, Short.MAX_VALUE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtIdJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jLabel4)
                                    .addComponent(txtGajiPokok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(txtJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtTunjanganJabatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(17, 17, 17)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtTunjanganAnak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtTunjanganKesehatan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtPerjalananDinas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );

        jMenu1.setText("FormJabatan");
        jMenuBar1.add(jMenu1);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtIdJabatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdJabatanActionPerformed
        // Kosong
    }//GEN-LAST:event_txtIdJabatanActionPerformed

    private void txtTunjanganJabatanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTunjanganJabatanActionPerformed
        // Kosong
    }//GEN-LAST:event_txtTunjanganJabatanActionPerformed

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        this.dispose();
        FormMenu FormMenu = new FormMenu();
        FormMenu.setVisible(true);
    }//GEN-LAST:event_btnCloseActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        // Aksi simpan data jabatan baru
        try {
            String qInsert = "INSERT INTO jabatan (jabatan, gaji_pokok, tunj_jabatan, tunj_anak, tunj_kesehatan, perj_dinas) VALUES (?,?,?,?,?,?)";
            
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.PreparedStatement pStat = kon.prepareStatement(qInsert);
            
            pStat.setString(1, txtJabatan.getText());
            pStat.setString(2, txtGajiPokok.getText());
            pStat.setString(3, txtTunjanganJabatan.getText());
            pStat.setString(4, txtTunjanganAnak.getText());
            pStat.setString(5, txtTunjanganKesehatan.getText());
            pStat.setString(6, txtPerjalananDinas.getText());
            
            pStat.execute();
            
            JOptionPane.showMessageDialog(null, "Sip bro! Data Jabatan Berhasil Disimpan.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Yahh Gagal Simpan: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // Pastiin ada yang dipilih
        if (txtIdJabatan.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu bang sebelum update!");
            return;
        }

        try {
            String qUpdate = "UPDATE jabatan SET jabatan=?, gaji_pokok=?, tunj_jabatan=?, tunj_anak=?, tunj_kesehatan=?, perj_dinas=? WHERE id_jabatan=?";
            
            java.sql.Connection kon = Koneksi.getConnection();
            java.sql.PreparedStatement pStat = kon.prepareStatement(qUpdate);
            
            pStat.setString(1, txtJabatan.getText());
            pStat.setString(2, txtGajiPokok.getText());
            pStat.setString(3, txtTunjanganJabatan.getText());
            pStat.setString(4, txtTunjanganAnak.getText());
            pStat.setString(5, txtTunjanganKesehatan.getText());
            pStat.setString(6, txtPerjalananDinas.getText());
            pStat.setString(7, txtIdJabatan.getText()); // ID buat kondisi WHERE
            
            pStat.execute();
            
            JOptionPane.showMessageDialog(null, "Oke! Data Jabatan udah Diupdate.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal Update bang: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // Cek inputan ID dulu
        if (txtIdJabatan.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data di tabel dulu bang buat dihapus!");
            return;
        }
        
        // Konfirmasi penghapusan
        int nanyaDong = JOptionPane.showConfirmDialog(null, "Lu yakin mau hapus jabatan ini bro?", "Cek dulu", JOptionPane.YES_NO_OPTION);
        
        if (nanyaDong == JOptionPane.YES_OPTION) {
            try {
                String qHapus = "DELETE FROM jabatan WHERE id_jabatan=?";
                
                java.sql.Connection kon = Koneksi.getConnection();
                java.sql.PreparedStatement pStat = kon.prepareStatement(qHapus);
                
                pStat.setString(1, txtIdJabatan.getText());
                
                pStat.execute();
                
                JOptionPane.showMessageDialog(null, "Sip, Data Berhasil Dihapus!");
                tampilData();
                kosong();
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal Hapus nih: " + ex.getMessage());
            }
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tableJabatanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableJabatanMouseClicked
        // Ambil baris tabel yang di-klik
        int idx = tableJabatan.getSelectedRow();
        
        if (idx != -1) {
            // Urutan sesuai modelTbl: 0:ID, 1:Jabatan, 2:Gaji, 3:TunjJab, 4:TunjAnak, 5:TunjKes, 6:PerjDinas
            txtIdJabatan.setText(tableJabatan.getValueAt(idx, 0).toString());
            txtJabatan.setText(tableJabatan.getValueAt(idx, 1).toString());
            txtGajiPokok.setText(tableJabatan.getValueAt(idx, 2).toString());
            txtTunjanganJabatan.setText(tableJabatan.getValueAt(idx, 3).toString());
            txtTunjanganAnak.setText(tableJabatan.getValueAt(idx, 4).toString());
            txtTunjanganKesehatan.setText(tableJabatan.getValueAt(idx, 5).toString());
            txtPerjalananDinas.setText(tableJabatan.getValueAt(idx, 6).toString());
            
            // Kunci ID biar ga diedit
            txtIdJabatan.setEditable(false);
        }
    }//GEN-LAST:event_tableJabatanMouseClicked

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
        java.awt.EventQueue.invokeLater(() -> new FormJabatan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableJabatan;
    private javax.swing.JTextField txtGajiPokok;
    private javax.swing.JTextField txtIdJabatan;
    private javax.swing.JTextField txtJabatan;
    private javax.swing.JTextField txtPerjalananDinas;
    private javax.swing.JTextField txtTunjanganAnak;
    private javax.swing.JTextField txtTunjanganJabatan;
    private javax.swing.JTextField txtTunjanganKesehatan;
    // End of variables declaration//GEN-END:variables
}
