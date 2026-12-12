package menu;

import main.Theme;
import panelPelanggan.dashboard;
import panelPelanggan.katalog;
import panelPelanggan.pembayaran;
import panelPelanggan.tiketGangguan;
import panelPelanggan.riwayat;
import panelPelanggan.profil;

public class pelanggan extends javax.swing.JFrame {

    public pelanggan() {
        initComponents();
        lokasiAdmin.setLayout(new java.awt.BorderLayout());
        tampilPanel(new panelPelanggan.dashboard());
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
        menuKatalog = new javax.swing.JButton();
        menuPembayaran = new javax.swing.JButton();
        menuTiketGangguan = new javax.swing.JButton();
        menuRiwayat = new javax.swing.JButton();
        menuProfil = new javax.swing.JButton();
        lokasiAdmin = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pelanggan");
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

        menuKatalog.setBackground(new java.awt.Color(43, 53, 64));
        menuKatalog.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuKatalog.setForeground(new java.awt.Color(255, 255, 255));
        menuKatalog.setText("         Katalog & Pasang Baru");
        menuKatalog.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuKatalog.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuKatalog.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuKatalog.addActionListener(this::menuKatalogActionPerformed);

        menuPembayaran.setBackground(new java.awt.Color(43, 53, 64));
        menuPembayaran.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPembayaran.setForeground(new java.awt.Color(255, 255, 255));
        menuPembayaran.setText("         Pembayaran");
        menuPembayaran.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPembayaran.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPembayaran.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPembayaran.addActionListener(this::menuPembayaranActionPerformed);

        menuTiketGangguan.setBackground(new java.awt.Color(43, 53, 64));
        menuTiketGangguan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuTiketGangguan.setForeground(new java.awt.Color(255, 255, 255));
        menuTiketGangguan.setText("         Tiket Gangguan");
        menuTiketGangguan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuTiketGangguan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuTiketGangguan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuTiketGangguan.addActionListener(this::menuTiketGangguanActionPerformed);

        menuRiwayat.setBackground(new java.awt.Color(43, 53, 64));
        menuRiwayat.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuRiwayat.setForeground(new java.awt.Color(255, 255, 255));
        menuRiwayat.setText("         Riwayat");
        menuRiwayat.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuRiwayat.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuRiwayat.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuRiwayat.addActionListener(this::menuRiwayatActionPerformed);

        menuProfil.setBackground(new java.awt.Color(43, 53, 64));
        menuProfil.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuProfil.setForeground(new java.awt.Color(255, 255, 255));
        menuProfil.setText("         Profil");
        menuProfil.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuProfil.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuProfil.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuProfil.addActionListener(this::menuProfilActionPerformed);

        javax.swing.GroupLayout sideBarLayout = new javax.swing.GroupLayout(sideBar);
        sideBar.setLayout(sideBarLayout);
        sideBarLayout.setHorizontalGroup(
            sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menuDashboard, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuKatalog, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE)
            .addComponent(menuPembayaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuTiketGangguan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuRiwayat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuProfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        sideBarLayout.setVerticalGroup(
            sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideBarLayout.createSequentialGroup()
                .addContainerGap(100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuKatalog, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuPembayaran, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuTiketGangguan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuProfil, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(148, Short.MAX_VALUE))
        );

        lokasiAdmin.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout lokasiAdminLayout = new javax.swing.GroupLayout(lokasiAdmin);
        lokasiAdmin.setLayout(lokasiAdminLayout);
        lokasiAdminLayout.setHorizontalGroup(
            lokasiAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 513, Short.MAX_VALUE)
        );
        lokasiAdminLayout.setVerticalGroup(
            lokasiAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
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
            .addComponent(sideBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lokasiAdmin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void menuDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuDashboardActionPerformed
        tampilPanel(new panelPelanggan.dashboard());
    }//GEN-LAST:event_menuDashboardActionPerformed

    private void menuKatalogActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuKatalogActionPerformed
        tampilPanel(new panelPelanggan.katalog());
    }//GEN-LAST:event_menuKatalogActionPerformed

    private void menuPembayaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPembayaranActionPerformed
        tampilPanel(new panelPelanggan.pembayaran());
    }//GEN-LAST:event_menuPembayaranActionPerformed

    private void menuTiketGangguanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuTiketGangguanActionPerformed
        tampilPanel(new panelPelanggan.tiketGangguan());
    }//GEN-LAST:event_menuTiketGangguanActionPerformed

    private void menuRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuRiwayatActionPerformed
        tampilPanel(new panelPelanggan.riwayat());
    }//GEN-LAST:event_menuRiwayatActionPerformed

    private void menuProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuProfilActionPerformed
        tampilPanel(new panelPelanggan.profil());
    }//GEN-LAST:event_menuProfilActionPerformed

    public static void main(String args[]) {
        Theme.install();

        java.awt.EventQueue.invokeLater(() -> new pelanggan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel lokasiAdmin;
    private javax.swing.JButton menuDashboard;
    private javax.swing.JButton menuKatalog;
    private javax.swing.JButton menuPembayaran;
    private javax.swing.JButton menuProfil;
    private javax.swing.JButton menuRiwayat;
    private javax.swing.JButton menuTiketGangguan;
    private javax.swing.JPanel sideBar;
    // End of variables declaration//GEN-END:variables
}
