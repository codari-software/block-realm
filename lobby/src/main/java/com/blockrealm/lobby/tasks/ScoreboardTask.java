package com.blockrealm.lobby.tasks;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

public class ScoreboardTask extends BukkitRunnable {

    private int frameIndex = 0;
    private final String[] frames = {
            "&6&lBLOCK &b&lREALM",
            "&e&lBLOCK &b&lREALM",
            "&b&lBLOCK &b&lREALM",
            "&6&lBLOCK &3&lREALM",
            "&6&lBLOCK &b&lREALM"
    };

    public ScoreboardTask(LobbyPlugin plugin) {
    }

    @Override
    public void run() {
        if (frameIndex >= frames.length) {
            frameIndex = 0;
        }

        String title = ChatColor.translateAlternateColorCodes('&', frames[frameIndex]);

        for (Player player : Bukkit.getOnlinePlayers()) {
            updateScoreboard(player, title);
        }

        frameIndex++;
    }

    private void updateScoreboard(Player player, String title) {
        Scoreboard board = player.getScoreboard();
        if (board != null) {
            Objective obj = board.getObjective("lobbyContext");
            if (obj != null) {
                obj.setDisplayName(title);

                
                
                
                
            }
        }
    }
}
