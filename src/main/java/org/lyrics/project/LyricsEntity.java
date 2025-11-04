package org.lyrics.project;

import com.j256.ormlite.field.DatabaseField;
import com.j256.ormlite.table.DatabaseTable;

@DatabaseTable(tableName = "lyrics")
public class LyricsEntity {
    @DatabaseField(generatedId = true)
    private int id;

    @DatabaseField(canBeNull = false)
    private String lyrics;

    public LyricsEntity() {}

    public LyricsEntity(String lyrics) {
        this.lyrics = lyrics;
    }

    @Override
    public String toString() {
        return String.format("%s: %s", id, lyrics);
    }
}
