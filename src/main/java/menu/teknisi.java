package menu;

import main.Theme;
import panelTeknisi.dashboard;
import panelTeknisi.pemasangan;
import panelTeknisi.tiketDitugaskan;
import panelTeknisi.profil;

public class teknisi extends javax.swing.JFrame {

    public teknisi() {
        initComponents();
        lokasiAdmin.setLayout(new java.awt.BorderLayout());
        tampilPanel(new panelTeknisi.dashboard());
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
        menuPemasangan = new javax.swing.JButton();
        menuTiketDitugaskan = new javax.swing.JButton();
        menuProfil = new javax.swing.JButton();
        lokasiAdmin = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Teknisi");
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

        menuPemasangan.setBackground(new java.awt.Color(43, 53, 64));
        menuPemasangan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuPemasangan.setForeground(new java.awt.Color(255, 255, 255));
        menuPemasangan.setText("         Pemasangan");
        menuPemasangan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuPemasangan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuPemasangan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuPemasangan.addActionListener(this::menuPemasanganActionPerformed);

        menuTiketDitugaskan.setBackground(new java.awt.Color(43, 53, 64));
        menuTiketDitugaskan.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        menuTiketDitugaskan.setForeground(new java.awt.Color(255, 255, 255));
        menuTiketDitugaskan.setText("         Tiket Ditugaskan");
        menuTiketDitugaskan.setBorder(javax.swing.BorderFactory.createCompoundBorder());
        menuTiketDitugaskan.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        menuTiketDitugaskan.setMargin(new java.awt.Insets(2, 50, 3, 14));
        menuTiketDitugaskan.addActionListener(this::menuTiketDitugaskanActionPerformed);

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
            .addComponent(menuPemasangan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(menuTiketDitugaskan, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
            .addComponent(menuProfil, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        sideBarLayout.setVerticalGroup(
            sideBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sideBarLayout.createSequentialGroup()
                .addContainerGap(100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuPemasangan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuTiketDitugaskan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(menuProfil, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(148, Short.MAX_VALUE))
        );

        lokasiAdmin.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout lokasiAdminLayout = new javax.swing.GroupLayout(lokasiAdmin);
        lokasiAdmin.setLayout(lokasiAdminLayout);
        lokasiAdminLayout.setHorizontalGroup(
            lokasiAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 511, Short.MAX_VALUE)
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
        tampilPanel(new panelTeknisi.dashboard());
    }//GEN-LAST:event_menuDashboardActionPerformed

    private void menuPemasanganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuPemasanganActionPerformed
        tampilPanel(new panelTeknisi.pemasangan());
    }//GEN-LAST:event_menuPemasanganActionPerformed

    private void menuTiketDitugaskanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuTiketDitugaskanActionPerformed
        tampilPanel(new panelTeknisi.tiketDitugaskan());
    }//GEN-LAST:event_menuTiketDitugaskanActionPerformed

    private void menuProfilActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_menuProfilActionPerformed
        tampilPanel(new panelTeknisi.profil());
    }//GEN-LAST:event_menuProfilActionPerformed

    public static void main(String args[]) {
        Theme.install();

        java.awt.EventQueue.invokeLater(() -> new teknisi().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel lokasiAdmin;
    private javax.swing.JButton menuDashboard;
    private javax.swing.JButton menuPemasangan;
    private javax.swing.JButton menuProfil;
    private javax.swing.JButton menuTiketDitugaskan;
    private javax.swing.JPanel sideBar;
    // End of variables declaration//GEN-END:variables
}
