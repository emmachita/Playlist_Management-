package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.Song;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Playlist;

public class Main {
    private Playlist playlist;
    private static final String JSON_STORE = "./data/playlist.json";
    private boolean running;

    Scanner input = new Scanner(System.in);

    //EFFECTS: starts/runs the project
    public Main() { 
        playlist = new Playlist("Playlist");
        start();
    }

    //EFFECTS: displays the menu options
    public void menu() {
        System.out.println(" ");
        System.out.println("          Menu           ");
        System.out.println("-------------------------");
        System.out.println("(1) Create playlist");
        System.out.println("(2) Add a song");
        System.out.println("(3) Remove a song");
        System.out.println("(4) View songs in playlist");
        System.out.println("(5) Check how long is the playlist in seconds");
        System.out.println("(6) Search for song by name in playlist");
        System.out.println("(7) Search for song by artist in playlist");
        System.out.println("(8) Save your playlist");
        System.out.println("(9) Load your playlist");
        System.out.println("(10) Quit");
        System.out.println("--------------------------");
        System.out.println("Enter your choice by number!");
    }

    //MODIFIES: this
    //EFFECTS: creates a new playlist
    public void createPlaylist() {
        System.out.println("Enter playlists name.");
        String playlistName = input.nextLine();

        playlist = new Playlist(playlistName);
        System.out.println("You created a playlist!");
    }

    //MODIFIES: this
    //EFFECTS: adds a song to playlist
    public void addSong() {
        System.out.println("What is the songs name ?");
        String songName = input.nextLine();

        System.out.println("Who is the artist ?");
        String songArtist = input.nextLine();

        System.out.println("What is the genre ?");
        String songGenre = input.nextLine();

        System.out.println("How long is the song in seconds ?");
        int songTime = input.nextInt();

        input.nextLine();
                    
        Song song = new Song(songName, songArtist, songGenre, songTime);
        playlist.addSong(song);
        System.out.println("You added a song!");
    }

    //MODIFIES: this
    //EFFECTS: removes a song from playlist
    public void removeSong() {
        System.out.println("Which song would you like to delete?");
        String songName = input.nextLine();

        for (Song s : playlist.nameSearch(songName)) { 
            playlist.removeSong(s);
        }

        System.out.println("Song was deleted!");
    }

    //EFFECTS: displays all songs in playlist
    public void viewSongs() {
        playlist.displaySongs();
    }

    public void time() {
        int totalTime = playlist.getTotalTime();
        System.out.println("The total time in seconds is " + totalTime);
    }

    //EFFECTS: searches for specfied song by name
    public void searchName() {
        System.out.println("What's the name of the song");
        String songName = input.nextLine();

        for (Song s : playlist.nameSearch(songName)) {
            s.displaySong();
        }
        System.out.println("Found the song!");
    }

    //EFFECTS: searches for specified song by artist
    public void searchArtist() {
        System.out.println("Who is the artist of the song");
        String songArtist = input.nextLine();

        for (Song s : playlist.artistSearch(songArtist)) {
            s.displaySong();
        }

        System.out.println("Found the song!");
    }

    public void savePlaylist() {
        JsonWriter jsonWriter = new JsonWriter(JSON_STORE);
        
        try {
            jsonWriter.open();
            jsonWriter.write(playlist);
            jsonWriter.close();
            System.out.println("Saved Playlist " + playlist.getName() + " to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to save your playlist to: " + JSON_STORE);
        }
    }

    public void loadPlaylist() {
        JsonReader jsonReader = new JsonReader(JSON_STORE);

        try {
            playlist = jsonReader.read();
            System.out.println("Loaded Playlist " + playlist.getName() + " from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to retreive playlist from file: " + JSON_STORE);
        }
    }

    //EFFECTS: starts the main program
    public void start() {
        running = true;
        
        while (running) {
            menu();
            int userInput = input.nextInt();
            input.nextLine();

            choices(userInput);
        }
    }

    //EFFECTS: runs specficed method given by userInput
    @SuppressWarnings("methodlength")
    public void choices(int userInput) {
        switch (userInput) {
            case 1: 
                createPlaylist();
                break;
            case 2: 
                addSong(); 
                break;
            case 3: 
                removeSong(); 
                break;
            case 4: 
                viewSongs(); 
                break;
            case 5: 
                time(); 
                break;
            case 6: 
                searchName();
                break;
            case 7: 
                searchArtist(); 
                break;
            case 8: 
                savePlaylist();
                break;
            case 9: 
                loadPlaylist();
                break;
            case 10: 
                running = false;
                break;
        }
    }

    public static void main(String[] args) throws Exception {
        new Main();
    }
}
