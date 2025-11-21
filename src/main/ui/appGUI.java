package ui;

import javax.swing.*;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;

import model.ExcludeFromJacocoGeneratedReport;
import model.Playlist;
import model.Song;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.util.List;
import java.util.ArrayList;

@ExcludeFromJacocoGeneratedReport 
public class appGUI extends JFrame {
    //fields 
    private ArrayList<Playlist> playlists = new ArrayList<>();
    private Playlist currentPlaylist;
    private JPanel songPanel;

    private JButton addSongButton;
    private JButton removeSongButton;
    private JButton viewSongsButton;
    private JButton saveButton;
    private JButton loadButton;

    //EFFECTS: creates the main GUI window
    private appGUI() {
        // currentPlaylist = new ArrayList<>();
        // currentPlaylist = null;

        setTitle("Playlist App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLayout(new BorderLayout());

        songPanel = new JPanel();
        songPanel.setLayout(new BoxLayout(songPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(songPanel), BorderLayout.CENTER);

        setupSongPanel();
        setupButtonPanel();
        // restartSongPanel();

        setVisible(true);
    }

    //EFFECTS: clears panel and then updates all the songs currently in the playlist
    public void restartSongPanel() {
        songPanel.removeAll();
        List<Song> songs = currentPlaylist.getSongs();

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

        addSongButton = new JButton("Add Song");
        removeSongButton = new JButton("Remove Song");
        viewSongsButton = new JButton("View Songs");
        saveButton = new JButton("Save Playlist");
        loadButton = new JButton("Load Playlist");
        JButton newPlaylistButton = new JButton("Create New Playlist");
        JButton switchPlaylistButton = new JButton("Switch Playlist");

        buttonPanel.add(newPlaylistButton);
        buttonPanel.add(addSongButton);
        buttonPanel.add(removeSongButton);
        buttonPanel.add(viewSongsButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.add(switchPlaylistButton);
        add(buttonPanel, BorderLayout.SOUTH);

        addSongButton.setEnabled(false);
        removeSongButton.setEnabled(false);
        viewSongsButton.setEnabled(false);
        saveButton.setEnabled(false);

        addSongButton.addActionListener(e -> addSongOption());
        removeSongButton.addActionListener(e -> removeSongOption());
        viewSongsButton.addActionListener(e -> restartSongPanel());
        saveButton.addActionListener(e -> savePlaylistOption());
        loadButton.addActionListener(e -> loadPlaylistOption());  
        newPlaylistButton.addActionListener(e -> createNewPlaylistOption());
        switchPlaylistButton.addActionListener(e -> switchPlaylistOption());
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
        currentPlaylist.addSong(song);
    }

    //EFFECTS: opens mini window prompting user to remove a song
    private void removeSongOption() {
        String songName = JOptionPane.showInputDialog(this, "Enter the name of the song you want to remove:");
        if (songName == null) return;

        for (Song s : currentPlaylist.nameSearch(songName)) {
            currentPlaylist.removeSong(s);
        }
    }

    //EFFECTS: allows user to create new playlists
    private void createNewPlaylistOption() {
        String name = JOptionPane.showInputDialog("Enter the name for a new playlist:");
        if (name == null || name.isEmpty()) return;
        
        Playlist newPlaylist = new Playlist(name);
        playlists.add(newPlaylist);
        currentPlaylist = newPlaylist;

        addSongButton.setEnabled(true);
        removeSongButton.setEnabled(true);
        viewSongsButton.setEnabled(true);
        saveButton.setEnabled(true);

        restartSongPanel();
        JOptionPane.showMessageDialog(this, "Created new playlist: " + name);

    }

    //EFFECTS: allows the user to switch between playlists
    private void switchPlaylistOption() {
        if (playlists.isEmpty()) return;

        JComboBox<Playlist> comboBox = new JComboBox<>(playlists.toArray(new Playlist[0]));
        
        //opens a popup that displays "Select a playlist"
        int result = JOptionPane.showConfirmDialog(this, comboBox, "Select a playlist:", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            currentPlaylist = (Playlist) comboBox.getSelectedItem();

            addSongButton.setEnabled(true);
            removeSongButton.setEnabled(true);
            viewSongsButton.setEnabled(true);
            saveButton.setEnabled(true);

            restartSongPanel();
        }
    }

    private void savePlaylistOption() {
        JsonWriter jsonWriter = new JsonWriter("./data/playlist.json");

        try {
            jsonWriter.open();
            jsonWriter.write(currentPlaylist);
            jsonWriter.close();
            JOptionPane.showMessageDialog(this, "Playlist saved !");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Error: could not save your playlist");
        }
    }

    private void loadPlaylistOption() {
        JsonReader jsonReader = new JsonReader("./data/playlist.json");

        try {
            currentPlaylist = jsonReader.read();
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
