package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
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
import java.util.UUID;

public class GroupCommand implements CommandExecutor, TabCompleter {

    private final String PREFIX = ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» ");

    private final UtilitiesPlugin plugin;

    public GroupCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        
        if (sender instanceof Player) {
            Player player = (Player) sender;
            if (!hasGroupPermission(player, Group.ADMIN)) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.no_permission")));
                player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
                player.addPotionEffect(
                        new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 40, 1));
                return true;
            }
        }

        if (args.length == 0) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage((sender instanceof Player) ? (Player) sender : null,
                            "msg.cmd.group.usage")));
            return true;
        }

        if (args[0].equalsIgnoreCase("list")) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage((sender instanceof Player) ? (Player) sender : null,
                            "msg.cmd.group.list.header")));
            for (Group group : Group.values()) {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        PREFIX + "&f- " + group.getColor() + group.getName() + " &7(" + group.name() + ")"));
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("set")) {
            if (args.length < 3) {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage((sender instanceof Player) ? (Player) sender : null,
                                "msg.cmd.group.usage.set")));
                return true;
            }

            String targetName = args[1];
            String groupName = args[2].toUpperCase();

            Group group;
            try {
                group = Group.valueOf(groupName);
            } catch (IllegalArgumentException e) {
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage((sender instanceof Player) ? (Player) sender : null,
                                "msg.cmd.group.unknown")));
                return true;
            }

            Group senderGroupTemp = null;
            if (sender instanceof Player) {
                Player player = (Player) sender;
                if (targetName.equalsIgnoreCase(player.getName())) {
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.group.self_set")));
                    return true;
                }

                PlayerData senderData = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
                senderGroupTemp = (senderData != null) ? senderData.getGroup() : Group.MEMBRO;
                if (group.ordinal() < senderGroupTemp.ordinal()) {
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.group.superior")));
                    return true;
                }
            }
            final Group finalSenderGroup = senderGroupTemp;

            
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                UUID uuid = null;
                Player target = Bukkit.getPlayer(targetName);
                if (target != null) {
                    uuid = target.getUniqueId();
                } else {
                    
                    uuid = plugin.getPlayerRepository().getUUID(targetName);
                    if (uuid == null) {
                        sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                plugin.getLanguageManager().getMessage(
                                        (sender instanceof Player) ? (Player) sender : null,
                                        "msg.cmd.group.not_found")));
                        return;
                    }
                }

                PlayerData data = plugin.getPlayerRepository().getPlayer(uuid);
                String resultName = (data != null) ? data.getName() : targetName;

                
                if (data != null && finalSenderGroup != null) {
                    if (data.getGroup().ordinal() < finalSenderGroup.ordinal()) {
                        sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                plugin.getLanguageManager().getMessage(
                                        (sender instanceof Player) ? (Player) sender : null,
                                        "msg.cmd.group.target_superior")));
                        return;
                    }
                }

                if (data != null && data.getGroup() == group) {
                    sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(
                                    (sender instanceof Player) ? (Player) sender : null,
                                    "msg.cmd.group.already")));
                    return;
                }

                plugin.getPlayerRepository().setGroup(uuid, group);

                String groupDisplay = group.getColor() + group.getName();
                sender.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager()
                                .getMessage((sender instanceof Player) ? (Player) sender : null,
                                        "msg.cmd.group.success")
                                .replace("%target%", resultName).replace("%group%", groupDisplay)));

                
                final UUID finalUUID = uuid;
                Bukkit.getScheduler().runTask(plugin, () -> {
                    Player onlineTarget = Bukkit.getPlayer(finalUUID);
                    if (onlineTarget != null && onlineTarget.isOnline()) {
                        String grp = group.getColor() + group.getName();
                        onlineTarget.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                plugin.getLanguageManager().getMessage(onlineTarget, "msg.cmd.group.notify")
                                        .replace("%group%", grp)));

                        
                        
                        

                        
                        

                        
                        plugin.getVanishManager().refreshFor(onlineTarget);

                        
                        if (group == Group.MEMBRO) {
                            onlineTarget.setGameMode(org.bukkit.GameMode.SURVIVAL);
                            onlineTarget.setAllowFlight(false);
                            onlineTarget.setFlying(false);
                        } else if (plugin.getVanishManager().isStaff(onlineTarget)) {
                            
                        }

                        
                        if (plugin.getVanishManager().isVanished(onlineTarget)
                                && !plugin.getVanishManager().isStaff(onlineTarget)) {
                            plugin.getVanishManager().setVanished(onlineTarget, false);
                            onlineTarget.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                    plugin.getLanguageManager().getMessage(onlineTarget,
                                            "msg.cmd.group.vanish_reset")));
                        }
                    }
                });
            });
            return true;
        }

        return false;

    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!(sender instanceof Player))
            return Collections.emptyList();
        Player player = (Player) sender;

        if (!hasGroupPermission(player, Group.ADMIN)) {
            return Collections.emptyList();
        }

        List<String> completions = new ArrayList<>();

        if (args.length == 1) {
            String partial = args[0].toLowerCase();
            if ("set".startsWith(partial))
                completions.add("set");
            if ("list".startsWith(partial))
                completions.add("list");
            return completions;
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
            String partial = args[1].toLowerCase();
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (p.getName().toLowerCase().startsWith(partial)) {
                    completions.add(p.getName());
                }
            }
            return completions;
        }

        if (args.length == 3 && args[0].equalsIgnoreCase("set")) {
            String partial = args[2].toLowerCase();
            for (Group group : Group.values()) {
                if (group.name().toLowerCase().startsWith(partial)) {
                    completions.add(group.name());
                }
            }
            return completions;
        }

        return Collections.emptyList();
    }

    private boolean hasGroupPermission(Player player, Group requiredGroup) {
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        
        Group playerGroup = (data != null) ? data.getGroup() : Group.MEMBRO;
        
        return playerGroup.ordinal() <= requiredGroup.ordinal();
    }
}
