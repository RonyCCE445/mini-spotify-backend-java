import java.util.*;


public class PlayList {
    private String playListName;

    final private int playListId;
    static int nextPlayListId =1;
    private ArrayList<Song> playListSongs;

  public PlayList(String playListName){
        this.playListName = playListName;
        playListSongs = new ArrayList<>();
        playListId = nextPlayListId;
        nextPlayListId++;
    }

    public String getPlaylistName(){
        return playListName;
    }

    public int getPlayListId(){
        return playListId;
    }

    public int getTotalDuration(){
        int total = 0;
        for(Song song: playListSongs){
            total+= song.getDuration();
        }
        return total;
    }

    public void addSong(Song song){
        playListSongs.add(song);

    }


    public void removePlaylistSongById(int searchId){
    Song songToRemove = null;
        if(playListSongs.isEmpty()){
        System.out.println("No Songs Found!!");
        return;
        }

        else{
        for( Song song: playListSongs){
            if(song.getSongId()==searchId){
                songToRemove = song;
          
                break;
            }
        }

        if (songToRemove==null) {
            System.out.println("Not found");
        }

       else{
            playListSongs.remove(songToRemove);
            System.out.println("Song removed Successfully!");
        }


        }
    }


    public void displayPlaylist(){
    if(playListSongs.isEmpty()) {
        System.out.println("No Songs Found!!");
    
  }
  else{
        System.out.println("PlayList Id: "+playListId);
        System.out.println("PlayList Name: "+playListName);
            for(Song song: playListSongs){
      
                System.out.println(song);
    }
  }

}
    @Override
    public String toString(){
        return playListName;
    }
}
