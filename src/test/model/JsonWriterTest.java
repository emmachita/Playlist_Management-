package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import persistence.JsonReader;
import persistence.JsonWriter;

@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyPlaylist() {
        try {
            Playlist playlist = new Playlist("My playlist");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyPlaylist.json");
            writer.open();
            writer.write(playlist);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyPlaylist.json");
            playlist = reader.read();
            assertEquals("My playlist", playlist.getName());
            assertEquals(0, playlist.checkSize());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralPlaylist() {
        try {
            Playlist playlist = new Playlist("My playlist");
            playlist.addSong(new Song("song1", "artist1", "genre1", 400));
            playlist.addSong(new Song("song2", "artist2", "genre2", 100));
            
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralPlaylist.json");
            writer.open();
            writer.write(playlist);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralPlaylist.json");
            playlist = reader.read();
            assertEquals("My playlist", playlist.getName());
            
            List<Song> songs = playlist.getSongs();
            assertEquals(2, songs.size());
            checkSong("song1", "artist1", "genre1", 400, songs.get(0));
            checkSong("song2", "artist2", "genre2", 100, songs.get(1));

        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
