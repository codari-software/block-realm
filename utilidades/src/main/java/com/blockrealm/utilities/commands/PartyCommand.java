package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.managers.PartyManager;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PartyCommand implements CommandExecutor, TabCompleter {

    private final UtilitiesPlugin plugin;
    private final PartyManager partyManager;

    public PartyCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
        this.partyManager = plugin.getPartyManager();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    "&6&lBlockly &8» &cApenas jogadores podem utilizar este comando."));
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            partyManager.openPartyMenu(player);
            return true;
        }

        String subCommand = args[0].toLowerCase();

        switch (subCommand) {
            case "convidar":
            case "invite":
                if (args.length < 2) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player,
                                    "msg.cmd.party.usage.invite")));
                    return true;
                }
                Player target = Bukkit.getPlayer(args[1]);
                if (target == null) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player,
                                    "msg.cmd.party.not_found")));
                    return true;
                }
                partyManager.invitePlayer(player, target);
                break;

            case "aceitar":
            case "accept":
                if (args.length < 2) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player,
                                    "msg.cmd.party.usage.accept")));
                    return true;
                }
                partyManager.acceptInvite(player, args[1]);
                break;

            case "negar":
            case "deny":
                if (args.length < 2) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player,
                                    "msg.cmd.party.usage.deny")));
                    return true;
                }
                partyManager.denyInvite(player);
                break;

            default:
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player,
                                "msg.cmd.party.unknown")));
                break;
        }

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            String partial = args[0].toLowerCase();
            if ("convidar".startsWith(partial))
                completions.add("convidar");
            return completions;
        } else if (args.length == 2 && args[0].equalsIgnoreCase("convidar")) {
            List<String> completions = new ArrayList<>();
            String partial = args[1].toLowerCase();
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (p.getName().toLowerCase().startsWith(partial)) {
                    completions.add(p.getName());
                }
            }
            return completions;
        }
        return Collections.emptyList();
    }
}
