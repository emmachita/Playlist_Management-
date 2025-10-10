package model;

import java.util.*;
import model.Song;

public class Playlist {
    //attributes/fields
    private ArrayList<Song> songs;
    private String name;

    //constructor
    //REQUIRES: name
    //MODIFIES: this
    //EFFECTS: initializes playlist object with given name
    public Playlist(String name) {
        this.name = name;
        this.songs = new ArrayList<>();
    }

    //methods
    //EFFECTS: adds specified song to playlist
    public void addSong(Song song) {
        songs.add(song);
    }

    //EFFECTS: removes specified song from the playlist
    public void removeSong(Song song) {
        songs.remove(song);
    }

    //EFFECTS: returns the total amount of time within a playlist
    public int getTotalTime() {
        int totalTime = 0;
        
        for (int i = 0; i < songs.size(); i++) {
            totalTime += songs.get(i).getTime();
        }
        return totalTime;
    }

    //EFFECTS: prints out all the songs in a playlist
    public void displaySongs() {
        System.out.println("Playlist " + name);

        for (int i = 0; i < songs.size(); i++) {
            songs.get(i).displaySong();
        }
    }

    //REQUIRES: name
    //EFFECTS: searches through playlist for a song by name
    public List<Song> nameSearch(String name) {
        List<Song> search = new ArrayList<>();

        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getName().equals(name)) {
                search.add(songs.get(i));
            }
        }
        return search;
   }

   //REQUIRES: artist
   //EFFECTS: searches through playlist for a song by artist
    public List<Song> artistSearch(String artist) {
       List<Song> search = new ArrayList<>();

        for (int i = 0; i < songs.size(); i++) {
            if (songs.get(i).getArtist().equals(artist)) {
                search.add(songs.get(i));
            }
        }
        return search;
   }

   //EFFECTS: returns the number of songs in the playlist
   public int checkSize() {
        return songs.size(); 
   }

   //getters
   public List<Song> getSongs() {
        return songs; 
   }

   public String getName() {
        return name;
   }

}
