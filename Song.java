public class Song {
    final private int songId;
    static int nextId = 1;
    private String title;
    private String artist;
    private String genre;
    private int duration;

    public Song(String title, String artist, String genre, int duration){

        
        this.title = title;
        this.genre = genre;
        this.artist = artist;
        this.duration = duration;

        songId = nextId;
        nextId++;
    }
    public int getSongId(){
        return songId;
    }
    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist;
    }
    public String getGenre(){
        return genre;
    }
    public int getDuration(){
        return duration;
    }

    @Override
    public String toString(){
        return "Song ID: "+songId+" | "
        + "Song name : "+title+ " | "
        +" Artist: "+artist+" | "
        +" Genre: "+genre+ " | "
        +" Duration: "+duration+" Minutes";
        
    }

}
