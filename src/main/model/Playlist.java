package model;

import java.util.*;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;
import model.Event;
import model.EventLog;

public class Playlist implements Writable {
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
        EventLog.getInstance().logEvent(new Event("Playlist " + name + " created"));
    }

    //methods
    //EFFECTS: adds specified song to playlist
    public void addSong(Song song) {
        songs.add(song);
        EventLog.getInstance().logEvent(new Event("Song " + song.getName() + " added to playlist"));
    }

    //EFFECTS: removes specified song from the playlist
    public void removeSong(Song song) {
        songs.remove(song);
        EventLog.getInstance().logEvent(new Event("Song " + song.getName() + " removed from playlist"));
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
        System.out.println("Playlist " + this.name);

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

    //Took this method from JSONSERIALIZATIONDEMO
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
       
        json.put("name", name);
        json.put("songs", songsToJson());

        return json;
    }

    //EFFECTS: returns the songs in this playlist in JSONArray
    public JSONArray songsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (int i = 0; i < songs.size(); i++) {
            jsonArray.put(songs.get(i).toJson());
        }

        return jsonArray;
    }

}
