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
       this.name = name;
       this.artist = artist;
       this.genre = genre;
       this.time = time;
    }

    //methods
    //EFFECTS: prints the songs name and artist
    public void displaySong() {
        System.out.println("The name of the song is " + name + " by " + artist + ".");
    }

    //EFFECTS: prints the songs details, which is the genre and time
    public void displayDetails() {
        System.out.println("The genre is " + genre + ". The song is " + time + " seconds long.");
    }

    //REQUIRES: artist
    //EFFECTS: will return true if song matches given artist
    public boolean artistMatch(String artist) {
        return this.artist.equals(artist); 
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
