package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class NametagManager {

    private final LobbyPlugin plugin;

    public NametagManager(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    
    
    
    public void setupScoreboard(Player player) {
        Scoreboard board = player.getScoreboard();

        for (Player target : Bukkit.getOnlinePlayers()) {
            Group targetGroup = getGroup(target);
            addPlayerToTeam(board, target, targetGroup);
        }
    }

    
    
    public void updateNametag(Player target) {
        Group group = getGroup(target);

        
        for (Player viewer : Bukkit.getOnlinePlayers()) {
            Scoreboard board = viewer.getScoreboard();
            addPlayerToTeam(board, target, group);
        }
    }

    private void addPlayerToTeam(Scoreboard board, Player player, Group group) {
        
        String teamName = String.format("%02d_%s", group.ordinal(), group.name());

        
        if (teamName.length() > 16) {
            teamName = teamName.substring(0, 16);
        }

        Team team = board.getTeam(teamName);
        if (team == null) {
            team = board.registerNewTeam(teamName);
        }

        
        
        String prefix = group.getFormattedTag() + " ";
        
        if (prefix.length() > 16)
            prefix = prefix.substring(0, 16);

        team.setPrefix(prefix);

        
        if (!team.hasEntry(player.getName())) {
            team.addEntry(player.getName());
        }

        
        
        
        
        
        
        
        
        
        
        
        
    }

    private Group getGroup(Player player) {
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        return (data != null) ? data.getGroup() : Group.MEMBRO;
    }
}
