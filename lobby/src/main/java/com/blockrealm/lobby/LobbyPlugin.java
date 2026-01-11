package com.blockrealm.lobby;

import com.blockrealm.lobby.managers.*;
import com.blockrealm.lobby.listeners.*;
import com.blockrealm.lobby.commands.*;
import com.blockrealm.lobby.tasks.*;
import com.blockrealm.lobby.utils.SignGUI;
import com.blockrealm.lobby.utils.AnvilGUI;
import com.blockrealm.utilities.UtilitiesPlugin;

import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.PluginManager;

public class LobbyPlugin extends JavaPlugin {

    private static LobbyPlugin instance;
    private SignGUI signGUI;
    private AnvilGUI anvilGUI;
    private NametagManager nametagManager;
    private EmoteManager emoteManager;
    private AchievementManager achievementManager;
    private MusicManager musicManager;
    private PetManager petManager;
    private MorphManager morphManager;
    private MiniatureManager miniatureManager;

    private HotbarManager hotbarManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        if (!getServer().getPluginManager().isPluginEnabled("Utilities")) {
            getLogger().severe("Utilities plugin not found! Disabling Lobby.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        try {
            
            getLogger().info("Initializing utils...");
            signGUI = new SignGUI(this);
            anvilGUI = new AnvilGUI(this);

            
            getLogger().info("Initializing managers...");
            nametagManager = new NametagManager(this);
            achievementManager = new AchievementManager(this);

            hotbarManager = new HotbarManager();
            musicManager = new MusicManager(this);
            emoteManager = new EmoteManager(this);
            petManager = new PetManager(this);
            morphManager = new MorphManager(this);
            miniatureManager = new MiniatureManager(this);

            
            getLogger().info("Registering listeners...");
            PluginManager pm = getServer().getPluginManager();
            pm.registerEvents(new PlayerJoinListener(this), this);
            pm.registerEvents(new PlayerInteractListener(this), this);
            pm.registerEvents(new ChatListener(), this);
            pm.registerEvents(new GuiListener(), this);
            pm.registerEvents(new PreventionListener(), this);
            pm.registerEvents(new ProtectionListener(), this);
            pm.registerEvents(new GadgetListener(this), this);

            
            GeneralCommands generalCommands = new GeneralCommands(this);
            getCommand("fly").setExecutor(generalCommands);
            getCommand("chatclear").setExecutor(generalCommands);
            getCommand("setlobby").setExecutor(generalCommands);

            getCommand("music").setExecutor(new MusicCommand(this));

            
            new TablistTask(this).runTaskTimer(this, 10, 20L);
            new ScoreboardTask(this).runTaskTimer(this, 10L, 10L);
            new RainbowArmorTask(this).runTaskTimer(this, 0L, 2L);
            new ParticleTask(this).runTaskTimer(this, 0L, 2L);

            
            getServer().getScheduler().runTaskLater(this, () -> {
                for (org.bukkit.World world : getServer().getWorlds()) {
                    world.setDifficulty(org.bukkit.Difficulty.EASY);
                    world.setGameRuleValue("doMobSpawning", "false");
                }
            }, 20L);
            getServer().getScheduler().runTaskTimer(this, () -> {
                for (org.bukkit.World world : getServer().getWorlds()) {
                    for (org.bukkit.entity.Entity entity : world.getEntities()) {
                        if (entity.getType() == org.bukkit.entity.EntityType.DROPPED_ITEM) {
                            entity.remove();
                        }
                    }
                }
            }, 1200L, 1200L);

            
            if (getConfig().contains("lobby.world")) {
                org.bukkit.World world = org.bukkit.Bukkit.getWorld(getConfig().getString("lobby.world"));
                if (world != null) {
                    world.setDifficulty(org.bukkit.Difficulty.PEACEFUL);
                    world.setGameRuleValue("doMobSpawning", "false");
                    world.setGameRuleValue("doDaylightCycle", "false");
                    world.setTime(18000);

                    world.getEntities().stream()
                            .filter(e -> e instanceof org.bukkit.entity.Monster || e instanceof org.bukkit.entity.Slime)
                            .forEach(org.bukkit.entity.Entity::remove);
                }
            }

            getLogger().info("LobbyPlugin has been enabled successfully!");
        } catch (Exception e) {
            getLogger().severe("Failed to initialize LobbyPlugin: " + e.getMessage());
            e.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        if (petManager != null) {
            petManager.removeAll();
        }

        if (morphManager != null) {
            morphManager.cleanup();
        }

        if (miniatureManager != null) {
            miniatureManager.onDisable();
        }
    }

    

    public com.blockrealm.utilities.managers.LanguageManager getLanguageManager() {
        return UtilitiesPlugin.getInstance().getLanguageManager();
    }

    public com.blockrealm.utilities.database.Database getLobbyDatabase() {
        return UtilitiesPlugin.getInstance().getSQLDatabase();
    }

    public com.blockrealm.utilities.database.PlayerRepository getPlayerRepository() {
        return UtilitiesPlugin.getInstance().getPlayerRepository();
    }

    public com.blockrealm.utilities.managers.VanishManager getVanishManager() {
        return UtilitiesPlugin.getInstance().getVanishManager();
    }

    public com.blockrealm.utilities.managers.FriendManager getFriendManager() {
        return UtilitiesPlugin.getInstance().getFriendManager();
    }

    public com.blockrealm.utilities.managers.PartyManager getPartyManager() {
        return UtilitiesPlugin.getInstance().getPartyManager();
    }

    public com.blockrealm.utilities.managers.ClanManager getClanManager() {
        return UtilitiesPlugin.getInstance().getClanManager();
    }

    public com.blockrealm.utilities.database.FriendRepository getFriendRepository() {
        return UtilitiesPlugin.getInstance().getFriendRepository();
    }

    public com.blockrealm.utilities.database.PartyRepository getPartyRepository() {
        return UtilitiesPlugin.getInstance().getPartyRepository();
    }

    

    public com.blockrealm.lobby.utils.SignGUI getSignGUI() {
        return signGUI;
    }

    public com.blockrealm.lobby.utils.AnvilGUI getAnvilGUI() {
        return anvilGUI;
    }

    public NametagManager getNametagManager() {
        return nametagManager;
    }

    public com.blockrealm.lobby.managers.AchievementManager getAchievementManager() {
        return achievementManager;
    }

    public static LobbyPlugin getInstance() {
        return instance;
    }

    public com.blockrealm.lobby.managers.HotbarManager getHotbarManager() {
        return hotbarManager;
    }

    public com.blockrealm.lobby.managers.MusicManager getMusicManager() {
        return musicManager;
    }

    public com.blockrealm.lobby.managers.EmoteManager getEmoteManager() {
        return emoteManager;
    }

    public com.blockrealm.lobby.managers.PetManager getPetManager() {
        return petManager;
    }

    public com.blockrealm.lobby.managers.MorphManager getMorphManager() {
        return morphManager;
    }

    public com.blockrealm.lobby.managers.MiniatureManager getMiniatureManager() {
        return miniatureManager;
    }
}
