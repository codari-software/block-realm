package com.blockrealm.lobby.tasks;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.Scoreboard;

import java.util.ArrayList;
import java.util.List;

public class TitleAnimationTask extends BukkitRunnable {

    private int index = 0;
    private final List<String> frames = new ArrayList<>();

    public TitleAnimationTask() {
        
        frames.add("&6&lBLOCK &b&lREALM");
        frames.add("&6&lBLOCK &b&lREALM");
        frames.add("&e&lBLOCK &b&lREALM");
        frames.add("&f&lBLOCK &b&lREALM");
        frames.add("&f&lBLOCK &3&lREALM");
        frames.add("&f&lBLOCK &b&lREALM");
        frames.add("&e&lBLOCK &b&lREALM");
        frames.add("&6&lBLOCK &b&lREALM");
        frames.add("&6&lBLOCK &b&lREALM");
        frames.add("&6&lBLOCK &3&lREALM");
        frames.add("&6&lBLOCK &3&lREALM");
        frames.add("&6&lBLOCK &b&lREALM");
    }

    @Override
    public void run() {
        if (frames.isEmpty())
            return;

        String title = ChatColor.translateAlternateColorCodes('&', frames.get(index));
        index++;
        if (index >= frames.size()) {
            index = 0;
        }

        for (Player player : Bukkit.getOnlinePlayers()) {
            Scoreboard board = player.getScoreboard();
            if (board != null) {
                Objective objective = board.getObjective("lobbyContext");
                if (objective != null) {
                    objective.setDisplayName(title);
                }
            }
        }
    }
}
