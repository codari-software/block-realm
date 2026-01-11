package com.blockrealm.utilities.commands;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.managers.FriendManager;
import com.blockrealm.utilities.database.FriendRepository;
import com.blockrealm.utilities.database.PlayerData;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;

public class FriendCommand implements CommandExecutor, org.bukkit.command.TabCompleter {

    private final String PREFIX = ChatColor.translateAlternateColorCodes('&', "&6&lBlockly &8» ");
    private final UtilitiesPlugin plugin;
    private final FriendManager manager;
    private final FriendRepository repository;

    public FriendCommand(UtilitiesPlugin plugin) {
        this.plugin = plugin;
        this.manager = plugin.getFriendManager();
        this.repository = plugin.getFriendRepository();
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage(PREFIX + ChatColor.RED + "Apenas jogadores.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length > 0 && args[0].equalsIgnoreCase("lista")) {
            manager.openFriendsMenu(player);
            return true;
        }

        if (args.length == 0) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.usage")));
            return true;
        }

        if (args[0].equalsIgnoreCase("adicionar") || args[0].equalsIgnoreCase("add")) {
            if (args.length < 2) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.usage.add")));
                return true;
            }

            String targetName = args[1];
            if (targetName.equalsIgnoreCase(player.getName())) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.self")));
                return true;
            }

            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                Player target = Bukkit.getPlayer(targetName);
                UUID targetId = null;
                if (target != null) {
                    targetId = target.getUniqueId();
                } else {
                    targetId = plugin.getPlayerRepository().getUUID(targetName);
                    if (targetId == null) {
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.not_found")));
                        return;
                    }
                }

                if (repository.areFriends(player.getUniqueId(), targetId)) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.already")));
                    return;
                }

                PlayerData senderData = plugin.getPlayerRepository()
                        .getPlayer(player.getUniqueId());
                if (senderData != null && !senderData.isAllowFriend()) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.friend.disabled_self")));
                    return;
                }

                PlayerData targetData = plugin.getPlayerRepository().getPlayer(targetId);
                if (targetData != null && !targetData.isAllowFriend()) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.friend.disabled")));
                    return;
                }

                if (repository.hasPendingRequest(player.getUniqueId(), targetId)) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.pending")));
                    return;
                }

                repository.sendRequest(player.getUniqueId(), targetId);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.sent").replace("%target%",
                                targetName)));

                if (target.isOnline()) {
                    String receivedText = plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.received")
                            .replace("%sender%", player.getName());
                    TextComponent message = new TextComponent(
                            ChatColor.translateAlternateColorCodes('&', receivedText));

                    TextComponent accept = new TextComponent(
                            plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.accept_btn"));
                    accept.setColor(net.md_5.bungee.api.ChatColor.GREEN);
                    accept.setBold(true);
                    accept.setClickEvent(
                            new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/amigos aceitar " + player.getName()));
                    accept.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                            new ComponentBuilder(
                                    plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.hover.accept"))
                                    .create()));

                    TextComponent deny = new TextComponent(
                            plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.deny_btn"));
                    deny.setColor(net.md_5.bungee.api.ChatColor.RED);
                    deny.setBold(true);
                    deny.setClickEvent(
                            new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/amigos negar " + player.getName()));
                    deny.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                            new ComponentBuilder(
                                    plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.hover.deny"))
                                    .create()));

                    message.addExtra(accept);
                    message.addExtra(deny);

                    target.spigot().sendMessage(message);
                }
            });
            return true;
        }

        if (args[0].equalsIgnoreCase("aceitar")) {
            if (args.length < 2) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.usage.accept")));
                return true;
            }
            String targetName = args[1];
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                Player target = Bukkit.getPlayer(targetName);
                UUID targetId = null;
                if (target != null) {
                    targetId = target.getUniqueId();
                } else {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.not_found_online")));
                    return;
                }

                if (!repository.hasPendingRequest(targetId, player.getUniqueId())) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.no_request")));
                    return;
                }

                repository.acceptRequest(player.getUniqueId(), targetId);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.accepted").replace("%target%",
                                targetName)));

                if (target.isOnline()) {
                    target.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.accepted_target")
                                    .replace("%player%", player.getName())));
                }

                Bukkit.getScheduler().runTask(plugin, () -> {
                    ItemStack item = player.getInventory().getItem(8);
                    if (item != null && item.getType() == Material.INK_SACK && item.getDurability() == 5) {
                        if (target != null && target.isOnline()) {
                            player.showPlayer(target);
                        }
                    }
                    if (target != null && target.isOnline()) {
                        ItemStack tItem = target.getInventory().getItem(8);
                        if (tItem != null && tItem.getType() == Material.INK_SACK && tItem.getDurability() == 5) {
                            target.showPlayer(player);
                        }
                    }
                });
            });
            return true;
        }

        if (args[0].equalsIgnoreCase("pedidos")) {
            manager.openRequestsMenu(player);
            return true;
        }

        if (args[0].equalsIgnoreCase("negar")) {
            if (args.length < 2) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.usage.deny")));
                return true;
            }
            String targetName = args[1];
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                Player target = Bukkit.getPlayer(targetName);
                UUID targetId = null;
                if (target != null) {
                    targetId = target.getUniqueId();
                } else {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.not_found_online")));
                    return;
                }

                if (!repository.hasPendingRequest(targetId, player.getUniqueId())) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.no_request")));
                    return;
                }

                repository.removeFriend(player.getUniqueId(), targetId);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.denied").replace("%target%",
                                targetName)));

                if (target.isOnline()) {
                    target.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(target, "msg.cmd.friend.denied_target")
                                    .replace("%player%", player.getName())));
                }
            });
            return true;
        }

        if (args[0].equalsIgnoreCase("remover")) {
            if (args.length < 2) {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.usage.remove")));
                return true;
            }
            String targetName = args[1];
            Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
                Player target = Bukkit.getPlayer(targetName);
                UUID targetId = null;

                if (target != null) {
                    targetId = target.getUniqueId();
                } else {
                    targetId = plugin.getPlayerRepository().getUUID(targetName);
                    if (targetId == null) {
                        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                                plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.not_found")));
                        return;
                    }
                }

                if (!repository.areFriends(player.getUniqueId(), targetId)) {
                    player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.not_friends")));
                    return;
                }

                repository.removeFriend(player.getUniqueId(), targetId);
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.removed").replace("%target%",
                                targetName)));
            });
            return true;
        }

        player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMessage(player, "msg.cmd.friend.help")));
        return true;
    }

    @Override
    public java.util.List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            java.util.List<String> completions = new java.util.ArrayList<>();
            String partial = args[0].toLowerCase();
            if ("adicionar".startsWith(partial))
                completions.add("adicionar");
            if ("remover".startsWith(partial))
                completions.add("remover");
            if ("aceitar".startsWith(partial))
                completions.add("aceitar");
            if ("negar".startsWith(partial))
                completions.add("negar");
            if ("pedidos".startsWith(partial))
                completions.add("pedidos");
            if ("lista".startsWith(partial))
                completions.add("lista");
            return completions;
        }

        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("adicionar") || args[0].equalsIgnoreCase("remover")
                    || args[0].equalsIgnoreCase("aceitar") || args[0].equalsIgnoreCase("negar")) {
                java.util.List<String> completions = new java.util.ArrayList<>();
                String partial = args[1].toLowerCase();
                for (Player p : Bukkit.getOnlinePlayers()) {
                    if (p.getName().toLowerCase().startsWith(partial)) {
                        completions.add(p.getName());
                    }
                }
                return completions;
            }
        }

        return java.util.Collections.emptyList();
    }
}
