package com.blockrealm.lobby.database;

import com.blockrealm.lobby.model.Achievement;
import com.blockrealm.utilities.database.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class AchievementRepository {

    private final Database database;

    public AchievementRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        try (Connection connection = database.getConnection()) {
            String sql = "CREATE TABLE IF NOT EXISTS lobby_achievements (" +
                    "uuid CHAR(36) NOT NULL," +
                    "achievement_id VARCHAR(32) NOT NULL," +
                    "date DATETIME DEFAULT CURRENT_TIMESTAMP," +
                    "PRIMARY KEY (uuid, achievement_id)" +
                    ");";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unlock(UUID uuid, Achievement achievement) {
        try (Connection connection = database.getConnection()) {
            String sql = "INSERT IGNORE INTO lobby_achievements (uuid, achievement_id) VALUES (?, ?)";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, uuid.toString());
                statement.setString(2, achievement.name());
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean hasAchievement(UUID uuid, Achievement achievement) {
        try (Connection connection = database.getConnection()) {
            String sql = "SELECT 1 FROM lobby_achievements WHERE uuid = ? AND achievement_id = ?";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, uuid.toString());
                statement.setString(2, achievement.name());
                try (ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Set<Achievement> getUnlockedAchievements(UUID uuid) {
        Set<Achievement> unlocked = new HashSet<>();
        try (Connection connection = database.getConnection()) {
            String sql = "SELECT achievement_id FROM lobby_achievements WHERE uuid = ?";
            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setString(1, uuid.toString());
                try (ResultSet resultSet = statement.executeQuery()) {
                    while (resultSet.next()) {
                        String id = resultSet.getString("achievement_id");
                        try {
                            unlocked.add(Achievement.valueOf(id));
                        } catch (IllegalArgumentException ignored) {
                            
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return unlocked;
    }
}
