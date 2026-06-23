import java.util.*;
public class MusicLibrary {
  private  ArrayList<Song> allSongs;
  private HashMap<Integer, Integer> songPlayCount;

   public MusicLibrary(){
    allSongs = new ArrayList<>();
    songPlayCount = new HashMap<>();

  }
  public void addSong(Song song){
    int songId = song.getSongId();
    allSongs.add(song);
    songPlayCount.put(songId, 0);


  }

  public void displayAllSongs(){
    if(allSongs.isEmpty()) {
        System.out.println("No Songs Found!!");
    
  }
  else{
        for(Song song: allSongs){
        System.out.println(song);
    }
  }

}

public void searchSong(String Searchtitle){
    boolean found = false;

    if(allSongs.isEmpty()){
        System.out.println("No Songs Found!!");
    }

    else{
    for(Song song : allSongs){
   
            
            if(song.getTitle().equalsIgnoreCase(Searchtitle)){
            System.out.println(song);
            found =true;

        }

    }
    if(!found){
        System.out.println("Not Found!");
              }
        }
}

public void removeSongById(int searchId){
    Song songToRemove = null;
    if(allSongs.isEmpty()){
        System.out.println("No Songs Found!!");
    }

    else{
        for( Song song: allSongs){
            if(song.getSongId()==searchId){
                songToRemove = song;
          
                break;
            }
        }

        if (songToRemove==null) {
            System.out.println("Not found");
        }

       else{
            allSongs.remove(songToRemove);
            System.out.println("Song removed Successfully!");
        }



    }

}

 public void playSong(int songToPlay){
    boolean found = false;
    
    if(allSongs.isEmpty()){
        System.out.println("No Songs in the list ");
        return;
    }
    else{
        for( Song curr_song: allSongs){
            
         if(songToPlay == curr_song.getSongId()){
            int count = songPlayCount.get(songToPlay);
            count++;
            songPlayCount.put(curr_song.getSongId(), count);
            found =true;
            System.out.println("Now Playing: "+curr_song.getTitle());
            break;

                    }
                }
    }   
    if(found == false){
        System.out.println("No Songs Found!");
    }
    
 }

public Song getMostPlayedSong() {

    int highestPlayCount = 0;
    int mostPlayedSongId = -1;

    for (Map.Entry<Integer, Integer> entry : songPlayCount.entrySet()) {

        int currentSongId = entry.getKey();
        int currentPlayCount = entry.getValue();

        if (currentPlayCount > highestPlayCount) {

            highestPlayCount = currentPlayCount;
            mostPlayedSongId = currentSongId;

        }
    }

    if (mostPlayedSongId == -1) {
        return null;
    }

    for (Song song : allSongs) {

        if (song.getSongId() == mostPlayedSongId) {
            return song;
        }

    }

    return null;
}
}

