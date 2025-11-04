package org.lyrics.project;

import java.io.*;

public class LyricsFileSerializer {
    private static final String DEFAULT_FILENAME = "lyrics.txt";

    public void serializeLyrics(Lyrics lyrics) {
        try (FileOutputStream fileOut = new FileOutputStream(DEFAULT_FILENAME);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(lyrics);
            System.out.println("Текст песни сериализован в файл: " + DEFAULT_FILENAME);

            ProcessBuilder pb = new ProcessBuilder("notepad.exe", DEFAULT_FILENAME);
            pb.start();
        } catch (IOException e) {
            System.err.println("Ошибка сериализации: " + e.getMessage());
        }
    }

    public Lyrics deserializeLyrics() {
        try (FileInputStream fileIn = new FileInputStream(DEFAULT_FILENAME);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            Lyrics lyrics = (Lyrics) in.readObject();
            System.out.println("Текст песни десериализован из файла: " + DEFAULT_FILENAME);
            return lyrics;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Ошибка десериализации: " + e.getMessage());
            return null;
        }
    }
}
