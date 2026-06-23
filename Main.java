public class Main {
    public static void main(String[] args) {

        // Create Library
        MusicLibrary library = new MusicLibrary();

        // Create Songs
        Song s1 = new Song("Believer", "Imagine Dragons", "Rock", 3);
        Song s2 = new Song("Numb", "Linkin Park", "Rock", 4);
        Song s3 = new Song("Fix You", "Coldplay", "Alternative", 5);
        Song s4 = new Song("Yellow", "Coldplay", "Alternative", 4);

        // Add Songs to Library
        library.addSong(s1);
        library.addSong(s2);
        library.addSong(s3);
        library.addSong(s4);

        System.out.println("\n===== ALL SONGS =====");
        library.displayAllSongs();

        // Search
        System.out.println("\n===== SEARCH SONG =====");
        library.searchSong("Numb");

        // Create User
        User user1 = new User("Koustav");

        // Add Favourite Artists
        user1.addfavouriteArtist("Coldplay");
        user1.addfavouriteArtist("Linkin Park");
        user1.addfavouriteArtist("Coldplay"); // HashSet prevents duplicate

        System.out.println("\n===== USER DETAILS =====");
        user1.displayUser();

        System.out.println("\n===== FAVOURITE ARTISTS =====");
        user1.displayfavouriteArtist();

        // Create Playlists
        PlayList workout = new PlayList("Workout Mix");
        PlayList chill = new PlayList("Chill Mix");

        // Add Songs to Playlists
        workout.addSong(s1);
        workout.addSong(s2);

        chill.addSong(s3);
        chill.addSong(s4);

        // Add Playlists to User
        user1.addToPlaylist(workout);
        user1.addToPlaylist(chill);

        System.out.println("\n===== WORKOUT PLAYLIST =====");
        workout.displayPlaylist();

        System.out.println("\n===== CHILL PLAYLIST =====");
        chill.displayPlaylist();

        // Play Songs
        System.out.println("\n===== PLAYING SONGS =====");

        library.playSong(1);
        library.playSong(1);
        library.playSong(1);

        library.playSong(3);
        library.playSong(3);

        library.playSong(2);

        // Most Played Song
        System.out.println("\n===== MOST PLAYED SONG =====");

        Song topSong = library.getMostPlayedSong();

        if(topSong != null){
            System.out.println(topSong);
        }
        else{
            System.out.println("No songs have been played yet.");
        }
    }
}