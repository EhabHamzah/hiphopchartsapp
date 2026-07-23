package hiphopcharts.ui;

import hiphopcharts.dao.UserDAO;
import hiphopcharts.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class TampilUserFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public TampilUserFrame() {
        setTitle("Data Users");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new Object[]{"ID", "Username", "Full Name", "Role"}, 0);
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
            List<User> users = new UserDAO().getAllUsers();
            for (User u : users) {
                model.addRow(new Object[]{u.getIdUser(), u.getUsername(), u.getFullName(), u.getRole()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal ambil data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}