package com.blockrealm.lobby.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

import java.util.Arrays;
import java.util.List;

public class PreventionListener implements Listener {

    private final List<String> blockedCommands = Arrays.asList(
            "/pl", "/plugins", "/ver", "/version", "/help", "/?", "/about", "/bukkit:pl", "/bukkit:plugins",
            "/bukkit:ver", "/bukkit:version", "/bukkit:help", "/bukkit:?", "/canhazbukkit");

    @EventHandler
    public void onCommandPreprocess(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();

        String message = event.getMessage().toLowerCase().split(" ")[0]; 

        if (blockedCommands.contains(message) || org.bukkit.Bukkit.getHelpMap().getHelpTopic(message) == null) {
            event.setCancelled(true);
            String msg = com.blockrealm.lobby.LobbyPlugin.getInstance().getLanguageManager()
                    .getMessage(player, "msg.command.unknown");
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
            player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_NO, 1.0f, 1.0f);
            player.addPotionEffect(
                    new org.bukkit.potion.PotionEffect(org.bukkit.potion.PotionEffectType.BLINDNESS, 40, 1));
        }
    }

    @EventHandler
    public void onWeatherChange(org.bukkit.event.weather.WeatherChangeEvent event) {
        if (event.toWeatherState()) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onBlockForm(org.bukkit.event.block.BlockFormEvent event) {
        if (event.getNewState().getType() == org.bukkit.Material.SNOW
                || event.getNewState().getType() == org.bukkit.Material.ICE) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onEntityDamage(org.bukkit.event.entity.EntityDamageEvent event) {
        if (event.getEntity().hasMetadata("lobby_pet")) {
            event.setCancelled(true);
        }
    }
}
