package model;

public class Song {
    //attributes/fields
    private String name;     //name of song
    private String artist;   //artist of song
    private String genre;    //genre of song
    private int time;        //how long the song is in seconds 

    //constructor
    //REQUIRES: name, artist, genre, time > 0
    //MODIFIES: this
    //EFFECTS: intialies a new Song object specfied by user input 
    public Song(String name, String artist, String genre, int time) {
       //stub
    }

    //methods
    //EFFECTS: prints the song that called this method
    public void displaySong() {
        //stub
    }

    //REQUIRES: artist
    //EFFECTS: will return true if song matches given artist
    public boolean artistMatch(String artist) {
        return false; //stub
    }

    //getters
    public String getName() {
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public String getGenre() {
        return genre;
    }

    public int getTime() {
        return time;
    }

}
