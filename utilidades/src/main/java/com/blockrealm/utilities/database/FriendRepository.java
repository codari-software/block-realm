package com.blockrealm.utilities.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FriendRepository {

    private final Database database;

    public FriendRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        
        
        
        
        
        String sql = "CREATE TABLE IF NOT EXISTS friends (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "player_uuid VARCHAR(36) NOT NULL, " +
                "friend_uuid VARCHAR(36) NOT NULL, " +
                "status VARCHAR(16) NOT NULL, " +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ");";

        try (Connection conn = database.getConnection();
                java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void sendRequest(UUID from, UUID to) {
        if (areFriends(from, to) || hasPendingRequest(from, to))
            return;

        String sql = "INSERT INTO friends (player_uuid, friend_uuid, status) VALUES (?, ?, 'PENDING')";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, from.toString());
            stmt.setString(2, to.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void acceptRequest(UUID from, UUID to) {
        String sql = "UPDATE friends SET status = 'ACCEPTED' WHERE player_uuid = ? AND friend_uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, to.toString()); 
            stmt.setString(2, from.toString()); 
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeFriend(UUID p1, UUID p2) {
        String sql = "DELETE FROM friends WHERE (player_uuid = ? AND friend_uuid = ?) OR (player_uuid = ? AND friend_uuid = ?)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p1.toString());
            stmt.setString(2, p2.toString());
            stmt.setString(3, p2.toString());
            stmt.setString(4, p1.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean areFriends(UUID p1, UUID p2) {
        String sql = "SELECT 1 FROM friends WHERE ((player_uuid = ? AND friend_uuid = ?) OR (player_uuid = ? AND friend_uuid = ?)) AND status = 'ACCEPTED'";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p1.toString());
            stmt.setString(2, p2.toString());
            stmt.setString(3, p2.toString());
            stmt.setString(4, p1.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean hasPendingRequest(UUID from, UUID to) {
        
        String sql = "SELECT 1 FROM friends WHERE player_uuid = ? AND friend_uuid = ? AND status = 'PENDING'";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, from.toString());
            stmt.setString(2, to.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<UUID> getFriends(UUID player) {
        java.util.Set<UUID> friends = new java.util.HashSet<>();
        String sql = "SELECT player_uuid, friend_uuid FROM friends WHERE (player_uuid = ? OR friend_uuid = ?) AND status = 'ACCEPTED'";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, player.toString());
            stmt.setString(2, player.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String p1 = rs.getString("player_uuid");
                    String p2 = rs.getString("friend_uuid");
                    if (p1.equals(player.toString())) {
                        friends.add(UUID.fromString(p2));
                    } else {
                        friends.add(UUID.fromString(p1));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>(friends);
    }

    public List<UUID> getPendingRequests(UUID to) {
        
        List<UUID> requests = new ArrayList<>();
        String sql = "SELECT player_uuid FROM friends WHERE friend_uuid = ? AND status = 'PENDING'";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, to.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    requests.add(UUID.fromString(rs.getString("player_uuid")));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }
}
