package hiphopcharts.ui;

import hiphopcharts.dao.ArtistDAO;
import hiphopcharts.model.Artist;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TampilArtistFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public TampilArtistFrame() {
        setTitle("Data Artists");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "Nama Artis", "Kota Asal", "Debut", "Label"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnRefresh = new JButton("Refresh");
        btnRefresh.addActionListener(e -> loadData());
        JPanel panelBottom = new JPanel();
        panelBottom.add(btnRefresh);
        add(panelBottom, BorderLayout.SOUTH);

        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            List<Artist> artists = new ArtistDAO().getAllArtists();
            for (Artist a : artists) {
                model.addRow(new Object[]{a.getIdArtist(), a.getArtistName(), a.getHometown(), a.getDebutYear(), a.getRecordLabel()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal ambil data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}