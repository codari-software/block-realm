package com.blockrealm.lobby.commands;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.command.TabCompleter;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

import com.blockrealm.utilities.utils.Group;
import com.blockrealm.utilities.database.PlayerData;

public class GeneralCommands implements CommandExecutor, TabCompleter {

    private final LobbyPlugin plugin;

    public GeneralCommands(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &cApenas jogadores podem utilizar este comando."));
            return true;
        }

        Player player = (Player) sender;

        
        if (label.equalsIgnoreCase("fly")) {
            if (!hasGroupPermission(player, Group.GALACTICO)) {
                handleNoPermission(player);
                return true;
            }
            player.setAllowFlight(!player.getAllowFlight());
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    player.getAllowFlight() ? "&6&lBlockly &8» &eAtivei seu modo de voo!"
                            : "&6&lBlockly &8» &eDesativei seu modo de voo."));
            return true;
        }

        
        if (label.equalsIgnoreCase("chatclear") || label.equalsIgnoreCase("cc")) {
            if (!hasGroupPermission(player, Group.ADMIN)) {
                handleNoPermission(player);
                return true;
            }
            for (Player p : Bukkit.getOnlinePlayers()) {
                for (int i = 0; i < 100; i++)
                    p.sendMessage("");
            }
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &eLimpei o nosso chat para ficar mais organizado!"));
            return true;
        }

        if (label.equalsIgnoreCase("setlobby") || label.equalsIgnoreCase("setspawn")) {
            if (!hasGroupPermission(player, Group.CEO)) {
                handleNoPermission(player);
                return true;
            }
            Location loc = player.getLocation();
            plugin.getConfig().set("lobby.world", loc.getWorld().getName());
            plugin.getConfig().set("lobby.x", loc.getX());
            plugin.getConfig().set("lobby.y", loc.getY());
            plugin.getConfig().set("lobby.z", loc.getZ());
            plugin.getConfig().set("lobby.yaw", loc.getYaw());
            plugin.getConfig().set("lobby.pitch", loc.getPitch());
            plugin.saveConfig();
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &eDefini este local como o novo ponto de Spawn!"));
            return true;
        }

        return false;
    }

    private void handleNoPermission(Player player) {
        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                "&6&lBlockly &8» &cVocê não tem permissão para utilizar este comando."));
        player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
        player.addPotionEffect(new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 40, 1));
    }

    private boolean hasGroupPermission(Player player, Group requiredGroup) {
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        Group playerGroup = (data != null) ? data.getGroup() : Group.MEMBRO;
        return playerGroup.ordinal() <= requiredGroup.ordinal();
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return Collections.emptyList();
    }
}
