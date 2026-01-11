package com.blockrealm.utilities.managers;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class VanishManager {

    private final UtilitiesPlugin plugin;
    private final Set<UUID> vanishedPlayers = new HashSet<>();

    public VanishManager(UtilitiesPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean isVanished(Player player) {
        return vanishedPlayers.contains(player.getUniqueId());
    }

    public void setVanished(Player player, boolean vanished) {
        if (vanished) {
            vanishedPlayers.add(player.getUniqueId());
            player.setMetadata("vanished", new FixedMetadataValue(plugin, true));
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.vanish.enabled")));

            
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (isAdmin(p)) {
                    String msg = plugin.getLanguageManager().getMessage(p, "msg.vanish.log.enabled").replace("%player%",
                            player.getName());
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                }

                if (p.equals(player))
                    continue;
                if (!isStaff(p)) {
                    p.hidePlayer(player);
                } else {
                    p.showPlayer(player); 
                }
            }

        } else {
            vanishedPlayers.remove(player.getUniqueId());
            player.removeMetadata("vanished", plugin);
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.vanish.disabled")));

            for (Player p : Bukkit.getOnlinePlayers()) {
                if (isAdmin(p)) {
                    String msg = plugin.getLanguageManager().getMessage(p, "msg.vanish.log.disabled")
                            .replace("%player%", player.getName());
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
                }

                if (!p.equals(player)) {
                    p.showPlayer(player);
                }
            }
        }
    }

    public boolean isStaff(Player player) {
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        if (data == null)
            return false;
        Group group = data.getGroup();
        return group.ordinal() <= Group.MODERADOR.ordinal();
    }

    public void refreshFor(Player viewer) {
        boolean isViewerStaff = isStaff(viewer);
        for (UUID vanishedId : vanishedPlayers) {
            Player vanishedPlayer = Bukkit.getPlayer(vanishedId);
            if (vanishedPlayer != null && vanishedPlayer.isOnline()) {
                if (isViewerStaff) {
                    viewer.showPlayer(vanishedPlayer);
                } else {
                    viewer.hidePlayer(vanishedPlayer);
                }
            }
        }
    }

    public boolean isAdmin(Player player) {
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        if (data == null)
            return false;
        Group group = data.getGroup();
        return group.ordinal() <= Group.ADMIN.ordinal();
    }
}
