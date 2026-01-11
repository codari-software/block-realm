package com.blockrealm.lobby.listeners;

import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.LeavesDecayEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

public class ProtectionListener implements Listener {

    private boolean canBuild(Player player) {
        return player.isOp() && player.getGameMode() == GameMode.CREATIVE;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (!canBuild(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        if (!canBuild(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player || event.getEntity().hasMetadata("cosmetic_mount")
                || event.getEntity().hasMetadata("lobby_pet") || event.getEntity().hasMetadata("lobby_morph")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onFoodChange(FoodLevelChangeEvent event) {
        event.setCancelled(true);
        event.setFoodLevel(20);
    }

    @EventHandler
    public void onWeatherChange(WeatherChangeEvent event) {
        if (event.toWeatherState()) { 
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onDrop(PlayerDropItemEvent event) {
        if (!canBuild(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onPickup(PlayerPickupItemEvent event) {
        if (!canBuild(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onCreatureSpawn(CreatureSpawnEvent event) {
        if (event.getSpawnReason() == CreatureSpawnEvent.SpawnReason.CUSTOM) {
            return;
        }
        if (com.blockrealm.lobby.LobbyPlugin.getInstance().getHotbarManager().isSpawningMount) {
            return;
        }
        if (event.getEntity() instanceof org.bukkit.entity.Monster
                || event.getEntity() instanceof org.bukkit.entity.Slime) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onLeavesDecay(LeavesDecayEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onEntityExplode(EntityExplodeEvent event) {
        event.setCancelled(true);
    }

    @EventHandler
    public void onArmorStandManipulate(org.bukkit.event.player.PlayerArmorStandManipulateEvent event) {
        if (!canBuild(event.getPlayer())) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onVehicleExit(org.bukkit.event.vehicle.VehicleExitEvent event) {
        if (event.getVehicle().hasMetadata("cosmetic_mount")) {
            event.getVehicle().remove();
        }
    }

    @EventHandler
    public void onSneak(org.bukkit.event.player.PlayerToggleSneakEvent event) {
        if (event.isSneaking()) {
            com.blockrealm.lobby.managers.HotbarManager hm = com.blockrealm.lobby.LobbyPlugin.getInstance()
                    .getHotbarManager();
            hm.removeMount(event.getPlayer());

            
            com.blockrealm.lobby.managers.MorphManager mm = com.blockrealm.lobby.LobbyPlugin.getInstance()
                    .getMorphManager();
            if (mm.isMorphed(event.getPlayer())) {
                hm.unequipCosmetic(event.getPlayer(), "morphs");
            }
        }
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        com.blockrealm.lobby.managers.HotbarManager hm = com.blockrealm.lobby.LobbyPlugin.getInstance()
                .getHotbarManager();
        hm.removeMount(event.getPlayer());
    }

    @EventHandler
    public void onTeleport(org.bukkit.event.player.PlayerTeleportEvent event) {
        com.blockrealm.lobby.managers.HotbarManager hm = com.blockrealm.lobby.LobbyPlugin.getInstance()
                .getHotbarManager();
        hm.removeMount(event.getPlayer());
    }

    @EventHandler
    public void onEntityTeleport(org.bukkit.event.entity.EntityTeleportEvent event) {
        if (event.getEntity().hasMetadata("cosmetic_mount") || event.getEntity().hasMetadata("lobby_pet")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onEntityTarget(org.bukkit.event.entity.EntityTargetEvent event) {
        if (event.getEntity().hasMetadata("cosmetic_mount") || event.getEntity().hasMetadata("lobby_pet")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onEntityChangeBlock(org.bukkit.event.entity.EntityChangeBlockEvent event) {
        if (event.getEntity().hasMetadata("cosmetic_mount") || event.getEntity().hasMetadata("lobby_pet")) {
            event.setCancelled(true);
        }
    }
}
