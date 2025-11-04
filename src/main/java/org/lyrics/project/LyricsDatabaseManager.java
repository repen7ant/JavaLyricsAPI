package org.lyrics.project;

import com.j256.ormlite.dao.Dao;
import com.j256.ormlite.dao.DaoManager;
import com.j256.ormlite.jdbc.JdbcConnectionSource;
import com.j256.ormlite.support.ConnectionSource;
import com.j256.ormlite.table.TableUtils;

import java.sql.SQLException;
import java.util.List;

public class LyricsDatabaseManager {
    private static final String DATABASE_URL = "jdbc:sqlite:lyrics.db";
    private Dao<LyricsEntity, Integer> lyricsDao;

    public void init() throws SQLException {
        ConnectionSource connectionSource = new JdbcConnectionSource(DATABASE_URL);
        lyricsDao = DaoManager.createDao(connectionSource, LyricsEntity.class);
        TableUtils.createTableIfNotExists(connectionSource, LyricsEntity.class);
    }

    public void saveLyrics(LyricsEntity lyrics) throws SQLException {
        lyricsDao.create(lyrics);
    }

    public List<LyricsEntity> getAllLyrics() throws SQLException {
        return lyricsDao.queryForAll();
    }
}
