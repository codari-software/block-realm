package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GamemodeCommand implements CommandExecutor, TabCompleter {

    private final UtilitiesPlugin plugin;

    public GamemodeCommand(UtilitiesPlugin plugin) {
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

        if (!hasGroupPermission(player, Group.MODERADOR)) {
            handleNoPermission(player);
            return true;
        }
        if (args.length == 0) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &eOps! Tente usar: &f/" + label + " <0/1/2/3>"));
            return true;
        }
        try {
            GameMode gameMode = null;
            String arg = args[0].toLowerCase();

            switch (arg) {
                case "0":
                case "s":
                case "survival":
                    gameMode = GameMode.SURVIVAL;
                    break;
                case "1":
                case "c":
                case "creative":
                    gameMode = GameMode.CREATIVE;
                    break;
                case "2":
                case "a":
                case "adventure":
                    gameMode = GameMode.ADVENTURE;
                    break;
                case "3":
                case "sp":
                case "spectator":
                    gameMode = GameMode.SPECTATOR;
                    break;
                default:
                    
                    try {
                        int mode = Integer.parseInt(arg);
                        gameMode = GameMode.getByValue(mode);
                    } catch (NumberFormatException ignored) {
                    }
                    break;
            }

            if (gameMode != null) {
                player.setGameMode(gameMode);
                notifyAdmins("[LOG] " + player.getName() + " mudou o gamemode para " + gameMode.toString());
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» &eProntinho! Alterei seu modo de jogo para &f" + gameMode.toString()
                                + "&e."));
            } else {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» &cNão conheço esse modo de jogo."));
            }
        } catch (Exception e) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &cOcorreu um erro ao alterar o modo de jogo."));
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            String partial = args[0].toLowerCase();
            String[] modes = { "survival", "creative", "adventure", "spectator" };
            List<String> completions = new ArrayList<>();
            for (String mode : modes) {
                if (mode.startsWith(partial))
                    completions.add(mode);
            }
            return completions;
        }

        return Collections.emptyList();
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

    private void notifyAdmins(String message) {
        plugin.getLogger().info(message);
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (hasGroupPermission(p, Group.ADMIN)) {
                p.sendMessage(ChatColor.GRAY + message);
            }
        }
    }
}
