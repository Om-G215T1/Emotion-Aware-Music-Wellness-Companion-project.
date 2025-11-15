package com.emotion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MusicDAO {
    public static String getMusicPath(String mood) {
        String filePath = null;
        String sql = "SELECT file_path FROM music_library WHERE mood = ? LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mood);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                filePath = rs.getString("file_path");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return filePath;
    }
}
