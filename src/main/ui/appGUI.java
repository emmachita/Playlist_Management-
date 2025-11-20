package ui;

import javax.swing.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.Playlist;
import model.Song;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.List;

public class appGUI extends JFrame {
    //fields 
    private Playlist playlist;
    private JPanel songPanel;

    //EFFECTS: creates the main GUI window
    private appGUI() {
        playlist = new Playlist("My playlist");

        setTitle("Playlist App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        songPanel = new JPanel();
        songPanel.setLayout(new BoxLayout(songPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(songPanel), BorderLayout.CENTER);

        setupSongPanel();
        setupButtonPanel();
        restartSongPanel();

        setVisible(true);
    }

    //EFFECTS: clears panel and then updates all the songs currently in the playlist
    public void restartSongPanel() {
        songPanel.removeAll();
        List<Song> songs = playlist.getSongs();

        for (Song s : songs) {
            JLabel label = new JLabel(s.getName() + " by " + s.getArtist());
            songPanel.add(label);
        }

        songPanel.revalidate();
        songPanel.repaint();
    }

    //EFFECTS: sets up the panel to display songs
    private void setupSongPanel() {
        songPanel = new JPanel();
        songPanel.setLayout(new BoxLayout(songPanel, BoxLayout.Y_AXIS));
        songPanel.setBorder(BorderFactory.createTitledBorder("Songs in Playlist"));
        add(new JScrollPane(songPanel), BorderLayout.CENTER);
    }

    //EFFECTS: sets up buttons and actions
    private void setupButtonPanel() {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(0, 1)); 

        JButton addSongButton = new JButton("Add Song");
        JButton removeSongButton = new JButton("Remove Song");
        JButton viewSongsButton = new JButton("View Songs");
        JButton saveButton = new JButton("Save Playlist");
        JButton loadButton = new JButton("Load Playlist");

        buttonPanel.add(addSongButton);
        buttonPanel.add(removeSongButton);
        buttonPanel.add(viewSongsButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addSongButton.addActionListener(e -> addSongOption());
        removeSongButton.addActionListener(e -> removeSongOption());
        viewSongsButton.addActionListener(e -> restartSongPanel());
        saveButton.addActionListener(e -> savePlaylistOption());
        loadButton.addActionListener(e -> loadPlaylistOption());  
    }

    //EFFECTS: opens mini window prompting user to add a song
    private void addSongOption() {
        String songName = JOptionPane.showInputDialog(this, "Enter song name:");
        if (songName == null) return;

        String songArtist = JOptionPane.showInputDialog(this, "Enter artist name:");
        if (songArtist == null) return;

        String songGenre = JOptionPane.showInputDialog(this, "Enter the genre:");
        if (songGenre == null) return;

        String time = JOptionPane.showInputDialog(this, "Enter the time in seconds:");
        if (time == null) return;

        int songTime = Integer.parseInt(time);
        Song song = new Song(songName, songArtist, songGenre, songTime);
        playlist.addSong(song);
    }

    //EFFECTS: opens mini window prompting user to remove a song
    private void removeSongOption() {
        String songName = JOptionPane.showInputDialog(this, "Enter the name of the song you want to remove:");
        if (songName == null) return;

        for (Song s : playlist.nameSearch(songName)) {
            playlist.removeSong(s);
        }
    }

    private void savePlaylistOption() {
        JsonWriter jsonWriter = new JsonWriter("./data/playlist.json");

        try {
            jsonWriter.open();
            jsonWriter.write(playlist);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Playlist saved !");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: could not save your playlist");
        }
    }

    private void loadPlaylistOption() {
        JsonReader jsonReader = new JsonReader("./data/playlist.json");

        try {
            playlist = jsonReader.read();
            restartSongPanel();
            JOptionPane.showMessageDialog(this, "Playlist loaded !");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error: could not load your playlist");
        }
    }


    public static void main(String[] args) {
        new appGUI();
    }

}
