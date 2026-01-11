package com.blockrealm.utilities.managers;

import com.blockrealm.utilities.UtilitiesPlugin;
import com.blockrealm.utilities.database.FriendRepository;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class FriendManager {

    private final UtilitiesPlugin plugin;
    private final FriendRepository repository;

    public FriendManager(UtilitiesPlugin plugin, FriendRepository repository) {
        this.plugin = plugin;
        this.repository = repository;
    }

    public void openFriendsMenu(Player player) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            List<UUID> friends = repository.getFriends(player.getUniqueId());
            List<UUID> requests = repository.getPendingRequests(player.getUniqueId());

            Bukkit.getScheduler().runTask(plugin, () -> {
                Inventory gui = Bukkit.createInventory(null, 54,
                        plugin.getLanguageManager().getMessage(player, "menu.friend.list.title"));

                
                int slot = 0;
                for (UUID friendUUID : friends) {
                    if (slot >= 45)
                        break;

                    OfflinePlayer offlineFriend = Bukkit.getOfflinePlayer(friendUUID);
                    String name = offlineFriend.getName() != null ? offlineFriend.getName() : "Desconhecido";
                    boolean isOnline = offlineFriend.isOnline();

                    ItemStack head = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
                    SkullMeta meta = (SkullMeta) head.getItemMeta();
                    meta.setOwner(name);
                    meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                            (isOnline ? "&a" : "&c") + name));

                    List<String> lore = new ArrayList<>();
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            isOnline ? plugin.getLanguageManager().getMessage(player, "lore.status.online")
                                    : plugin.getLanguageManager().getMessage(player, "lore.status.offline")));
                    lore.add("");
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "lore.click_manage")));

                    meta.setLore(lore);
                    head.setItemMeta(meta);

                    gui.setItem(slot++, head);
                }

                
                ItemStack requestsItem = new ItemStack(Material.BOOK_AND_QUILL);
                ItemMeta meta = requestsItem.getItemMeta();
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "item.friend.requests.name")));
                List<String> lore = new ArrayList<>();
                if (requests.isEmpty()) {
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.friend.requests.none")));
                } else {
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "msg.friend.requests.count")
                                    .replace("%count%", String.valueOf(requests.size()))));
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "lore.click_view")));
                }
                meta.setLore(lore);
                requestsItem.setItemMeta(meta);
                gui.setItem(49, requestsItem);

                player.openInventory(gui);
            });
        });
    }

    public void openRequestsMenu(Player player) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            List<UUID> requests = repository.getPendingRequests(player.getUniqueId());

            Bukkit.getScheduler().runTask(plugin, () -> {
                Inventory gui = Bukkit.createInventory(null, 36,
                        plugin.getLanguageManager().getMessage(player, "menu.friend.requests.title"));

                int slot = 0;
                for (UUID reqUUID : requests) {
                    OfflinePlayer requester = Bukkit.getOfflinePlayer(reqUUID);
                    String name = requester.getName() != null ? requester.getName() : "Desconhecido";

                    ItemStack head = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
                    SkullMeta meta = (SkullMeta) head.getItemMeta();
                    meta.setOwner(name);
                    meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', "&e" + name));
                    List<String> lore = new ArrayList<>();
                    lore.add("");
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "lore.left_accept")));
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "lore.right_deny")));
                    meta.setLore(lore);
                    head.setItemMeta(meta);
                    gui.setItem(slot++, head);
                }

                
                ItemStack back = new ItemStack(Material.ARROW);
                ItemMeta meta = back.getItemMeta();
                meta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "item.back.name")));
                back.setItemMeta(meta);
                gui.setItem(31, back);

                player.openInventory(gui);
            });
        });
    }

    public void openFriendManagement(Player player, String targetName) {
        Inventory gui = Bukkit.createInventory(null, 27,
                plugin.getLanguageManager().getMessage(player, "menu.friend.manage.prefix") + targetName);

        ItemStack skull = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
        SkullMeta skullMeta = (SkullMeta) skull.getItemMeta();
        skullMeta.setOwner(targetName);
        skullMeta.setDisplayName(ChatColor.YELLOW + targetName);
        skull.setItemMeta(skullMeta);
        gui.setItem(13, skull); 

        ItemStack remove = new ItemStack(Material.TNT);
        ItemMeta removeMeta = remove.getItemMeta();
        removeMeta.setDisplayName(
                ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.friend.remove.name"));
        remove.setItemMeta(removeMeta);
        gui.setItem(15, remove);

        ItemStack back = new ItemStack(Material.ARROW);
        ItemMeta backMeta = back.getItemMeta();
        backMeta.setDisplayName(ChatColor.RED + plugin.getLanguageManager().getMessage(player, "item.back.name"));
        back.setItemMeta(backMeta);
        gui.setItem(11, back);

        player.openInventory(gui);
    }
}
