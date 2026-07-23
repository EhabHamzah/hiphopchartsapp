package hiphopcharts.ui;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Hip-Hop Charts Manager");
        setSize(400, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        JButton btnTampilUser = new JButton("Tampil Data Users");
        JButton btnTambahUser = new JButton("Tambah Data Users");
        JButton btnTampilArtist = new JButton("Tampil Data Artists");
        JButton btnTambahArtist = new JButton("Tambah Data Artists");
        JButton btnTampilChart = new JButton("Tampil Chart Entries");
        JButton btnTambahChart = new JButton("Tambah Chart Entries");

        btnTampilUser.addActionListener(e -> new TampilUserFrame().setVisible(true));
        btnTambahUser.addActionListener(e -> new TambahUserFrame().setVisible(true));
        btnTampilArtist.addActionListener(e -> new TampilArtistFrame().setVisible(true));
        btnTambahArtist.addActionListener(e -> new TambahArtistFrame().setVisible(true));
        btnTampilChart.addActionListener(e -> new TampilChartFrame().setVisible(true));
        btnTambahChart.addActionListener(e -> new TambahChartFrame().setVisible(true));

        add(btnTampilUser);
        add(btnTambahUser);
        add(btnTampilArtist);
        add(btnTambahArtist);
        add(btnTampilChart);
        add(btnTambahChart);
    }
}