package ui;

import java.util.Scanner;

import model.Song;
import model.Playlist;

public class Main {
    private Playlist playlist;
    Scanner input = new Scanner(System.in);

    //EFFECTS: starts/runs the project
    public Main() { 
        playlist = new Playlist("Playlist");
        start();
    }

    //EFFECTS: displays the menu options
    public void menu() {
        System.out.println("          Menu           ");
        System.out.println("-------------------------");
        System.out.println("(1) Create playlist");
        System.out.println("(2) Add a song");
        System.out.println("(3) Remove a song");
        System.out.println("(4) View songs in playlist");
        System.out.println("(5) Search for song by name in playlist");
        System.out.println("(6) Search for song by artist in playlist");
        System.out.println("--------------------------");
        System.out.println("Enter your choice by number!");
    }

    //MODIFIES: this
    //EFFECTS: creates a new playlist
    public void createPlaylist() {
        System.out.println("Enter playlists name.");
        String playlistName = input.nextLine();

        new Playlist(playlistName);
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
                    
        new Song(songName, songArtist, songGenre, songTime);
    }

    //MODIFIES: this
    //EFFECTS: removes a song from playlist
    public void removeSong() {
        System.out.println("Which song would you like to delete?");
    }

    //EFFECTS: displays all songs in playlist
    public void viewSongs() {
        System.out.println("");
    }

    //EFFECTS: searches for specfied song by name
    public void searchName() {

    }

    //EFFECTS: searches for specified song by artist
    public void searchArtist() {

    }

    //EFFECTS: starts the main program
    public void start() {
       
        boolean running = true;

        while (running) {
            menu();
            int userInput = input.nextInt();
            input.nextLine();

            switch(userInput) {
                case 1: {
                    createPlaylist();
                }
                case 2: {
                    addSong();
                }
                case 3: {
                    removeSong();
                }
                case 4: {
                    viewSongs();
                }
                case 5: {
                    searchName();
        
                }
                case 6: {
                    searchArtist();
                }

            }
        }
    }


    public static void main(String[] args) throws Exception {
        new Main();
    }
}
