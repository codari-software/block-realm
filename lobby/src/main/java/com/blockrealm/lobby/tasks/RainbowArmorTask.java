package com.blockrealm.lobby.tasks;

import com.blockrealm.utilities.database.PlayerData;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.scheduler.BukkitRunnable;

public class RainbowArmorTask extends BukkitRunnable {

    private final com.blockrealm.lobby.LobbyPlugin plugin;
    private float hue = 0.0f;

    public RainbowArmorTask(com.blockrealm.lobby.LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        
        hue += 0.05f;
        if (hue > 1.0f) {
            hue = 0.0f;
        }

        
        
        
        java.awt.Color awtColor = java.awt.Color.getHSBColor(hue, 1.0f, 1.0f);
        Color color = Color.fromRGB(awtColor.getRed(), awtColor.getGreen(), awtColor.getBlue());

        for (Player player : Bukkit.getOnlinePlayers()) {
            
            com.blockrealm.utilities.database.PlayerData data = plugin.getPlayerRepository()
                    .getPlayer(player.getUniqueId());
            if (data != null && "RAINBOW".equals(data.getCurrentClothes())) {
                updateArmorColor(player, color);
            }

            
            updateMenuColor(player, color);
        }
    }

    private void updateArmorColor(Player player, Color color) {
        ItemStack[] armor = player.getInventory().getArmorContents();
        boolean changed = false;

        for (int i = 0; i < armor.length; i++) {
            ItemStack item = armor[i];
            if (item != null && (item.getType() == Material.LEATHER_CHESTPLATE ||
                    item.getType() == Material.LEATHER_LEGGINGS ||
                    item.getType() == Material.LEATHER_BOOTS)) {
                LeatherArmorMeta meta = (LeatherArmorMeta) item.getItemMeta();
                meta.setColor(color);
                item.setItemMeta(meta);
                changed = true;
            }
        }

        if (changed) {
            player.getInventory().setArmorContents(armor);
        }
    }

    private void updateMenuColor(Player player, Color color) {
        org.bukkit.inventory.Inventory top = player.getOpenInventory().getTopInventory();
        if (top == null || top.getSize() != 54)
            return; 

        for (ItemStack item : top.getContents()) {
            if (item != null && item.getType() == Material.LEATHER_CHESTPLATE) {
                if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                    String name = org.bukkit.ChatColor.stripColor(item.getItemMeta().getDisplayName());
                    if (name.contains("Rainbow") || name.contains("Cromática")) {
                        LeatherArmorMeta meta = (LeatherArmorMeta) item.getItemMeta();
                        meta.setColor(color);
                        item.setItemMeta(meta);
                    }
                }
            }
        }
    }
}
