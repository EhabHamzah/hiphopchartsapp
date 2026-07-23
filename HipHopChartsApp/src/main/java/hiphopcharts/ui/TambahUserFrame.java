package hiphopcharts.ui;

import hiphopcharts.dao.UserDAO;
import hiphopcharts.model.User;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class TambahUserFrame extends JFrame {

    private JTextField txtUsername, txtFullName;
    private JPasswordField txtPassword;
    private JComboBox<String> comboRole;

    public TambahUserFrame() {
        setTitle("Tambah User");
        setSize(350, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        panel.add(new JLabel("Full Name:"));
        txtFullName = new JTextField();
        panel.add(txtFullName);

        panel.add(new JLabel("Role:"));
        comboRole = new JComboBox<>(new String[]{"admin", "editor", "viewer"});
        panel.add(comboRole);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(e -> simpanData());
        panel.add(new JLabel());
        panel.add(btnSimpan);

        add(panel);
    }

    private void simpanData() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String fullName = txtFullName.getText().trim();

        // validasi sederhana - ini contoh "tambahan diluar modul" yang bisa kamu jelaskan di laporan
        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            User u = new User();
            u.setUsername(username);
            u.setPassword(password);
            u.setFullName(fullName);
            u.setRole((String) comboRole.getSelectedItem());
            new UserDAO().insertUser(u);
            JOptionPane.showMessageDialog(this, "User berhasil ditambahkan!");
            txtUsername.setText(""); txtPassword.setText(""); txtFullName.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}