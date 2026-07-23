package hiphopcharts.model;

import java.sql.Date;

public class ChartEntry {
    private int idEntry;
    private int rankPosition;
    private String songTitle;
    private int idArtist;
    private String artistName; // hasil JOIN, hanya untuk ditampilkan
    private Date weekDate;
    private int weeksOnChart;

    public ChartEntry() {}

    public int getIdEntry() { return idEntry; }
    public void setIdEntry(int idEntry) { this.idEntry = idEntry; }
    public int getRankPosition() { return rankPosition; }
    public void setRankPosition(int rankPosition) { this.rankPosition = rankPosition; }
    public String getSongTitle() { return songTitle; }
    public void setSongTitle(String songTitle) { this.songTitle = songTitle; }
    public int getIdArtist() { return idArtist; }
    public void setIdArtist(int idArtist) { this.idArtist = idArtist; }
    public String getArtistName() { return artistName; }
    public void setArtistName(String artistName) { this.artistName = artistName; }
    public Date getWeekDate() { return weekDate; }
    public void setWeekDate(Date weekDate) { this.weekDate = weekDate; }
    public int getWeeksOnChart() { return weeksOnChart; }
    public void setWeeksOnChart(int weeksOnChart) { this.weeksOnChart = weeksOnChart; }
}