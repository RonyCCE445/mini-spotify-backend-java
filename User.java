import java.util.*;

public class User {
    private final int userId;
    private static int nextId = 1;

    private String userName;


    private ArrayList <PlayList> playlists;
    private HashSet <String> favouriteArtists;


        User(String userName){
            this.userName = userName;
            userId = nextId;
            nextId++;

            playlists = new ArrayList<>();
            favouriteArtists = new HashSet<>();

    }
    
    public void addToPlaylist(PlayList playlist){

        playlists.add(playlist);

        System.out.println("Playlist "+playlist.toString()+" Added to your playlists");

    }

    @Override
    public String toString(){
        return "User ID: "+userId + "\nUsername: "+userName;
    }

    public void displayUser(){
       System.out.println(this);

        if(playlists.isEmpty()){
            System.out.println("No Playlists found!!");
            return;
        }

        else{
            for( PlayList playlist: playlists){
                System.out.println(playlist);
            }
        }


    }

    public void addfavouriteArtist(String Artist){
            favouriteArtists.add(Artist);
            if(favouriteArtists.add(Artist)){
                    System.out.println(Artist+" added to your Favourite Artists!");
            }
            else{
    System.out.println(Artist+" Already in your favourite Artists!");
        }
            
    }

    public void displayfavouriteArtist(){
        if(favouriteArtists.isEmpty()){
            System.out.println("No favourite artists added");
            return;
        }

        else{
             for(String favartist: favouriteArtists){
            System.out.println(favartist);

            }

        }
    }



}
