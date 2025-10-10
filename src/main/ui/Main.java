package ui;

import java.util.Scanner;

import model.Song;
import model.Playlist;

public class Main {

    public void menu() {
        System.out.println("          Menu           ");
        System.out.println("-------------------------");
        System.out.println("(1) Create playlist");
        System.out.println("(2) Add a song");
        System.out.println("(3) Remove a song");
        System.out.println("(4) View songs in playlist");
        System.out.println("(5) Search for song in playlist");
        System.out.println("--------------------------");
        System.out.println("Enter your choice by number!");
    }

    public void createPlaylist() {
        System.out.println("Enter playlists name.");
        String playlistName = input.nextLine();

        new Playlist(playlistName);
    }

    public void addSong() {
        System.out.println("What is the songs name ?");
        
    }

    public void removeSong() {
        System.out.println("Which song would you like to delete?");
    }

    public void viewSongs() {
        System.out.println("");
    }

    public void searchName() {

    }

    public void searchArtist() {

    }

    public void start() {
        
    }


    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        
        

    }
}
