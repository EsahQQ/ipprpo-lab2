package ru.university.lab2.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MusicServiceTest {

    private MusicService musicService;

    // Этот метод будет выполняться перед каждым тестом
    @BeforeEach
    void setUp() {
        musicService = new MusicService();
        musicService.setupInitialData();
    }

    @Test
    void findSongsByArtist_ShouldReturnCorrectSongs() {
        // Arrange (Подготовка)
        Artist queen = musicService.findArtistByName("Queen");
        assertNotNull(queen, "Исполнитель 'Queen' должен существовать в тестовых данных");

        // Act (Действие)
        List<Song> queenSongs = musicService.findSongsByArtist(queen);

        // Assert (Проверка)
        assertEquals(2, queenSongs.size(), "Должно быть найдено 2 песни группы Queen");
        assertTrue(queenSongs.stream().anyMatch(s -> s.getTitle().equals("Bohemian Rhapsody")));
    }

    @Test
    void filterAlbumsByYear_ShouldReturnCorrectAlbums() {
        // Arrange
        int year = 1991;

        // Act
        List<Album> albums = musicService.filterAlbumsByYear(year);

        // Assert
        assertEquals(1, albums.size(), "Должен быть найден 1 альбом 1991 года");
        assertEquals("Metallica (The Black Album)", albums.get(0).getTitle());
    }
}