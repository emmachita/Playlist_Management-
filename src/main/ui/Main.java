package ui;

import java.util.Scanner;

import model.Song;
import model.Playlist;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("          Menu           ");
            System.out.println("-------------------------");
            System.out.println("(1) Create playlist");
            System.out.println("(2) Add a song");
            System.out.println("(3) Remove a song");
            System.out.println("(4) View songs in playlist");
            System.out.println("(5) Search for song in playlist");
            System.out.println("--------------------------");
            System.out.println("Enter your choice by number!");

            int userInput = input.nextInt();
            input.nextLine();

            switch(userInput) {
                case 1: {
                    System.out.println("Enter playlists name.");
                    break;
                }

                case 2: {
                    System.out.println("Add songs name, artist, genre, and time.");
                    break;
                }

                case 3: {
                    System.out.println("Which song would you like to delete?");
                    break;
                }

                case 4: {
                    System.out.println("");
                    break;
                }

                case 5: {
                    System.out.println("Are you searching by name or artist?");
                    break;
                }

            }
            
        }

    }
}
