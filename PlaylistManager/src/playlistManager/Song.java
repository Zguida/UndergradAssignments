package playlistManager;

public class Song {
    private String songName;
    private String artist;

    public Song(){
    }
    public Song(String songName, String artist){
        this.songName = songName;
        this.artist = artist;
    }
    public String getSongName() {
        return this.songName;
    }
    public String getArtist() {
        return this.artist;
    }
    public void setSongName(String songName) {
        this.songName = songName;
    }
    public void setArtist(String artist) {
        this.artist = artist;
    }
    @Override
    public String toString(){
        return String.format("Song Name: %s\nArtist: %s", this.songName, this.artist);
    }
    public String textFileString(){
        return String.format("%s,%s", this.getSongName(), this.getArtist());
    }

}
