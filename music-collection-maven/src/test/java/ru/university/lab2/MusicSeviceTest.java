package ru.university.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MusicServiceTest {

    private MusicService musicService;

    @BeforeEach
    void setUp() {
        musicService = new MusicService();
        musicService.setupInitialData();
    }

    @Test
    void findSongsByArtist_ShouldReturnCorrectSongs() {
        // Arrange
        Artist queen = musicService.findArtistByName("Queen");
        assertNotNull(queen, "Artist 'Queen' should exist");

        // Act
        List<Song> queenSongs = musicService.findSongsByArtist(queen);

        // Assert
        assertEquals(2, queenSongs.size(), "Should find 2 songs by Queen");
        assertTrue(queenSongs.stream().anyMatch(s -> s.getTitle().equals("Bohemian Rhapsody")));
    }

    @Test
    void filterAlbumsByYear_ShouldReturnCorrectAlbums() {
        // Arrange
        int year = 1991;

        // Act
        List<Album> albums = musicService.filterAlbumsByYear(year);

        // Assert
        assertEquals(1, albums.size(), "Should find 1 album from 1991");
        assertEquals("Metallica (The Black Album)", albums.get(0).getTitle());
    }
}