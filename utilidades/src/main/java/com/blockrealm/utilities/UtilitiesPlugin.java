package com.blockrealm.utilities;

import org.bukkit.plugin.java.JavaPlugin;

public class UtilitiesPlugin extends JavaPlugin {

    private static UtilitiesPlugin instance;
    private com.blockrealm.utilities.managers.LanguageManager languageManager;
    private com.blockrealm.utilities.database.Database database;
    private com.blockrealm.utilities.database.PlayerRepository playerRepository;
    private com.blockrealm.utilities.managers.VanishManager vanishManager;

    private com.blockrealm.utilities.database.ClanRepository clanRepository;
    private com.blockrealm.utilities.managers.ClanManager clanManager;

    private com.blockrealm.utilities.database.FriendRepository friendRepository;
    private com.blockrealm.utilities.managers.FriendManager friendManager;

    private com.blockrealm.utilities.database.PartyRepository partyRepository;
    private com.blockrealm.utilities.managers.PartyManager partyManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        this.database = new com.blockrealm.utilities.database.Database(this);

        
        this.playerRepository = new com.blockrealm.utilities.database.PlayerRepository(database);
        this.playerRepository.createTable();

        this.clanRepository = new com.blockrealm.utilities.database.ClanRepository(database);
        this.clanRepository.createTables();

        this.friendRepository = new com.blockrealm.utilities.database.FriendRepository(database);
        this.friendRepository.createTable();

        this.partyRepository = new com.blockrealm.utilities.database.PartyRepository(database);
        this.partyRepository.createTables();

        
        this.languageManager = new com.blockrealm.utilities.managers.LanguageManager(this);
        this.vanishManager = new com.blockrealm.utilities.managers.VanishManager(this);
        this.clanManager = new com.blockrealm.utilities.managers.ClanManager(this);
        this.friendManager = new com.blockrealm.utilities.managers.FriendManager(this, friendRepository);
        this.partyManager = new com.blockrealm.utilities.managers.PartyManager(this);

        
        getCommand("gm").setExecutor(new com.blockrealm.utilities.commands.GamemodeCommand(this));
        getCommand("tp").setExecutor(new com.blockrealm.utilities.commands.TeleportCommand(this));
        getCommand("tell").setExecutor(new com.blockrealm.utilities.commands.TellCommand(this));
        getCommand("r").setExecutor(new com.blockrealm.utilities.commands.TellCommand(this)); 
                                                                                              
        getCommand("vanish").setExecutor(new com.blockrealm.utilities.commands.VanishCommand(this));
        getCommand("group").setExecutor(new com.blockrealm.utilities.commands.GroupCommand(this));
        getCommand("clan").setExecutor(new com.blockrealm.utilities.commands.ClanCommand(this));
        getCommand("amigos").setExecutor(new com.blockrealm.utilities.commands.FriendCommand(this));
        getCommand("party").setExecutor(new com.blockrealm.utilities.commands.PartyCommand(this));
        getCommand("pc").setExecutor(new com.blockrealm.utilities.commands.PartyChatCommand(this));

        
        getServer().getPluginManager().registerEvents(new com.blockrealm.utilities.listeners.PartyListener(this), this);
    }

    @Override
    public void onDisable() {
        if (partyManager != null) {
            partyManager.disbandAllParties();
        }
        if (database != null) {
            database.close();
        }
    }

    public static UtilitiesPlugin getInstance() {
        return instance;
    }

    public com.blockrealm.utilities.managers.LanguageManager getLanguageManager() {
        return languageManager;
    }

    public com.blockrealm.utilities.database.Database getSQLDatabase() {
        return database;
    }

    public com.blockrealm.utilities.database.PlayerRepository getPlayerRepository() {
        return playerRepository;
    }

    public com.blockrealm.utilities.managers.VanishManager getVanishManager() {
        return vanishManager;
    }

    public com.blockrealm.utilities.database.ClanRepository getClanRepository() {
        return clanRepository;
    }

    public com.blockrealm.utilities.managers.ClanManager getClanManager() {
        return clanManager;
    }

    public com.blockrealm.utilities.database.FriendRepository getFriendRepository() {
        return friendRepository;
    }

    public com.blockrealm.utilities.managers.FriendManager getFriendManager() {
        return friendManager;
    }

    public com.blockrealm.utilities.database.PartyRepository getPartyRepository() {
        return partyRepository;
    }

    public com.blockrealm.utilities.managers.PartyManager getPartyManager() {
        return partyManager;
    }
}
