package hiphopcharts.ui;

import hiphopcharts.dao.ChartEntryDAO;
import hiphopcharts.model.ChartEntry;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TampilChartFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public TampilChartFrame() {
        setTitle("Hip-Hop Weekly Chart");
        setSize(750, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "Rank", "Lagu", "Artis", "Minggu", "Minggu di Chart"}, 0);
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
            List<ChartEntry> entries = new ChartEntryDAO().getAllEntries();
            for (ChartEntry e : entries) {
                model.addRow(new Object[]{
                        e.getIdEntry(), e.getRankPosition(), e.getSongTitle(),
                        e.getArtistName(), e.getWeekDate(), e.getWeeksOnChart()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal ambil data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}