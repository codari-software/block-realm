package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.lobby.database.AchievementRepository;
import com.blockrealm.lobby.model.Achievement;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class AchievementManager {

    private final LobbyPlugin plugin;
    private final AchievementRepository repository;

    public AchievementManager(LobbyPlugin plugin) {
        this.plugin = plugin;
        this.repository = new AchievementRepository(plugin.getLobbyDatabase());
        this.repository.createTable();
    }

    public void unlockAchievement(Player player, Achievement achievement) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            if (repository.hasAchievement(player.getUniqueId(), achievement)) {
                return; 
            }

            repository.unlock(player.getUniqueId(), achievement);

            Bukkit.getScheduler().runTask(plugin, () -> {
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» " + plugin.getLanguageManager().getMessage(player, "msg.achievement.unlocked")
                                + ": &e" + achievement.getName()));
                player.sendMessage(ChatColor.translateAlternateColorCodes('&',
                        "&6&lBlockly &8» &7" + achievement.getDescription()));
                player.playSound(player.getLocation(), Sound.LEVEL_UP, 1.0f, 0.5f);

                
                
            });
        });
    }

    public void openAchievementsMenu(Player player) {
        openAchievementsMenu(player, 0);
    }

    public void openAchievementsMenu(Player player, int page) {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            Set<Achievement> unlocked = repository.getUnlockedAchievements(player.getUniqueId());

            Bukkit.getScheduler().runTask(plugin, () -> {
                int pageSize = 28;
                Achievement[] allAchievements = Achievement.values();
                int totalPages = (int) Math.ceil((double) allAchievements.length / pageSize);

                if (page < 0 || page >= totalPages) {
                    return; 
                }

                Inventory gui = Bukkit.createInventory(null, 54,
                        plugin.getLanguageManager().getMessage(player, "menu.achievement.title") + (page + 1));

                int[] slots = { 10, 11, 12, 13, 14, 15, 16,
                        19, 20, 21, 22, 23, 24, 25,
                        28, 29, 30, 31, 32, 33, 34,
                        37, 38, 39, 40, 41, 42, 43 }; 

                int startIndex = page * pageSize;
                int endIndex = Math.min(startIndex + pageSize, allAchievements.length);

                int slotIndex = 0;
                for (int i = startIndex; i < endIndex; i++) {
                    if (slotIndex >= slots.length)
                        break;

                    Achievement achievement = allAchievements[i];
                    boolean has = unlocked.contains(achievement);
                    ItemStack icon = new ItemStack(has ? achievement.getIcon() : Material.COAL);
                    ItemMeta meta = icon.getItemMeta();

                    String statusColor = has ? "&a" : "&c";
                    String statusText = has ? plugin.getLanguageManager().getMessage(player, "word.unlocked")
                            : plugin.getLanguageManager().getMessage(player, "word.locked");

                    meta.setDisplayName(
                            ChatColor.translateAlternateColorCodes('&', statusColor + achievement.getName()));

                    List<String> lore = new ArrayList<>();
                    lore.add(ChatColor.GRAY + achievement.getDescription());
                    lore.add("");
                    lore.add(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "word.reward") + ": &e"
                                    + achievement.getReward() + " Coins"));
                    lore.add("");
                    lore.add(ChatColor.translateAlternateColorCodes('&', "Status: " + statusText));

                    meta.setLore(lore);
                    icon.setItemMeta(meta);

                    gui.setItem(slots[slotIndex++], icon);
                }

                
                ItemStack stats = new ItemStack(Material.BOOK_AND_QUILL);
                ItemMeta statsMeta = stats.getItemMeta();
                statsMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "item.achievement.stats.name")));
                List<String> statsLore = new ArrayList<>();
                statsLore.add(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "word.unlocked") + ": "
                        + ChatColor.YELLOW + unlocked.size() + "/"
                        + allAchievements.length);
                int progress = (int) ((double) unlocked.size() / allAchievements.length * 100);
                statsLore.add(ChatColor.GRAY + plugin.getLanguageManager().getMessage(player, "word.progress") + ": "
                        + ChatColor.YELLOW + progress + "%");
                statsMeta.setLore(statsLore);
                stats.setItemMeta(statsMeta);
                gui.setItem(49, stats);

                
                ItemStack back = new ItemStack(Material.BOOK);
                ItemMeta backMeta = back.getItemMeta();
                backMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "item.back.to_profile.name")));
                back.setItemMeta(backMeta);
                gui.setItem(45, back);

                
                ItemStack close = new ItemStack(Material.BARRIER);
                ItemMeta closeMeta = close.getItemMeta();
                closeMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMessage(player, "item.close.name")));
                close.setItemMeta(closeMeta);
                gui.setItem(53, close); 

                
                if (page > 0) {
                    ItemStack previous = new ItemStack(Material.ARROW);
                    ItemMeta prevMeta = previous.getItemMeta();
                    prevMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "item.page.previous.name")));
                    previous.setItemMeta(prevMeta);
                    gui.setItem(48, previous);
                }

                if (page < totalPages - 1) {
                    ItemStack next = new ItemStack(Material.ARROW);
                    ItemMeta nextMeta = next.getItemMeta();
                    nextMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&',
                            plugin.getLanguageManager().getMessage(player, "item.page.next.name")));
                    next.setItemMeta(nextMeta);
                    gui.setItem(50, next);
                }

                player.openInventory(gui);
            });
        });
    }
}
