package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.ArrayList;

import org.json.JSONObject;
import org.junit.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestPlaylist {
    private Playlist playlist;
    private Song song1;
    private Song song2;

    @BeforeEach
    void setUp() {
        playlist = new Playlist("Test Playlist");
        song1 = new Song("name1", "artist1", "genre1", 400);
        song2 = new Song("name2", "artist2", "genre2", 100);
    }

    @Test
    void testAddSong() {
        playlist.addSong(song1);
        playlist.addSong(song2);

        assertEquals(2, playlist.checkSize());
    }

    @Test
    void testRemoveSong() {
        playlist.addSong(song1);
        playlist.addSong(song2);
        playlist.removeSong(song1);

        assertEquals(1, playlist.checkSize());
    }

    @Test
    void testCheckSize() {
        assertEquals(0, playlist.checkSize());

        playlist.addSong(song1);
        assertEquals(1, playlist.checkSize());

        playlist.addSong(song2);
        assertEquals(2, playlist.checkSize());

        playlist.removeSong(song1);
        assertEquals(1, playlist.checkSize());
    }

    @Test
    void testGetTotalTime() {
        playlist.addSong(song1);
        playlist.addSong(song2);
        assertEquals(500, playlist.getTotalTime());
    }

    @Test
    void testNameSearch() {
        playlist.addSong(song1);
        playlist.addSong(song2);

        List<Song> search = playlist.nameSearch("name1");
        assertEquals("name1", search.get(0).getName());
    }

    @Test
    void testArtistSearch() {
        playlist.addSong(song1);
        playlist.addSong(song2);

        List<Song> search = playlist.artistSearch("artist1");
        assertEquals("artist1", search.get(0).getArtist());
    }

    @Test
    void testDisplaySongs() {
        playlist.addSong(song1);
        playlist.addSong(song2);

        playlist.displaySongs();
    }

    @Test
    void testGetters() {
        assertEquals("Test Playlist", playlist.getName());
        
        playlist.addSong(song1);
        List<Song> song = playlist.getSongs();

        assertTrue(song.contains(song1));
    }

    @Test
    void testToJson() {
        playlist.addSong(song1);

        JSONObject json = playlist.toJson();
        assertEquals("Test Playlist", json.getString("name"));
    }
}
