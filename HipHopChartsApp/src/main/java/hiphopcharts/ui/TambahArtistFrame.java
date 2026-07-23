package hiphopcharts.ui;

import hiphopcharts.dao.ArtistDAO;
import hiphopcharts.model.Artist;
import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class TambahArtistFrame extends JFrame {

    private JTextField txtName, txtHometown, txtYear, txtLabel;

    public TambahArtistFrame() {
        setTitle("Tambah Artist");
        setSize(350, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Nama Artis:"));
        txtName = new JTextField();
        panel.add(txtName);

        panel.add(new JLabel("Kota Asal:"));
        txtHometown = new JTextField();
        panel.add(txtHometown);

        panel.add(new JLabel("Tahun Debut:"));
        txtYear = new JTextField();
        panel.add(txtYear);

        panel.add(new JLabel("Record Label:"));
        txtLabel = new JTextField();
        panel.add(txtLabel);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(e -> simpanData());
        panel.add(new JLabel());
        panel.add(btnSimpan);

        add(panel);
    }

    private void simpanData() {
        String name = txtName.getText().trim();
        String hometown = txtHometown.getText().trim();
        String yearStr = txtYear.getText().trim();
        String label = txtLabel.getText().trim();

        if (name.isEmpty() || yearStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama artis dan tahun debut wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearStr);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Tahun debut harus berupa angka!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Artist a = new Artist();
            a.setArtistName(name);
            a.setHometown(hometown);
            a.setDebutYear(year);
            a.setRecordLabel(label);
            new ArtistDAO().insertArtist(a);
            JOptionPane.showMessageDialog(this, "Artist berhasil ditambahkan!");
            txtName.setText(""); txtHometown.setText(""); txtYear.setText(""); txtLabel.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}