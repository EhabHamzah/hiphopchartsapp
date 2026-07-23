package hiphopcharts.dao;

import hiphopcharts.db.DBConnection;
import hiphopcharts.model.Artist;
import hiphopcharts.model.ChartEntry;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChartEntryDAO {

    public void insertEntry(ChartEntry e) throws SQLException {
        String sql = "INSERT INTO chart_entries (rank_position, song_title, id_artist, week_date, weeks_on_chart) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getRankPosition());
            ps.setString(2, e.getSongTitle());
            ps.setInt(3, e.getIdArtist());
            ps.setDate(4, e.getWeekDate());
            ps.setInt(5, e.getWeeksOnChart());
            ps.executeUpdate();
        }
    }

    // JOIN ke artists supaya nama artis ikut tampil, bukan cuma ID
    public List<ChartEntry> getAllEntries() throws SQLException {
        List<ChartEntry> list = new ArrayList<>();
        String sql = "SELECT c.*, a.artist_name FROM chart_entries c " +
                     "JOIN artists a ON c.id_artist = a.id_artist " +
                     "ORDER BY c.rank_position";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ChartEntry e = new ChartEntry();
                e.setIdEntry(rs.getInt("id_entry"));
                e.setRankPosition(rs.getInt("rank_position"));
                e.setSongTitle(rs.getString("song_title"));
                e.setIdArtist(rs.getInt("id_artist"));
                e.setArtistName(rs.getString("artist_name"));
                e.setWeekDate(rs.getDate("week_date"));
                e.setWeeksOnChart(rs.getInt("weeks_on_chart"));
                list.add(e);
            }
        }
        return list;
    }

    // untuk isi dropdown artis di TambahChartFrame
    public List<Artist> getArtistOptions() throws SQLException {
        return new ArtistDAO().getAllArtists();
    }
}