package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TellCommand implements CommandExecutor {

    private static final Map<UUID, UUID> lastMessageSender = new HashMap<>();

    private final UtilitiesPlugin plugin;

    public TellCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Apenas jogadores.");
            return true;
        }

        Player player = (Player) sender;

        if (label.equalsIgnoreCase("r") || label.equalsIgnoreCase("reply")) {
            
            if (!lastMessageSender.containsKey(player.getUniqueId())) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.no_reply")));
                return true;
            }

            if (args.length == 0) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.usage.r")));
                return true;
            }

            UUID targetUUID = lastMessageSender.get(player.getUniqueId());
            Player target = Bukkit.getPlayer(targetUUID);

            if (target == null || !target.isOnline()) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.offline")));
                lastMessageSender.remove(player.getUniqueId());
                return true;
            }

            String message = String.join(" ", args);
            sendPrivateMessage(player, target, message);
            return true;
        }

        
        if (args.length < 2) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.usage")));
            return true;
        }

        Player target = Bukkit.getPlayer(args[0]);
        if (target == null) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.offline")));
            return true;
        }

        if (target.equals(player)) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.tell.self")));
            return true;
        }

        
        StringBuilder messageBuilder = new StringBuilder();
        for (int i = 1; i < args.length; i++) {
            messageBuilder.append(args[i]).append(" ");
        }
        String message = messageBuilder.toString().trim();

        sendPrivateMessage(player, target, message);
        return true;
    }

    private void sendPrivateMessage(Player sender, Player target, String message) {
        PlayerData senderData = plugin.getPlayerRepository()
                .getPlayer(sender.getUniqueId());
        
        
        
        

        
        
        
        
        
        
        
        
        
        

        if (senderData != null && !senderData.isAllowTell()) {
            
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(sender, "msg.tell.disabled_self"))); 
                                                                                                
            
            
            
            
            
            
            return;
        }

        PlayerData targetData = plugin.getPlayerRepository().getPlayer(target.getUniqueId());
        if (targetData != null && !targetData.isAllowTell()) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(sender, "msg.tell.disabled")));
            return;
        }

        sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(sender, "msg.cmd.tell.format.to").replace("%target%",
                        target.getName()).replace("%msg%", message)));
        target.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(target, "msg.cmd.tell.format.from")
                        .replace("%sender%", sender.getName()).replace("%msg%", message)));

        
        lastMessageSender.put(target.getUniqueId(), sender.getUniqueId());
    }
}
