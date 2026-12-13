package menu;

import main.Theme;
import panelAdmin.dashboard;
import panelAdmin.pelanggan;
import panelAdmin.pengguna;
import panelAdmin.paket;
import panelAdmin.desa;
import panelAdmin.pengajuan;
import panelAdmin.tagihan;
import panelAdmin.tiketGangguan;
import panelAdmin.laporan;
import panelAdmin.profil;

public class Admin extends javax.swing.JFrame {

    public Admin() {
        initComponents();
        lokasiAdmin.setLayout(new java.awt.BorderLayout());
        tampilPanel(new panelAdmin.dashboard());
    }

    private void tampilPanel(javax.swing.JPanel panel) {
        lokasiAdmin.removeAll();
        lokasiAdmin.add(panel, java.awt.BorderLayout.CENTER);
        lokasiAdmin.revalidate();
        lokasiAdmin.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        sideBar = new javax.swing.JPanel();
        menuDashboard = new javax.swing.JButton();
        menuPelanggan = new javax.swing.JButton();
        menuPengguna = new javax.swing.JButton();
        menuPaket = new javax.swing.JButton();
        menuDesa = new javax.swing.JButton();
        menuPengajuan = new javax.swing.JButton();
        menuTagihan = new javax.swing.JButton();
        menuTiketGangguan = new javax.swing.JButton();
        menuLaporan = new javax.swing.JButton();
        menuProfil = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        menuProfil1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator3 = new javax.swing.JSeparator();
        lokasiAdmin = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin");
        setPreferredSize(new java.awt.Dimension(1280, 720));

        sideBar.setBackground(new java.awt.Color(43, 53, 64));

        menuDashboard.setBackground(new java.awt.Color(43, 53, 64));
        menuDashboard.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuDashboard.setForeground(new java.awt.Color(255, 255, 255));
        menuDashboard.setText("         Dashboard");
        menuDashboard.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuDashboard.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuDashboard.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuDashboard.addActionListener(this::menuDashboardActionPerformed);

        menuPelanggan.setBackground(new java.awt.Color(43, 53, 64));
        menuPelanggan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPelanggan.setForeground(new java.awt.Color(255, 255, 255));
        menuPelanggan.setText("         Pelanggan");
        menuPelanggan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPelanggan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPelanggan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPelanggan.addActionListener(this::menuPelangganActionPerformed);

        menuPengguna.setBackground(new java.awt.Color(43, 53, 64));
        menuPengguna.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPengguna.setForeground(new java.awt.Color(255, 255, 255));
        menuPengguna.setText("         Pengguna");
        menuPengguna.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPengguna.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPengguna.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPengguna.addActionListener(this::menuPenggunaActionPerformed);

        menuPaket.setBackground(new java.awt.Color(43, 53, 64));
        menuPaket.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPaket.setForeground(new java.awt.Color(255, 255, 255));
        menuPaket.setText("         Paket");
        menuPaket.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPaket.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPaket.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPaket.addActionListener(this::menuPaketActionPerformed);

        menuDesa.setBackground(new java.awt.Color(43, 53, 64));
        menuDesa.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuDesa.setForeground(new java.awt.Color(255, 255, 255));
        menuDesa.setText("         Desa");
        menuDesa.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuDesa.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuDesa.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuDesa.addActionListener(this::menuDesaActionPerformed);

        menuPengajuan.setBackground(new java.awt.Color(43, 53, 64));
        menuPengajuan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPengajuan.setForeground(new java.awt.Color(255, 255, 255));
        menuPengajuan.setText("         Pengajuan");
        menuPengajuan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPengajuan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPengajuan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPengajuan.addActionListener(this::menuPengajuanActionPerformed);

        menuTagihan.setBackground(new java.awt.Color(43, 53, 64));
        menuTagihan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuTagihan.setForeground(new java.awt.Color(255, 255, 255));
        menuTagihan.setText("         Tagihan");
        menuTagihan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuTagihan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuTagihan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuTagihan.addActionListener(this::menuTagihanActionPerformed);

        menuTiketGangguan.setBackground(new java.awt.Color(43, 53, 64));
        menuTiketGangguan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuTiketGangguan.setForeground(new java.awt.Color(255, 255, 255));
        menuTiketGangguan.setText("         Tiket Gangguan");
        menuTiketGangguan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuTiketGangguan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuTiketGangguan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuTiketGangguan.addActionListener(this::menuTiketGangguanActionPerformed);

        menuLaporan.setBackground(new java.awt.Color(43, 53, 64));
        menuLaporan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuLaporan.setForeground(new java.awt.Color(255, 255, 255));
        menuLaporan.setText("         Laporan");
        menuLaporan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuLaporan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuLaporan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuLaporan.addActionListener(this::menuLaporanActionPerformed);

        menuProfil.setBackground(new java.awt.Color(43, 53, 64));
        menuProfil.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuProfil.setForeground(new java.awt.Color(255, 255, 255));
        menuProfil.setText("         Profil");
        menuProfil.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuProfil.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuProfil.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuProfil.addActionListener(this::menuProfilActionPerformed);

        jLabel1.setBackground(new java.awt.Color(204, 204, 204));
        jLabel1.setForeground(new java.awt.Color(255, 204, 204));
        jLabel1.setText("Utama");

        jLabel2.setBackground(new java.awt.Color(204, 204, 204));
        jLabel2.setForeground(new java.awt.Color(255, 204, 204));
        jLabel2.setText("Data Master");

        menuProfil1.setBackground(new java.awt.Color(43, 53, 64));
        menuProfil1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuProfil1.setForeground(new java.awt.Color(255, 255, 255));
        menuProfil1.setText("         Keluar");
        menuProfil1.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuProfil1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuProfil1.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuProfil1.addActionListener(this::menuProfil1ActionPerformed);

        jLabel3.setBackground(new java.awt.Color(204, 204, 204));
        jLabel3.setForeground(new java.awt.Color(255, 204, 204));
        jLabel3.setText("Operasional");

        javax.swing.GroupLayout sideBarLayout = new javax.swing.GroupLayout(sideBar);
        sideBar.setLayout(sideBarLayout);
        sideBarLayout.setHorizontalGroup(
            sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menuProfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuProfil1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
            .addComponent(menuPelanggan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuPengguna, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuPaket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuDesa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuPengajuan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuTagihan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuTiketGangguan, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
            .addComponent(menuLaporan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(sideBarLayout.createSequentialGroup()
                .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1)))
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2)))
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        sideBarLayout.setVerticalGroup(
            sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideBarLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(menuDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(menuPelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuPengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuPaket, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuDesa, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel3)
                .addGroup(sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(menuPengajuan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(sideBarLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuTiketGangguan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(menuProfil, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(menuProfil1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        lokasiAdmin.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout lokasiAdminLayout = new javax.swing.GroupLayout(lokasiAdmin);
        lokasiAdmin.setLayout(lokasiAdminLayout);
        lokasiAdminLayout.setHorizontalGroup(
            lokasiAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 825, Short.MAX_VALUE)
        );
        lokasiAdminLayout.setVerticalGroup(
            lokasiAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 719, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(sideBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lokasiAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lokasiAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(sideBar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void menuDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuDashboardActionPerformed
        tampilPanel(new panelAdmin.dashboard());
    }//GEN-LAST:event_menuDashboardActionPerformed

    private void menuPelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPelangganActionPerformed
        tampilPanel(new panelAdmin.pelanggan());
    }//GEN-LAST:event_menuPelangganActionPerformed

    private void menuPenggunaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPenggunaActionPerformed
        tampilPanel(new panelAdmin.pengguna());
    }//GEN-LAST:event_menuPenggunaActionPerformed

    private void menuPaketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPaketActionPerformed
        tampilPanel(new panelAdmin.paket());
    }//GEN-LAST:event_menuPaketActionPerformed

    private void menuDesaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuDesaActionPerformed
        tampilPanel(new panelAdmin.desa());
    }//GEN-LAST:event_menuDesaActionPerformed

    private void menuPengajuanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPengajuanActionPerformed
        tampilPanel(new panelAdmin.pengajuan());
    }//GEN-LAST:event_menuPengajuanActionPerformed

    private void menuTagihanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuTagihanActionPerformed
        tampilPanel(new panelAdmin.tagihan());
    }//GEN-LAST:event_menuTagihanActionPerformed

    private void menuTiketGangguanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuTiketGangguanActionPerformed
        tampilPanel(new panelAdmin.tiketGangguan());
    }//GEN-LAST:event_menuTiketGangguanActionPerformed

    private void menuLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuLaporanActionPerformed
        tampilPanel(new panelAdmin.laporan());
    }//GEN-LAST:event_menuLaporanActionPerformed

    private void menuProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuProfilActionPerformed
        tampilPanel(new panelAdmin.profil());
    }//GEN-LAST:event_menuProfilActionPerformed

    private void menuProfil1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuProfil1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_menuProfil1ActionPerformed

    public static void main(String args[]) {
        Theme.install();

        java.awt.EventQueue.invokeLater(() -> new Admin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JPanel lokasiAdmin;
    private javax.swing.JButton menuDashboard;
    private javax.swing.JButton menuDesa;
    private javax.swing.JButton menuLaporan;
    private javax.swing.JButton menuPaket;
    private javax.swing.JButton menuPelanggan;
    private javax.swing.JButton menuPengajuan;
    private javax.swing.JButton menuPengguna;
    private javax.swing.JButton menuProfil;
    private javax.swing.JButton menuProfil1;
    private javax.swing.JButton menuTagihan;
    private javax.swing.JButton menuTiketGangguan;
    private javax.swing.JPanel sideBar;
    // End of variables declaration//GEN-END:variables
}
