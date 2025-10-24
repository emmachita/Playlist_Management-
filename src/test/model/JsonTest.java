package model;

import static org.junit.Assert.assertEquals;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    protected void checkSong(String name, String artist, String genre, int time, Song song) {
        assertEquals(name, song.getName());
        assertEquals(artist, song.getArtist());
        assertEquals(genre, song.getGenre());
        assertEquals(time, song.getTime());
    }

}
