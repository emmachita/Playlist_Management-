package model;

import java.util.*;

public class Playlist {
    //attributes/fields
    private ArrayList<Song> songs;
    private String name;

    //constructor
    //REQUIRES: name
    //MODIFIES: this
    //EFFECTS: initializes playlist object with given name
    public Playlist(String name) {
        //stub
    }

    //methods
    //EFFECTS: adds specified song to playlist
    public void addSong(Song song) {
        //stub
    }

    //EFFECTS: removes specified song from the playlist
    public void removeSong(Song song) {
        //stub
    }

    //EFFECTS: returns the total amount of time within a playlist
    public int getTotalTime() {
        return 0; //stub
    }

    //EFFECTS: prints out all the songs in a playlist
    public void displaySongs() {
        //stub
    }

    //REQUIRES: name
    //EFFECTS: searches through playlist for a song by name
    public List<Song> nameSearch(String name) {
        return new ArrayList<Song>(); //stub
   }

   //REQUIRES: artist
   //EFFECTS: searches through playlist for a song by artist
    public List<Song> artistSearch(String artist) {
        return new ArrayList<Song>(); //stub
   }

   //EFFECTS: returns the number of songs in the playlist
   public int checkSize() {
        return 0; //stub
   }

   //getters
   public List<Song> getSongs() {
        return songs; 
   }

   public String getName() {
        return name;
   }

}
