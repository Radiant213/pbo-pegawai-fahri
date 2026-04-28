
package com.mycompany.projekpbo;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class FormDivisi extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormDivisi.class.getName());

   
    public FormDivisi() {
        initComponents();
        tampilData();
        kosong();
    }
    
    private void kosong() {
        txtIdDivisi.setText("");
        txtNamaDivisi.setText("");
        txtHonorDivisi.setText("");
        
        // Kunci input ID biar gak bisa diisi manual
        txtIdDivisi.setEditable(false);
        txtNamaDivisi.requestFocus(); // Fokusin kursor ke field nama
    }
    
    private void tampilData() {
        DefaultTableModel modelTabel = new DefaultTableModel();         
        modelTabel.addColumn("ID DIVISI");    
        modelTabel.addColumn("NAMA DIVISI"); 
        modelTabel.addColumn("HONOR DIVISI"); 
        
        try {
            String kueriTampil = "SELECT * FROM divisi";
            java.sql.Connection koneksiDb = Koneksi.getConnection();
            java.sql.Statement stTampil = koneksiDb.createStatement();
            java.sql.ResultSet hasil = stTampil.executeQuery(kueriTampil);
            
            // Looping data dari database
            while (hasil.next()) {
                modelTabel.addRow(new Object[]{  
                    hasil.getString("id_divisi"),   
                    hasil.getString("nama_divisi"), 
                    hasil.getString("honor_divisi") 
                });
            }
            // Tempel modelnya ke komponen tabel
            tableDivisi.setModel(modelTabel);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Waduh, gagal nampilin data bro: " + e);
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtIdDivisi = new javax.swing.JTextField();
        txtNamaDivisi = new javax.swing.JTextField();
        txtHonorDivisi = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnKeluar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableDivisi = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("ID DIVISI");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("NAMA DIVISI");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("HONOR DIVISI");

        txtIdDivisi.addActionListener(this::txtIdDivisiActionPerformed);

        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnKeluar.setText("KELUAR");
        btnKeluar.addActionListener(this::btnKeluarActionPerformed);

        tableDivisi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tableDivisi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableDivisiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableDivisi);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(80, 80, 80)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnTambah)
                        .addGap(26, 26, 26)
                        .addComponent(btnUpdate)
                        .addGap(30, 30, 30)
                        .addComponent(btnHapus)
                        .addGap(26, 26, 26)
                        .addComponent(btnKeluar))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(84, 84, 84)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtHonorDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNamaDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtIdDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(63, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 591, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtIdDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3))
                    .addComponent(txtNamaDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtHonorDivisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(58, 58, 58)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUpdate)
                    .addComponent(btnHapus)
                    .addComponent(btnKeluar))
                .addGap(33, 33, 33)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        jMenu1.setText("Form Divisi");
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

    private void txtIdDivisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdDivisiActionPerformed
        // Dikosongin aja
    }//GEN-LAST:event_txtIdDivisiActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        // Aksi tombol tambah data
        try {
            String kueriInsert = "INSERT INTO divisi (nama_divisi, honor_divisi) VALUES (?, ?)";
            
            java.sql.Connection koneksiDb = Koneksi.getConnection();
            java.sql.PreparedStatement stInsert = koneksiDb.prepareStatement(kueriInsert);
            
            stInsert.setString(1, txtNamaDivisi.getText());
            stInsert.setString(2, txtHonorDivisi.getText());
            
            stInsert.execute();
            
            JOptionPane.showMessageDialog(null, "Mantap! Data divisi sukses kesimpen.");
            tampilData(); // Refresh tabel
            kosong();     // Bersihin inputan
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Yahh gagal nyimpen: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        // Cek dulu udah pilih data di tabel atau belom
        if (txtIdDivisi.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Bro, lu pilih dulu datanya di tabel!");
            return; 
        }
        
        try {
            String kueriUpdate = "UPDATE divisi SET nama_divisi=?, honor_divisi=? WHERE id_divisi=?";
            
            java.sql.Connection koneksiDb = Koneksi.getConnection();
            java.sql.PreparedStatement stUpdate = koneksiDb.prepareStatement(kueriUpdate);
            
            stUpdate.setString(1, txtNamaDivisi.getText());
            stUpdate.setString(2, txtHonorDivisi.getText());
            stUpdate.setString(3, txtIdDivisi.getText()); // Ambil ID buat patokan
            
            stUpdate.execute();
            
            JOptionPane.showMessageDialog(null, "Oke bro! Data divisi udah diupdate.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal update nih: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        // Aksi hapus data divisi
        try {
            String kueriHapus = "DELETE FROM divisi WHERE id_divisi=?";
            
            java.sql.Connection koneksiDb = Koneksi.getConnection();
            java.sql.PreparedStatement stHapus = koneksiDb.prepareStatement(kueriHapus);
            
            stHapus.setString(1, txtIdDivisi.getText());
            
            stHapus.execute();
            
            JOptionPane.showMessageDialog(null, "Sip! Data udah dihapus.");
            tampilData();
            kosong();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal hapus bro: " + ex.getMessage());
        }
    }//GEN-LAST:event_btnHapusActionPerformed

    private void tableDivisiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableDivisiMouseClicked
        // Ambil indeks baris yang diklik
        int barisDipilih = tableDivisi.getSelectedRow();
        
        if (barisDipilih != -1) {
            // Ambil data per kolom
            String dtId = tableDivisi.getValueAt(barisDipilih, 0).toString();   
            String dtNama = tableDivisi.getValueAt(barisDipilih, 1).toString(); 
            String dtHonor = tableDivisi.getValueAt(barisDipilih, 2).toString(); 
            
            // Masukin ke textfield
            txtIdDivisi.setText(dtId);
            txtNamaDivisi.setText(dtNama);
            txtHonorDivisi.setText(dtHonor);
            
            // Kunci ID biar aman
            txtIdDivisi.setEditable(false);
        }
    }//GEN-LAST:event_tableDivisiMouseClicked

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        // Balik ke menu
        this.dispose();
        FormMenu formUtama = new FormMenu();
        formUtama.setVisible(true);
    }//GEN-LAST:event_btnKeluarActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FormDivisi().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableDivisi;
    private javax.swing.JTextField txtHonorDivisi;
    private javax.swing.JTextField txtIdDivisi;
    private javax.swing.JTextField txtNamaDivisi;
    // End of variables declaration//GEN-END:variables
}
