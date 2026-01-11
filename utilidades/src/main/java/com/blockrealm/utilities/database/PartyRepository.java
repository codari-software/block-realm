package com.blockrealm.utilities.database;

import com.blockrealm.utilities.model.Party;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class PartyRepository {

    private final Database database;

    public PartyRepository(Database database) {
        this.database = database;
    }

    public void createTables() {
        
        
        
        String partiesSql = "CREATE TABLE IF NOT EXISTS parties (" +
                "leader_uuid VARCHAR(36) PRIMARY KEY, " +
                "is_public TINYINT(1) DEFAULT 0" +
                ");";

        
        
        
        String membersSql = "CREATE TABLE IF NOT EXISTS party_members (" +
                "member_uuid VARCHAR(36) PRIMARY KEY, " +
                "leader_uuid VARCHAR(36) NOT NULL, " +
                "FOREIGN KEY (leader_uuid) REFERENCES parties(leader_uuid) ON DELETE CASCADE" +
                ");";

        try (Connection conn = database.getConnection();
                java.sql.Statement stmt = conn.createStatement()) {
            stmt.execute(partiesSql);
            stmt.execute(membersSql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void createParty(UUID leader, boolean isPublic) {
        String sql = "INSERT INTO parties (leader_uuid, is_public) VALUES (?, ?)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, leader.toString());
            stmt.setInt(2, isPublic ? 1 : 0);
            stmt.executeUpdate();

            addMember(leader, leader);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteParty(UUID leader) {
        String sql = "DELETE FROM parties WHERE leader_uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, leader.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addMember(UUID leader, UUID member) {
        String sql = "INSERT INTO party_members (member_uuid, leader_uuid) VALUES (?, ?)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.toString());
            stmt.setString(2, leader.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeMember(UUID member) {
        String sql = "DELETE FROM party_members WHERE member_uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, member.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setPublic(UUID leader, boolean isPublic) {
        String sql = "UPDATE parties SET is_public = ? WHERE leader_uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, isPublic ? 1 : 0);
            stmt.setString(2, leader.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Map<UUID, Party> loadAllParties() {
        Map<UUID, Party> parties = new HashMap<>();
        String sql = "SELECT * FROM parties";

        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                boolean isPublic = rs.getInt("is_public") == 1;
                Party party = new Party(leader);
                party.setPublic(isPublic);
                parties.put(leader, party);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        
        String memSql = "SELECT * FROM party_members";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(memSql);
                ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                UUID member = UUID.fromString(rs.getString("member_uuid"));
                UUID leader = UUID.fromString(rs.getString("leader_uuid"));

                Party party = parties.get(leader);
                if (party != null && !member.equals(leader)) {
                    party.addMember(member);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return parties;
    }

    public void updateLeader(UUID oldLeader, UUID newLeader) {
        String selectOld = "SELECT is_public FROM parties WHERE leader_uuid = ?";
        String insertNew = "INSERT INTO parties (leader_uuid, is_public) VALUES (?, ?)";
        String updateMembers = "UPDATE party_members SET leader_uuid = ? WHERE leader_uuid = ?";
        String deleteOld = "DELETE FROM parties WHERE leader_uuid = ?";

        try (Connection conn = database.getConnection()) {
            boolean originalAutoCommit = conn.getAutoCommit();
            conn.setAutoCommit(false);

            try {
                
                boolean isPublic = false;
                try (PreparedStatement ps = conn.prepareStatement(selectOld)) {
                    ps.setString(1, oldLeader.toString());
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            isPublic = rs.getInt("is_public") == 1;
                        } else {
                            return;
                        }
                    }
                }

                
                try (PreparedStatement ps = conn.prepareStatement(insertNew)) {
                    ps.setString(1, newLeader.toString());
                    ps.setInt(2, isPublic ? 1 : 0);
                    ps.executeUpdate();
                }

                
                try (PreparedStatement ps = conn.prepareStatement(updateMembers)) {
                    ps.setString(1, newLeader.toString());
                    ps.setString(2, oldLeader.toString());
                    ps.executeUpdate();
                }

                
                try (PreparedStatement ps = conn.prepareStatement(deleteOld)) {
                    ps.setString(1, oldLeader.toString());
                    ps.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            } finally {
                conn.setAutoCommit(originalAutoCommit);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
