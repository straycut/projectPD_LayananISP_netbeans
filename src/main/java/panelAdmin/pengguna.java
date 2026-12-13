package panelAdmin;

import dao.UserDAO;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.User;
import service.AuthException;
import service.AuthService;

/**
 * Manajemen akun teknisi. Akun teknisi hanya dapat dibuat dari sini (admin).
 * View tidak mengakses SQL; semua lewat DAO/service.
 */
public class pengguna extends javax.swing.JPanel {

    private static final java.util.logging.Logger logger
            = java.util.logging.Logger.getLogger(pengguna.class.getName());

    public pengguna() {
        initComponents();
        muatData();
    }

    private void muatData() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0);
        try {
            List<User> teknisi = new UserDAO().listByRole("TEKNISI");
            for (User u : teknisi) {
                model.addRow(new Object[]{
                    u.getId(), u.getUsername(), u.getNama(), u.getNoHp(),
                    u.isAktif() ? "Aktif" : "Nonaktif"
                });
            }
        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "Gagal memuat teknisi", e);
            JOptionPane.showMessageDialog(this,
                    "Gagal memuat data teknisi: " + e.getMessage(),
                    "Kesalahan database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void kosongkanForm() {
        txtUsername.setText("");
        txtPassword.setText("");
        txtNama.setText("");
        txtHp.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabelUser = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        jLabelPass = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jLabelNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        jLabelHp = new javax.swing.JLabel();
        txtHp = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnToggle = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Manajemen Pengguna");

        jLabel2.setText("Akun teknisi dapat dibuat, dinonaktifkan, dan dipakai untuk penugasan.");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Username", "Nama", "No. HP", "Status"}
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jLabelUser.setText("Username");

        jLabelPass.setText("Kata sandi");

        jLabelNama.setText("Nama teknisi");

        jLabelHp.setText("No. HP");

        btnTambah.setText("Tambah teknisi");
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnToggle.setText("Aktif / nonaktifkan");
        btnToggle.addActionListener(this::btnToggleActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(jLabelUser)
                                                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabelPass)
                                                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabelNama)
                                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(jLabelHp)
                                                .addComponent(txtHp, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnTambah)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(btnToggle)))
                                .addContainerGap())
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addGap(15, 15, 15)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelUser)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtUsername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelPass)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelNama)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelHp)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtHp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(btnTambah)
                                        .addComponent(btnToggle))
                                .addContainerGap(40, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        try {
            new AuthService().addTeknisi(txtUsername.getText(), txtPassword.getPassword(),
                    txtNama.getText(), txtHp.getText(), null);
            JOptionPane.showMessageDialog(this, "Akun teknisi berhasil ditambahkan.");
            kosongkanForm();
            muatData();
        } catch (AuthException e) {
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Gagal menambah teknisi", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnToggleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnToggleActionPerformed
        int row = jTable1.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Pilih baris teknisi terlebih dahulu.",
                    "Belum ada pilihan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        long id = ((Number) model.getValueAt(row, 0)).longValue();
        boolean aktif = "Aktif".equals(model.getValueAt(row, 4));
        try {
            new UserDAO().setAktif(id, !aktif);
            muatData();
        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, "Gagal mengubah status teknisi", e);
            JOptionPane.showMessageDialog(this,
                    "Gagal mengubah status akun: " + e.getMessage(),
                    "Kesalahan database", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnToggleActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnToggle;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelHp;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelPass;
    private javax.swing.JLabel jLabelUser;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField txtHp;
    private javax.swing.JTextField txtNama;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
