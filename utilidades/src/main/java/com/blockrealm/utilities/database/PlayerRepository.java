package com.blockrealm.utilities.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import com.blockrealm.utilities.utils.Group;

public class PlayerRepository {

    private final Database database;
    private final Map<UUID, PlayerData> cache = new ConcurrentHashMap<>();

    public PlayerRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS players (" +
                "uuid VARCHAR(36) PRIMARY KEY, " +
                "name VARCHAR(16) NOT NULL, " +
                "rank_name VARCHAR(32) DEFAULT 'MEMBRO', " +
                "first_login TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "last_login TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                "visibility_state INT DEFAULT 0" +
                ");";

        try (Connection conn = database.getConnection();
                Statement stmt = conn.createStatement()) {
            stmt.execute(sql);

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN visibility_state INT DEFAULT 0;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN level INT DEFAULT 1;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN experience INT DEFAULT 0;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN language VARCHAR(10) DEFAULT 'pt_BR';");
            } catch (SQLException ignored) {
            }

            try {
                stmt.execute("ALTER TABLE players ADD COLUMN allow_tell BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN allow_party BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN allow_friend BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN blood_enabled BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN autoplay_enabled BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN music_enabled BOOLEAN DEFAULT TRUE;");
            } catch (SQLException ignored) {
            }

            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_hat TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_clothes TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players MODIFY COLUMN current_hat TEXT;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_cape TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_medal TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_particle TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_pet TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_pet_name TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_morph TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

            
            try {
                stmt.execute("ALTER TABLE players ADD COLUMN current_miniature TEXT DEFAULT NULL;");
            } catch (SQLException ignored) {
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean exists(UUID uuid) {
        String sql = "SELECT 1 FROM players WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, uuid.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void createPlayer(UUID uuid, String name) {
        String sql = "INSERT INTO players (uuid, name, rank_name, first_login, last_login, visibility_state, level, experience, language, allow_tell, allow_party, allow_friend, blood_enabled, autoplay_enabled, music_enabled, current_hat, current_clothes, current_cape, current_medal, current_particle, current_pet, current_pet_name, current_morph, current_miniature) VALUES (?, ?, 'MEMBRO', NOW(), NOW(), 0, 1, 0, 'pt_BR', TRUE, TRUE, TRUE, TRUE, TRUE, TRUE, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL)";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, uuid.toString());
            stmt.setString(2, name);
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateLastLogin(UUID uuid, String name) {
        String sql = "UPDATE players SET last_login = NOW(), name = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setGroup(UUID uuid, Group group) {
        String sql = "UPDATE players SET rank_name = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, group.name());
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVisibility(UUID uuid, int state) {
        String sql = "UPDATE players SET visibility_state = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, state);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateLevel(UUID uuid, int level) {
        String sql = "UPDATE players SET level = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, level);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateExperience(UUID uuid, int xp) {
        String sql = "UPDATE players SET experience = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, xp);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateLanguage(UUID uuid, String language) {
        String sql = "UPDATE players SET language = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, language);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePreference(UUID uuid, String column, boolean value) {
        
        String sql = "UPDATE players SET " + column + " = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setBoolean(1, value);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCosmetic(UUID uuid, String currentHat) {
        String sql = "UPDATE players SET current_hat = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentHat);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateClothes(UUID uuid, String currentClothes) {
        String sql = "UPDATE players SET current_clothes = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentClothes);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCape(UUID uuid, String currentCape) {
        String sql = "UPDATE players SET current_cape = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentCape);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMedal(UUID uuid, String currentMedal) {
        String sql = "UPDATE players SET current_medal = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentMedal);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateParticle(UUID uuid, String currentParticle) {
        String sql = "UPDATE players SET current_particle = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentParticle);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePet(UUID uuid, String currentPet, String currentPetName) {
        String sql = "UPDATE players SET current_pet = ?, current_pet_name = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentPet);
            stmt.setString(2, currentPetName);
            stmt.setString(3, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMorph(UUID uuid, String currentMorph) {
        String sql = "UPDATE players SET current_morph = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentMorph);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateMiniature(UUID uuid, String currentMiniature) {
        String sql = "UPDATE players SET current_miniature = ? WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, currentMiniature);
            stmt.setString(2, uuid.toString());
            stmt.executeUpdate();
            cache.remove(uuid);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PlayerData getPlayer(UUID uuid) {
        if (cache.containsKey(uuid)) {
            return cache.get(uuid);
        }

        String sql = "SELECT * FROM players WHERE uuid = ?";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, uuid.toString());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String rankName = rs.getString("rank_name");
                    Group group;
                    try {
                        group = Group.valueOf(rankName);
                    } catch (Exception e) {
                        group = Group.MEMBRO;
                    }

                    PlayerData data = new PlayerData(
                            rs.getString("uuid"),
                            rs.getString("name"),
                            rs.getTimestamp("first_login"),
                            rs.getTimestamp("last_login"),
                            group,
                            rs.getInt("visibility_state"),
                            rs.getInt("level"),
                            rs.getInt("experience"),
                            rs.getString("language") != null ? rs.getString("language") : "pt_BR",
                            rs.getBoolean("allow_tell"),
                            rs.getBoolean("allow_party"),
                            rs.getBoolean("allow_friend"),
                            rs.getBoolean("blood_enabled"),
                            rs.getBoolean("autoplay_enabled"),
                            rs.getBoolean("music_enabled"),
                            rs.getString("current_hat"),
                            rs.getString("current_clothes"),
                            rs.getString("current_cape"),
                            rs.getString("current_medal"),
                            rs.getString("current_particle"),
                            rs.getString("current_pet"),
                            rs.getString("current_pet_name"),
                            rs.getString("current_morph"),
                            rs.getString("current_miniature"));

                    cache.put(uuid, data);
                    return data;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public UUID getUUID(String name) {
        String sql = "SELECT uuid FROM players WHERE name = ? LIMIT 1";
        try (Connection conn = database.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return UUID.fromString(rs.getString("uuid"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
