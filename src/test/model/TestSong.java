package model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestSong {
    private Song song1;
    private Song song2;

    @BeforeEach
    void setUp() {
        song1 = new Song("name1", "artist1", "genre1", 400);
        song2 = new Song("name2", "artist2", "genre2", 100);
    }

    @Test
    void testArtistMatchTrue() {
        assertTrue(song2.artistMatch("artist2"));
    }

    @Test
    void testArtistMatchFalse() {
        assertFalse(song2.artistMatch("artist1"));
    }

    @Test
    void testGetters() {
        assertEquals("name1", song1.getName());
        assertEquals("artist2", song2.getArtist());
        assertEquals("genre1", song1.getGenre());
        assertEquals(100, song2.getTime());
    }

    @Test
    void testDisplaySongAndDetails() {
        song1.displaySong();
        song1.displayDetails();
    }

    @Test
    void testToJson() {
        JSONObject json = song1.toJson();

        assertEquals("name1", json.getString("name"));
        assertEquals("artist1", json.getString("artist"));
        assertEquals("genre1", json.getString("genre"));
        assertEquals(400, json.getInt("time"));
    }
}
