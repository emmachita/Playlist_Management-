package ui;

import javax.swing.*;
import java.awt.*;

import model.Playlist;
import model.Song;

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
        setSize(500, 400);
        setLayout(new BorderLayout());

        songPanel = new JPanel();
        songPanel.setLayout(new BoxLayout(songPanel, BoxLayout.Y_AXIS));
        add(new JScrollPane(songPanel), BorderLayout.CENTER);

        setupSongPanel();
        setupButtonPanel();
        restartSongPanel();

        setVisible(true);
    }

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
        JButton addSongButton = new JButton("Add Song");
        JButton removeSongButton = new JButton("Remove Song");
        JButton viewSongsButton = new JButton("View Songs");

        buttonPanel.add(addSongButton);
        add(buttonPanel, BorderLayout.SOUTH);
        buttonPanel.add(removeSongButton);
        buttonPanel.add(viewSongsButton);

        addSongButton.addActionListener(e -> addSongOption());
        removeSongButton.addActionListener(e -> removeSongOption());
        viewSongsButton.addActionListener(e -> restartSongPanel());
        
    }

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

    private void removeSongOption() {
        String songName = JOptionPane.showInputDialog(this, "Enter the name of the song you want to remove:");
        if (songName == null) return;

        for (Song s : playlist.nameSearch(songName)) {
            playlist.removeSong(s);
        }
    }


    public static void main(String[] args) {
        new appGUI();
    }

}
