package com.blockrealm.lobby.managers;

import org.bukkit.Location;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

import org.bukkit.scheduler.BukkitRunnable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MiniatureManager {

    private final JavaPlugin plugin;
    private final Map<UUID, ArmorStand> activeMiniatures = new HashMap<>();
    private final Map<UUID, Double> rotationAngles = new HashMap<>();

    public MiniatureManager(JavaPlugin plugin) {
        this.plugin = plugin;
        startUpdateTask();
    }

    public void onDisable() {
        for (ArmorStand as : activeMiniatures.values()) {
            if (as != null && as.isValid()) {
                as.remove();
            }
        }
        activeMiniatures.clear();
        rotationAngles.clear();
    }

    public void removeMiniature(Player player) {
        if (activeMiniatures.containsKey(player.getUniqueId())) {
            ArmorStand as = activeMiniatures.remove(player.getUniqueId());
            if (as != null && as.isValid()) {
                as.remove();
            }
            rotationAngles.remove(player.getUniqueId());
        }
    }

    public void spawnMiniature(Player player, String textureUrl) {
        removeMiniature(player); 

        Location loc = player.getLocation();
        ArmorStand as = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);

        as.setVisible(false);
        as.setGravity(false);
        as.setSmall(true);
        as.setBasePlate(false);
        as.setArms(false);

        
        
        ItemStack skull = HotbarManager.createSkull(textureUrl, "Miniature");
        as.setHelmet(skull);

        activeMiniatures.put(player.getUniqueId(), as);
        rotationAngles.put(player.getUniqueId(), 0.0);
    }

    private void startUpdateTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Map.Entry<UUID, ArmorStand> entry : activeMiniatures.entrySet()) {
                    Player player = plugin.getServer().getPlayer(entry.getKey());
                    ArmorStand as = entry.getValue();

                    if (player == null || !player.isOnline() || !as.isValid()) {
                        
                        if (as.isValid())
                            as.remove();
                        continue;
                    }

                    
                    double angle = rotationAngles.getOrDefault(player.getUniqueId(), 0.0);
                    angle += 0.1; 
                    if (angle > Math.PI * 2)
                        angle = 0;
                    rotationAngles.put(player.getUniqueId(), angle);

                    double radius = 1.0;
                    double x = Math.cos(angle) * radius;
                    double z = Math.sin(angle) * radius;

                    Location targetLoc = player.getLocation().clone().add(x, 1.5, z);

                    
                    
                    
                    targetLoc.setYaw((float) (angle * 180 / Math.PI));

                    as.teleport(targetLoc);
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }
}
