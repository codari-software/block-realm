package com.blockrealm.lobby.utils;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class AnvilGUI implements Listener {

    private final Map<Player, BiConsumer<Player, String>> openMenus = new HashMap<>();

    public AnvilGUI(LobbyPlugin plugin) {
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public void open(Player player, String defaultText, BiConsumer<Player, String> callback) {
        try {
            
            Object nmsPlayer = getNmsPlayer(player);
            
            Class<?> containerAnvilClass = getNMSClass("ContainerAnvil");
            Class<?> playerInventoryClass = getNMSClass("PlayerInventory");
            Class<?> worldClass = getNMSClass("World");
            Class<?> blockPositionClass = getNMSClass("BlockPosition");
            Class<?> entityPlayerClass = getNMSClass("EntityHuman");

            
            
            
            Object inventory = getNmsInventory(player);
            Object world = getNmsWorld(player);
            Object blockPosition = blockPositionClass.getConstructor(int.class, int.class, int.class).newInstance(0, 0,
                    0);

            Constructor<?> containerConstructor = containerAnvilClass.getConstructor(playerInventoryClass, worldClass,
                    blockPositionClass, entityPlayerClass);
            Object containerAnvil = containerConstructor.newInstance(inventory, world, blockPosition, nmsPlayer);

            
            Field checkReachableField = getNMSClass("Container").getDeclaredField("checkReachable");
            checkReachableField.setAccessible(true);
            checkReachableField.set(containerAnvil, false);

            
            Method nextContainerCounter = nmsPlayer.getClass().getMethod("nextContainerCounter");
            int containerId = (int) nextContainerCounter.invoke(nmsPlayer);

            
            
            
            Class<?> packetClass = getNMSClass("PacketPlayOutOpenWindow");
            Class<?> chatComponentClass = getNMSClass("IChatBaseComponent");
            Class<?> chatMessageClass = getNMSClass("ChatMessage"); 

            Object chatMessage = chatMessageClass.getConstructor(String.class, Object[].class).newInstance("Repairing",
                    new Object[] {});

            Object packet = packetClass.getConstructor(int.class, String.class, chatComponentClass, int.class)
                    .newInstance(containerId, "minecraft:anvil", chatMessage, 0);

            sendPacket(player, packet);

            
            Field activeContainerField = nmsPlayer.getClass().getField("activeContainer");
            activeContainerField.set(nmsPlayer, containerAnvil);

            
            Field windowIdField = containerAnvil.getClass().getField("windowId");
            windowIdField.set(containerAnvil, containerId);

            Inventory bukkitView = ((org.bukkit.inventory.InventoryView) containerAnvil.getClass()
                    .getMethod("getBukkitView").invoke(containerAnvil)).getTopInventory();

            ItemStack item = new ItemStack(Material.NAME_TAG);
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(defaultText);
            item.setItemMeta(meta);

            bukkitView.setItem(0, item);

            openMenus.put(player, callback);

        } catch (Exception e) {
            e.printStackTrace();
            player.sendMessage("§cErro ao abrir o menu de Anvil.");
        }
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player))
            return;
        Player player = (Player) event.getWhoClicked();

        if (openMenus.containsKey(player)) {
            
            
            

            
            event.setCancelled(true);

            
            if (event.getRawSlot() == 2) { 
                ItemStack item = event.getCurrentItem();
                if (item != null && item.getType() != Material.AIR) {
                    String text = "";
                    if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                        text = item.getItemMeta().getDisplayName();
                    }

                    BiConsumer<Player, String> cb = openMenus.remove(player);

                    
                    event.getInventory().clear();

                    player.closeInventory();
                    if (cb != null) {
                        cb.accept(player, text);
                    }
                }
            }
        }
    }

    @EventHandler
    public void onInventoryDrag(org.bukkit.event.inventory.InventoryDragEvent event) {
        if (event.getWhoClicked() instanceof Player && openMenus.containsKey((Player) event.getWhoClicked())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        if (event.getPlayer() instanceof Player) {
            Player player = (Player) event.getPlayer();
            if (openMenus.containsKey(player)) {
                event.getInventory().clear();
                openMenus.remove(player);
            }
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        openMenus.remove(event.getPlayer());
    }

    

    private void sendPacket(Player player, Object packet) throws Exception {
        Object handle = getNmsPlayer(player);
        Object connection = handle.getClass().getField("playerConnection").get(handle);
        connection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(connection, packet);
    }

    private Object getNmsPlayer(Player player) throws Exception {
        return player.getClass().getMethod("getHandle").invoke(player);
    }

    private Object getNmsInventory(Player player) throws Exception {
        Object nmsPlayer = getNmsPlayer(player);
        return nmsPlayer.getClass().getField("inventory").get(nmsPlayer);
    }

    private Object getNmsWorld(Player player) throws Exception {
        Object nmsPlayer = getNmsPlayer(player);
        return nmsPlayer.getClass().getMethod("getWorld").invoke(nmsPlayer);
    }

    private Class<?> getNMSClass(String name) throws ClassNotFoundException {
        String version = Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        return Class.forName("net.minecraft.server." + version + "." + name);
    }
}
