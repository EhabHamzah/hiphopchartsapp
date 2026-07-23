package hiphopcharts.ui;

import hiphopcharts.dao.ArtistDAO;
import hiphopcharts.dao.ChartEntryDAO;
import hiphopcharts.model.Artist;
import hiphopcharts.model.ChartEntry;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class TambahChartFrame extends JFrame {

    private JTextField txtRank, txtSong, txtDate, txtWeeks;
    private JComboBox<Artist> comboArtist;

    public TambahChartFrame() {
        setTitle("Tambah Chart Entry");
        setSize(380, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(6, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(new JLabel("Rank (1-100):"));
        txtRank = new JTextField();
        panel.add(txtRank);

        panel.add(new JLabel("Judul Lagu:"));
        txtSong = new JTextField();
        panel.add(txtSong);

        panel.add(new JLabel("Artis:"));
        comboArtist = new JComboBox<>();
        loadArtistOptions();
        panel.add(comboArtist);

        panel.add(new JLabel("Tanggal (yyyy-MM-dd):"));
        txtDate = new JTextField();
        panel.add(txtDate);

        panel.add(new JLabel("Minggu di Chart:"));
        txtWeeks = new JTextField();
        panel.add(txtWeeks);

        JButton btnSimpan = new JButton("Simpan");
        btnSimpan.addActionListener(e -> simpanData());
        panel.add(new JLabel());
        panel.add(btnSimpan);

        add(panel);
    }

    // dropdown artist diambil dari tabel artists - ini penghubung antar tabel (foreign key)
    private void loadArtistOptions() {
        try {
            List<Artist> artists = new ArtistDAO().getAllArtists();
            for (Artist a : artists) comboArtist.addItem(a);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal ambil data artis: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
        // supaya combo box menampilkan nama, bukan alamat objek
        comboArtist.setRenderer(new DefaultListCellRendererArtist());
    }

    private void simpanData() {
        String rankStr = txtRank.getText().trim();
        String song = txtSong.getText().trim();
        String dateStr = txtDate.getText().trim();
        String weeksStr = txtWeeks.getText().trim();
        Artist selectedArtist = (Artist) comboArtist.getSelectedItem();

        if (rankStr.isEmpty() || song.isEmpty() || dateStr.isEmpty() || selectedArtist == null) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi!", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            ChartEntry entry = new ChartEntry();
            entry.setRankPosition(Integer.parseInt(rankStr));
            entry.setSongTitle(song);
            entry.setIdArtist(selectedArtist.getIdArtist());
            entry.setWeekDate(Date.valueOf(dateStr)); // format wajib yyyy-MM-dd
            entry.setWeeksOnChart(weeksStr.isEmpty() ? 1 : Integer.parseInt(weeksStr));
            new ChartEntryDAO().insertEntry(entry);
            JOptionPane.showMessageDialog(this, "Chart entry berhasil ditambahkan!");
            txtRank.setText(""); txtSong.setText(""); txtDate.setText(""); txtWeeks.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Rank dan minggu harus angka!", "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Format tanggal salah. Gunakan yyyy-MM-dd", "Validasi", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}