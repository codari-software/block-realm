package com.blockrealm.lobby.utils;

import org.bukkit.Bukkit;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Score;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.ScoreboardManager;

public class LobbyScoreboard {

        private static String getMsg(Player player, String key) {
                return org.bukkit.plugin.java.JavaPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class)
                                .getLanguageManager().getMessage(player, key);
        }

        public static void setScoreboard(Player player) {
                ScoreboardManager manager = Bukkit.getScoreboardManager();
                Scoreboard board = manager.getNewScoreboard();

                
                Objective objective = board.registerNewObjective("lobbyContext", "dummy");
                objective.setDisplaySlot(DisplaySlot.SIDEBAR);
                objective.setDisplayName(
                                ChatColor.translateAlternateColorCodes('&', getMsg(player, "scoreboard.title")));

                
                
                addScore(objective, "&8&m----------------", 10);
                addScore(objective, " ", 9);

                
                PlayerData data = org.bukkit.plugin.java.JavaPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class)
                                .getPlayerRepository().getPlayer(player.getUniqueId());
                Group group = (data != null) ? data.getGroup() : Group.MEMBRO;
                String cargoDisplay = (group == Group.MEMBRO) ? getMsg(player, "word.member")
                                : group.getColor() + "[" + group.getName() + "]"; 
                                                                                  

                addScore(objective, getMsg(player, "scoreboard.rank") + cargoDisplay, 8);
                addScore(objective, getMsg(player, "scoreboard.coins") + "0", 7);
                addScore(objective, "  ", 6); 
                addScore(objective, getMsg(player, "scoreboard.lobby"), 5);
                addScore(objective, getMsg(player, "scoreboard.players") + Bukkit.getOnlinePlayers().size(), 4);
                addScore(objective, "   ", 3); 
                addScore(objective, "&8&m---------------- ", 2);

                String site = org.bukkit.plugin.java.JavaPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class)
                                .getConfig()
                                .getString("links.site");
                addScore(objective, " &e" + site, 1);

                player.setScoreboard(board);

                
                org.bukkit.plugin.java.JavaPlugin.getPlugin(com.blockrealm.lobby.LobbyPlugin.class)
                                .getNametagManager().setupScoreboard(player);
        }

        private static void addScore(Objective objective, String text, int scoreValue) {
                Score score = objective.getScore(ChatColor.translateAlternateColorCodes('&', text));
                score.setScore(scoreValue);
        }
}
