package com.blockrealm.lobby.listeners;

import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerInteractListener implements Listener {

    private final com.blockrealm.lobby.LobbyPlugin plugin;

    public PlayerInteractListener(com.blockrealm.lobby.LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    
    

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        ItemStack item = event.getItem();
        org.bukkit.event.block.Action action = event.getAction();

        if (item == null || item.getType() == Material.AIR) {
            return;
        }

        
        if (action == org.bukkit.event.block.Action.RIGHT_CLICK_AIR
                || action == org.bukkit.event.block.Action.RIGHT_CLICK_BLOCK) {

            
            if (item.getType() == Material.COMPASS) {
                plugin.getHotbarManager().openServerSelector(event.getPlayer());
                event.setCancelled(true);
            }
            
            else if (item.getType() == Material.CHEST) {
                plugin.getHotbarManager().openCosmetics(event.getPlayer());
                event.setCancelled(true);
            }
            
            else if (item.getType() == Material.EYE_OF_ENDER) {
                if (item.hasItemMeta() && item.getItemMeta().hasDisplayName() &&
                        item.getItemMeta().getDisplayName().contains("Blockly")) {
                    plugin.getHotbarManager().handleBlockly(event.getPlayer());
                    event.setCancelled(true);
                }
            }
            
            else if (item.getType() == Material.INK_SACK) {
                
                if (event.getPlayer().getInventory().getHeldItemSlot() == 8) {
                    plugin.getHotbarManager().toggleVisibility(event.getPlayer(), item);
                    event.setCancelled(true);
                }
            }
            
            else if (item.getType() == Material.SKULL_ITEM) {
                
                if (event.getPlayer().getInventory().getHeldItemSlot() == 1) {
                    plugin.getHotbarManager().openProfile(event.getPlayer());
                    event.setCancelled(true);
                }
            }
        }
    }
}
