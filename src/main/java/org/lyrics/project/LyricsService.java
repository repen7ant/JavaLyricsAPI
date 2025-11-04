package org.lyrics.project;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.logging.Logger;

public class LyricsService {
    private static final Logger log = Logger.getLogger(LyricsService.class.getName());
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;

    public LyricsService() {
        this.httpClient = HttpClient.newBuilder().
                connectTimeout(Duration.ofSeconds(10))
                .build();
        this.objectMapper = new ObjectMapper();
    }

    public Lyrics getLyrics(String artist, String title) throws LyricsHTTPException {
        String encodedArtist = URLEncoder.encode(artist, StandardCharsets.UTF_8);
        String encodedTitle = URLEncoder.encode(title, StandardCharsets.UTF_8);

        String url = String.format("https://api.lyrics.ovh/v1/%s/%s", encodedArtist, encodedTitle);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();
        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new LyricsHTTPException("HTTP ошибка: " + response.statusCode());
            }

            String json = response.body();
            log.info(String.format("Получен JSON: %s", json));
            return objectMapper.readValue(json, Lyrics.class);

        } catch (Exception e) {
            log.warning(String.format("Ошибка при получении текста песни: %s", e));
            throw new LyricsHTTPException("Ошибка: " + e.getMessage(), e);
        }
    }
}
