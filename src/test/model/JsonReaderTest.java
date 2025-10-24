package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.util.List;

import org.junit.Test;

import persistence.JsonReader;

//All of this code was taken from the JSONSERIALIZATIONDEMO with minor tweaks
@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        
        try {
            Playlist playlist = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    public void testReaderEmptyPlaylist() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyPlaylist.json");
        
        try {
            Playlist playlist = reader.read();
            assertEquals("My playlist", playlist.getName());
            assertEquals(0, playlist.checkSize());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralPlaylist() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralPlaylist.json");
        try {
            Playlist playlist = reader.read();
            assertEquals("My playlist", playlist.getName());
            
            List<Song> songs = playlist.getSongs();
            
            assertEquals(2, songs.size());
            checkSong("song1", "artist1", "genre1", 400, songs.get(0));
            checkSong("song2", "artist2", "genre2", 100, songs.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

}
