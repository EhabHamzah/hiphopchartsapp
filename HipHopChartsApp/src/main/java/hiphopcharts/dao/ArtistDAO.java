package hiphopcharts.dao;

import hiphopcharts.db.DBConnection;
import hiphopcharts.model.Artist;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistDAO {

    public void insertArtist(Artist a) throws SQLException {
        String sql = "INSERT INTO artists (artist_name, hometown, debut_year, record_label) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getArtistName());
            ps.setString(2, a.getHometown());
            ps.setInt(3, a.getDebutYear());
            ps.setString(4, a.getRecordLabel());
            ps.executeUpdate();
        }
    }

    public List<Artist> getAllArtists() throws SQLException {
        List<Artist> list = new ArrayList<>();
        String sql = "SELECT * FROM artists ORDER BY id_artist";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Artist(
                        rs.getInt("id_artist"),
                        rs.getString("artist_name"),
                        rs.getString("hometown"),
                        rs.getInt("debut_year"),
                        rs.getString("record_label")
                ));
            }
        }
        return list;
    }
}