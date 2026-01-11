package com.blockrealm.lobby.tasks;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class WelcomeTask extends BukkitRunnable {

    private final Player player;
    private final String fullTitle = "BLOCK REALM";
    private int index = 0;
    private int stayTicks = 0;
    private boolean finishedTyping = false;

    public WelcomeTask(Player player) {
        this.player = player;
    }

    @Override
    public void run() {
        if (!player.isOnline()) {
            this.cancel();
            return;
        }

        if (index <= fullTitle.length() && !finishedTyping) {
            String currentTitle = fullTitle.substring(0, index);
            String subtitle = "&7Bem-vindo ao servidor!";

            
            String titleHtml = "&6&l" + currentTitle;
            if (index < fullTitle.length()) {
                titleHtml += "&e_"; 
            }

            if (index == fullTitle.length()) {
                finishedTyping = true;
                titleHtml = "&6&l" + fullTitle; 
            }

            sendTitle(player, titleHtml, subtitle, 0, 10, 0); 
            index++;
        } else {
            
            stayTicks++;
            if (stayTicks > 40) { 
                this.cancel();
                
                
                sendTitle(player, "&6&l" + fullTitle, "&7Bem-vindo ao servidor!", 0, 20, 20);
            }
        }
    }

    private void sendTitle(Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        try {
            Object enumTitle = getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("TITLE").get(null);
            Object chatTitle = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class)
                    .invoke(null, "{\"text\":\"" + ChatColor.translateAlternateColorCodes('&', title) + "\"}");
            Object packetTitle = getNMSClass("PacketPlayOutTitle").getConstructor(enumTitle.getClass(),
                    getNMSClass("IChatBaseComponent"), int.class, int.class, int.class)
                    .newInstance(enumTitle, chatTitle, fadeIn, stay, fadeOut);

            Object enumSubtitle = getNMSClass("PacketPlayOutTitle").getDeclaredClasses()[0].getField("SUBTITLE")
                    .get(null);
            Object chatSubtitle = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0].getMethod("a", String.class)
                    .invoke(null, "{\"text\":\"" + ChatColor.translateAlternateColorCodes('&', subtitle) + "\"}");
            Object packetSubtitle = getNMSClass("PacketPlayOutTitle").getConstructor(enumSubtitle.getClass(),
                    getNMSClass("IChatBaseComponent"), int.class, int.class, int.class)
                    .newInstance(enumSubtitle, chatSubtitle, fadeIn, stay, fadeOut);

            sendPacket(player, packetTitle);
            sendPacket(player, packetSubtitle);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendPacket(Player player, Object packet) {
        try {
            Object handle = player.getClass().getMethod("getHandle").invoke(player);
            Object playerConnection = handle.getClass().getField("playerConnection").get(handle);
            playerConnection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(playerConnection, packet);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Class<?> getNMSClass(String name) {
        String version = org.bukkit.Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        try {
            return Class.forName("net.minecraft.server." + version + "." + name);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
