package hiphopcharts.model;

public class Artist {
    private int idArtist;
    private String artistName;
    private String hometown;
    private int debutYear;
    private String recordLabel;

    public Artist() {}

    public Artist(int idArtist, String artistName, String hometown, int debutYear, String recordLabel) {
        this.idArtist = idArtist;
        this.artistName = artistName;
        this.hometown = hometown;
        this.debutYear = debutYear;
        this.recordLabel = recordLabel;
    }

    public int getIdArtist() { return idArtist; }
    public void setIdArtist(int idArtist) { this.idArtist = idArtist; }
    public String getArtistName() { return artistName; }
    public void setArtistName(String artistName) { this.artistName = artistName; }
    public String getHometown() { return hometown; }
    public void setHometown(String hometown) { this.hometown = hometown; }
    public int getDebutYear() { return debutYear; }
    public void setDebutYear(int debutYear) { this.debutYear = debutYear; }
    public String getRecordLabel() { return recordLabel; }
    public void setRecordLabel(String recordLabel) { this.recordLabel = recordLabel; }
}