package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MorphManager {

    private final LobbyPlugin plugin;
    private final Map<UUID, Entity> activeMorphs = new HashMap<>();
    private final Map<UUID, Boolean> flightState = new HashMap<>();

    public MorphManager(LobbyPlugin plugin) {
        this.plugin = plugin;
        startMorphTask();
    }

    public void morphPlayer(Player player, EntityType type) {
        
        unmorphPlayer(player);
        plugin.getPetManager().removePet(player); 

        
        Location loc = player.getLocation();
        Entity morph = player.getWorld().spawnEntity(loc, type);

        
        if (morph instanceof LivingEntity) {
            ((LivingEntity) morph).setRemoveWhenFarAway(false);
            ((LivingEntity) morph).setCanPickupItems(false);
            
            
            
            ((LivingEntity) morph)
                    .addPotionEffect(new PotionEffect(PotionEffectType.SLOW, Integer.MAX_VALUE, 255, false, false));
        }

        morph.setMetadata("lobby_morph", new FixedMetadataValue(plugin, player.getUniqueId().toString()));
        morph.setCustomNameVisible(true);
        morph.setCustomName(player.getDisplayName()); 

        activeMorphs.put(player.getUniqueId(), morph);

        
        flightState.put(player.getUniqueId(), player.getAllowFlight());

        
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, Integer.MAX_VALUE, 1, false, false));
        player.setGameMode(org.bukkit.GameMode.SPECTATOR);

        String typeName = type.name().toLowerCase().replace("_", " ");
        if (typeName.length() > 0) {
            typeName = typeName.substring(0, 1).toUpperCase() + typeName.substring(1);
        }

        player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&',
                plugin.getLanguageManager().getMsg(player, "msg.morph.enabled").replace("%type%", typeName)));
    }

    public void unmorphPlayer(Player player) {
        if (activeMorphs.containsKey(player.getUniqueId())) {
            Entity morph = activeMorphs.get(player.getUniqueId());
            if (morph != null && morph.isValid()) {
                morph.remove();
            }
            activeMorphs.remove(player.getUniqueId());

            
            player.removePotionEffect(PotionEffectType.INVISIBILITY);
            player.setGameMode(org.bukkit.GameMode.ADVENTURE);

            
            if (flightState.containsKey(player.getUniqueId())) {
                player.setAllowFlight(flightState.get(player.getUniqueId()));
                flightState.remove(player.getUniqueId());
            }

            player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&',
                    plugin.getLanguageManager().getMsg(player, "msg.morph.disabled")));
        }
    }

    public boolean isMorphed(Player player) {
        return activeMorphs.containsKey(player.getUniqueId());
    }

    private void startMorphTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Map.Entry<UUID, Entity> entry : activeMorphs.entrySet()) {
                    Player player = Bukkit.getPlayer(entry.getKey());
                    Entity morph = entry.getValue();

                    if (player == null || !player.isOnline()) {
                        if (morph != null)
                            morph.remove();
                        
                        
                        continue;
                    }

                    if (morph == null || !morph.isValid()) {
                        
                        continue;
                    }

                    
                    Location target = player.getLocation();
                    
                    
                    

                    morph.teleport(target);

                    
                }
            }
        }.runTaskTimer(plugin, 1L, 1L);
    }

    public void cleanup() {
        for (Entity e : activeMorphs.values()) {
            if (e != null)
                e.remove();
        }
        activeMorphs.clear();
    }
}
