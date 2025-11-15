package com.emotion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class WellnessDAO {
    public static String getTip(String mood) {
        String tip = "Stay positive and smile!";
        String sql = "SELECT tip FROM wellness_tips WHERE mood = ? LIMIT 1";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, mood);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                tip = rs.getString("tip");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tip;
    }
}
