package com.blockrealm.lobby.listeners;

import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.utilities.database.PlayerData;
import com.blockrealm.utilities.utils.Group;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    private final LobbyPlugin plugin = LobbyPlugin.getPlugin(LobbyPlugin.class);

    @EventHandler
    public void onChat(AsyncPlayerChatEvent event) {
        event.setCancelled(true);
        Player player = event.getPlayer();
        String message = event.getMessage();

        
        
        
        
        
        PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
        Group group = (data != null) ? data.getGroup() : Group.MEMBRO;

        
        TextComponent tagComponent = new TextComponent(group.getFormattedTag());
        if (group != Group.MEMBRO) {
            tagComponent.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                    new ComponentBuilder(group.getColor() + group.getName()).create()));
            tagComponent.addExtra(" "); 
        }

        
        TextComponent nameComponent = new TextComponent(group.getColor() + player.getName());

        
        TextComponent separator = new TextComponent(ChatColor.DARK_GRAY + " » ");

        
        TextComponent msgComponent;
        if (player.hasPermission("lobby.admin") || group == Group.CEO || group == Group.ADMIN) {
            msgComponent = new TextComponent(ChatColor.WHITE + ChatColor.translateAlternateColorCodes('&', message));
        } else {
            msgComponent = new TextComponent(ChatColor.GRAY + message);
        }

        
        TextComponent finalMessage = new TextComponent("");

        
        if (data != null && data.getCurrentMedal() != null) {
            String icon = plugin.getHotbarManager().getMedalIcon(player, data.getCurrentMedal());
            if (icon != null && !icon.isEmpty()) {
                TextComponent medalComponent = new TextComponent(ChatColor.WHITE + "〔 " + icon + " 〕");
                medalComponent.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT,
                        new ComponentBuilder(ChatColor.GOLD + "Medalha").create()));
                finalMessage.addExtra(medalComponent);
                finalMessage.addExtra(" ");
            }
        }

        if (group != Group.MEMBRO) {
            finalMessage.addExtra(tagComponent);
        }

        finalMessage.addExtra(nameComponent);
        finalMessage.addExtra(separator);
        finalMessage.addExtra(msgComponent);

        
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.spigot().sendMessage(finalMessage);
        }
    }
}
