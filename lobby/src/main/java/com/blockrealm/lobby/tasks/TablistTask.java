package com.blockrealm.lobby.tasks;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.lang.reflect.Field;

public class TablistTask extends BukkitRunnable {

    private int headerIndex = 0;
    private int footerIndex = 0;

    private final String[] headerFrames = {
            "&6&lBLOCK &b&lREALM",
            "&e&lBLOCK &b&lREALM",
            "&b&lBLOCK &b&lREALM",
            "&6&lBLOCK &3&lREALM",
            "&6&lBLOCK &b&lREALM"
    };

    private final String[] footerFrames;

    public TablistTask(LobbyPlugin plugin) {
        String site = plugin.getConfig().getString("links.site");
        String loja = plugin.getConfig().getString("links.loja");
        String discord = plugin.getConfig().getString("links.discord");

        footerFrames = new String[] {
                "&r\n&f Site: &b" + site + "\n&f Loja: &b" + loja + "\n&f Discord: &b" + discord + "\n&r",
                "&r\n&f Site: &a&n" + site + "&r\n&f Loja: &b" + loja + "\n&f Discord: &b" + discord + "\n&r",
                "&r\n&f Site: &b" + site + "\n&f Loja: &a&n" + loja + "&r\n&f Discord: &b" + discord + "\n&r",
                "&r\n&f Site: &b" + site + "\n&f Loja: &b" + loja + "\n&f Discord: &a&n" + discord + "&r\n&r"
        };
    }

    @Override
    public void run() {
        if (headerIndex >= headerFrames.length)
            headerIndex = 0;
        if (footerIndex >= footerFrames.length)
            footerIndex = 0;

        String header = ChatColor.translateAlternateColorCodes('&', "\n" + headerFrames[headerIndex] + "\n");
        String footer = ChatColor.translateAlternateColorCodes('&', footerFrames[footerIndex]);

        for (Player player : Bukkit.getOnlinePlayers()) {
            sendTablist(player, header, footer);
        }

        headerIndex++;
        footerIndex++;
    }

    private void sendTablist(Player player, String header, String footer) {
        try {
            Object headerComponent = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0]
                    .getMethod("a", String.class)
                    .invoke(null, "{\"text\":\"" + header + "\"}");
            Object footerComponent = getNMSClass("IChatBaseComponent").getDeclaredClasses()[0]
                    .getMethod("a", String.class)
                    .invoke(null, "{\"text\":\"" + footer + "\"}");

            Object packet = getNMSClass("PacketPlayOutPlayerListHeaderFooter").newInstance();

            Field a = packet.getClass().getDeclaredField("a");
            a.setAccessible(true);
            a.set(packet, headerComponent);

            Field b = packet.getClass().getDeclaredField("b");
            b.setAccessible(true);
            b.set(packet, footerComponent);

            sendPacket(player, packet);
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
        String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        try {
            return Class.forName("net.minecraft.server." + version + "." + name);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}
