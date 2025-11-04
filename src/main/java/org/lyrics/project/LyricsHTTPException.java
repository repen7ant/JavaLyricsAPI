package org.lyrics.project;

public class LyricsHTTPException extends RuntimeException{
    public LyricsHTTPException(String message) {
        super(message);
    }

    public LyricsHTTPException(String message, Throwable cause) {
        super(message, cause);
    }
}
