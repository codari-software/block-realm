package com.blockrealm.utilities.database;

import com.blockrealm.utilities.model.Clan;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ClanRepository {

    private final Database database;

    public ClanRepository(Database database) {
        this.database = database;
    }

    public void createTables() {
        
        
        String clansSql = "CREATE TABLE IF NOT EXISTS clans (" +
                "name VARCHAR(32) PRIMARY KEY, " +
                "tag VARCHAR(6) NOT NULL, " +
                "leader_uuid VARCHAR(36) NOT NULL" +
                ");";

        
        
        String membersSql = "CREATE TABLE IF NOT EXISTS clan_members (" +
                "member_uuid VARCHAR(36) PRIMARY KEY, " +
                "clan_name VARCHAR(32) NOT NULL, " +
                "FOREIGN KEY (clan_name) REFERENCES clans(name) ON DELETE CASCADE" +
                ");";

        try (Connection conn = database.getConnection();
                java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute(clansSql);
            stmt.execute(membersSql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void createClan(String name, String tag, UUID leader) {
        String sql = "INSERT INTO clans (name, tag, leader_uuid) VALUES (?, ?, ?)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, tag);
            stmt.setString(3, leader.toString());
            stmt.executeUpdate();

            
            addMember(name, leader);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteClan(String name) {
        String sql = "DELETE FROM clans WHERE name = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addMember(String clanName, UUID member) {
        String sql = "INSERT INTO clan_members (member_uuid, clan_name) VALUES (?, ?)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.toString());
            stmt.setString(2, clanName);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeMember(UUID member) {
        String sql = "DELETE FROM clan_members WHERE member_uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Map<String, Clan> loadAllClans() {
        Map<String, Clan> clans = new HashMap<>();
        String sql = "SELECT * FROM clans";

        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String name = rs.getString("name");
                String tag = rs.getString("tag");
                UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                Clan clan = new Clan(name, tag, leader);
                clans.put(name, clan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        
        String memSql = "SELECT * FROM clan_members";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(memSql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                UUID member = UUID.fromString(rs.getString("member_uuid"));
                String clanName = rs.getString("clan_name");

                Clan clan = clans.get(clanName);
                if (clan != null && !clan.isMember(member)) {
                    clan.addMember(member);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clans;
    }
}
