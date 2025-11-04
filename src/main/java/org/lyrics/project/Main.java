package org.lyrics.project;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LyricsService lyricsService = new LyricsService();
    private static final Logger log = Logger.getLogger(Main.class.getName());
    private static final LyricsFileSerializer fileSerializer = new LyricsFileSerializer();
    private static final LyricsDatabaseManager lyricsDatabaseManager = new LyricsDatabaseManager();

    public static void main(String[] args) throws SQLException{
        lyricsDatabaseManager.init();

        mainCycle : while (true) {
            switch (scanner.nextLine()) {
                case ("HTTP") -> {
                    System.out.println("Введите исполнителя:");
                    String artist = scanner.nextLine();
                    System.out.println("Введите название песни:");
                    String title = scanner.nextLine();
                    getFromHttp(artist, title);
                }
                case ("FILE") ->
                    showFromFile();
                case ("DB") ->
                    showFromDB();
                case ("EXIT") -> {
                    break mainCycle;
                }
            }
        }
    }

    private static void showFromDB() {
        try {
            for (var lyrics : lyricsDatabaseManager.getAllLyrics()) {
                System.out.println(lyrics);
            }
        } catch (SQLException e) {
            log.severe("SQL ошибка: " + e.getMessage());
        }
    }

    private static void showFromFile() {
        Lyrics lyrics = fileSerializer.deserializeLyrics();
        System.out.println(lyrics);
    }

    private static void getFromHttp(String artist, String title) {
        try {
            var lyrics = lyricsService.getLyrics(artist, title);
            fileSerializer.serializeLyrics(lyrics);
            var entity = new LyricsEntity(lyrics.lyrics());
            lyricsDatabaseManager.saveLyrics(entity);
            System.out.println(lyrics);

        } catch (LyricsHTTPException e) {
            log.severe("HTTP ошибка: " + e);
        } catch (SQLException e) {
            log.severe("SQL ошибка: " + e);
        }
    }
}
