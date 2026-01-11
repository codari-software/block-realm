package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;

public class ClanCommand implements CommandExecutor {

    private final UtilitiesPlugin plugin;

    public ClanCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player))
            return true;
        Player player = (Player) sender;

        if (args.length > 0) {
            String subcommand = args[0];

            if (subcommand.equalsIgnoreCase("aceitar")) {
                if (args.length > 1) {
                    String clanName = getArgString(args, 1);
                    plugin.getClanManager().acceptInvite(player, clanName);
                } else {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.clan.usage.accept")));
                }
            } else if (subcommand.equalsIgnoreCase("negar")) {
                if (args.length > 1) {
                    String clanName = getArgString(args, 1);
                    plugin.getClanManager().denyInvite(player, clanName);
                } else {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.clan.usage.deny")));
                }
            } else {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.clan.unknown")));
                plugin.getClanManager().openClanMenu(player);
            }
        } else {
            plugin.getClanManager().openClanMenu(player);
        }
        return true;
    }

    private String getArgString(String[] args, int start) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < args.length; i++) {
            sb.append(args[i]);
            if (i < args.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}
