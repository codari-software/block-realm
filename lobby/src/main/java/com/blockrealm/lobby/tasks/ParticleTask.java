package com.blockrealm.lobby.tasks;

import org.bukkit.Bukkit;
import org.bukkit.Effect;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import com.blockrealm.lobby.LobbyPlugin;
import com.blockrealm.utilities.database.PlayerData;

public class ParticleTask extends BukkitRunnable {

    private double angel = 0;
    private final LobbyPlugin plugin;

    public ParticleTask(LobbyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        angel += 0.2; 

        for (Player player : Bukkit.getOnlinePlayers()) {
            PlayerData data = plugin.getPlayerRepository().getPlayer(player.getUniqueId());
            if (data == null || data.getCurrentParticle() == null)
                continue;

            String particleKey = data.getCurrentParticle();
            handleParticle(player, particleKey);
        }
    }

    private void handleParticle(Player player, String particleKey) {
        
        if (particleKey.contains("note"))
            playEffect(player, Effect.NOTE, 0, 1.0f);
        else if (particleKey.contains("heart"))
            playEffect(player, Effect.HEART, 0, 1.0f);
        else if (particleKey.contains("slime"))
            playEffect(player, Effect.SLIME, 0, 1.0f);
        else if (particleKey.contains("crit"))
            playEffect(player, Effect.CRIT, 0, 0.5f);
        else if (particleKey.contains("smoke"))
            playEffect(player, Effect.SMOKE, 4, 0.1f);
        else if (particleKey.contains("splash"))
            playEffect(player, Effect.SPLASH, 0, 1.0f);
        else if (particleKey.contains("sparks"))
            playEffect(player, Effect.FIREWORKS_SPARK, 0, 0.1f);
        else if (particleKey.contains("snow"))
            playEffect(player, Effect.SNOW_SHOVEL, 0, 0.1f);
        else if (particleKey.contains("lava"))
            playEffect(player, Effect.LAVADRIP, 0, 0.1f);
        else if (particleKey.contains("glyph"))
            playEffect(player, Effect.WITCH_MAGIC, 0, 0.5f);

        
        else if (particleKey.contains("flame"))
            playEffect(player, Effect.FLAME, 0, 0.05f);
        else if (particleKey.contains("cloud"))
            playEffect(player, Effect.CLOUD, 0, 0.1f);
        else if (particleKey.contains("ink"))
            playEffect(player, Effect.VILLAGER_THUNDERCLOUD, 0, 0.1f);
        else if (particleKey.contains("shadow"))
            playEffect(player, Effect.LARGE_SMOKE, 0, 0.1f); 
        else if (particleKey.contains("happy"))
            playEffect(player, Effect.HAPPY_VILLAGER, 0, 1.0f);
        else if (particleKey.contains("souls"))
            playEffect(player, Effect.TILE_DUST, 88, 1.0f); 
        else if (particleKey.contains("magma"))
            playEffect(player, Effect.LAVADRIP, 0, 1.0f);
        else if (particleKey.contains("sand"))
            playEffect(player, Effect.TILE_DUST, 12, 1.0f); 
        else if (particleKey.contains("redstone"))
            playEffect(player, Effect.COLOURED_DUST, 0, 1.0f);
        else if (particleKey.contains("swamp"))
            playEffect(player, Effect.SLIME, 0, 1.0f);

        
        else if (particleKey.contains("enchant"))
            playEffect(player, Effect.FLYING_GLYPH, 0, 0.5f);
        else if (particleKey.contains("portal"))
            playEffect(player, Effect.PORTAL, 0, 1.0f);
        else if (particleKey.contains("endrod"))
            playEffect(player, Effect.INSTANT_SPELL, 0, 0.1f); 
        else if (particleKey.contains("spell"))
            playEffect(player, Effect.SPELL, 0, 0.1f);
        else if (particleKey.contains("witch"))
            playEffect(player, Effect.WITCH_MAGIC, 0, 0.1f);
        else if (particleKey.contains("magic"))
            playEffect(player, Effect.MAGIC_CRIT, 0, 0.5f);
        else if (particleKey.contains("dragonbreath"))
            playEffect(player, Effect.PORTAL, 0, 0.5f); 
        else if (particleKey.contains("totem"))
            playEffect(player, Effect.INSTANT_SPELL, 0, 1.0f); 
        else if (particleKey.contains("damage"))
            playEffect(player, Effect.MAGIC_CRIT, 0, 0.5f); 
        else if (particleKey.contains("light"))
            playEffect(player, Effect.LAVA_POP, 0, 1.0f); 

        
        else if (particleKey.contains("halo"))
            drawHalo(player, Effect.HAPPY_VILLAGER);
        else if (particleKey.contains("helix"))
            drawHelix(player, Effect.FLAME);
        else if (particleKey.contains("ring"))
            drawHalo(player, Effect.WITCH_MAGIC);
        else if (particleKey.contains("star"))
            drawHalo(player, Effect.FIREWORKS_SPARK);
        else if (particleKey.contains("sphere"))
            drawRing(player, Effect.FLAME); 
        else if (particleKey.contains("aurora"))
            drawHalo(player, Effect.CRIT);
        else if (particleKey.contains("tornado"))
            drawHelix(player, Effect.CLOUD);
        else if (particleKey.contains("vortex"))
            drawHelix(player, Effect.PORTAL);
        else if (particleKey.contains("rain"))
            playEffect(player, Effect.WATERDRIP, 0, 1.0f);
        else if (particleKey.contains("wings"))
            drawWings(player, Effect.FLAME);
        else if (particleKey.contains("eye"))
            playEffect(player, Effect.ENDER_SIGNAL, 0, 0.1f);
        else if (particleKey.contains("mob"))
            playEffect(player, Effect.MOBSPAWNER_FLAMES, 0, 0.1f);
        else if (particleKey.contains("heavy"))
            playEffect(player, Effect.SMOKE, 4, 0.1f);
    }

    private void playEffect(Player player, Effect effect, int data, float speed) {
        Location loc = player.getLocation().add(0, 1, 0);
        loc.add((Math.random() - 0.5) * 1.5, (Math.random() - 0.5) * 1.5, (Math.random() - 0.5) * 1.5);
        player.getWorld().playEffect(loc, effect, data);
    }

    private void drawHalo(Player player, Effect effect) {
        Location loc = player.getLocation().add(0, 2.2, 0);
        double radius = 0.5;
        double x = radius * Math.cos(angel);
        double z = radius * Math.sin(angel);
        loc.add(x, 0, z);
        player.getWorld().playEffect(loc, effect, 0);

        loc = player.getLocation().add(0, 2.2, 0);
        x = radius * Math.cos(angel + Math.PI);
        z = radius * Math.sin(angel + Math.PI);
        loc.add(x, 0, z);
        player.getWorld().playEffect(loc, effect, 0);
    }

    private void drawHelix(Player player, Effect effect) {
        Location loc = player.getLocation();
        double radius = 1.0;
        double y = (angel % 20) * 0.1;
        double x = radius * Math.cos(angel);
        double z = radius * Math.sin(angel);
        loc.add(x, y, z);
        player.getWorld().playEffect(loc, effect, 0);
    }

    private void drawRing(Player player, Effect effect) {
        Location center = player.getLocation().add(0, 1, 0);
        double radius = 1.2;
        int points = 16;
        for (int i = 0; i < points; i++) {
            double angle = ((double) i / points) * Math.PI * 2 + angel;
            double x = radius * Math.cos(angle);
            double z = radius * Math.sin(angle);
            Location loc = center.clone().add(x, 0, z);
            player.getWorld().playEffect(loc, effect, 0);
        }
    }

    private static final double[][] WING_POINTS = {
            { 0.3, 1.7 }, { 0.5, 1.8 }, { 0.7, 1.9 }, { 0.9, 2.0 }, { 1.1, 2.1 }, 
            { 0.3, 1.5 }, { 0.5, 1.6 }, { 0.7, 1.7 }, { 0.9, 1.8 },
            { 0.3, 1.3 }, { 0.5, 1.4 }, { 0.7, 1.5 },
            { 0.2, 1.1 }, { 0.4, 1.2 }, { 0.6, 1.3 },
            { 0.2, 0.9 }, { 0.4, 1.0 } 
    };

    private void drawWings(Player player, Effect effect) {
        Location location = player.getLocation();
        double yaw = Math.toRadians(location.getYaw());

        
        
        double dx = -Math.sin(yaw);
        double dz = Math.cos(yaw);
        org.bukkit.util.Vector direction = new org.bukkit.util.Vector(dx, 0, dz);

        
        org.bukkit.util.Vector right = new org.bukkit.util.Vector(-dz, 0, dx);

        
        Location anchor = location.clone().add(0, 0, 0).subtract(direction.clone().multiply(0.2));

        for (double[] point : WING_POINTS) {
            double lateral = point[0];
            double height = point[1];

            
            Location rLoc = anchor.clone().add(right.clone().multiply(lateral));
            rLoc.setY(location.getY() + height);
            player.getWorld().playEffect(rLoc, effect, 0);

            
            Location lLoc = anchor.clone().add(right.clone().multiply(-lateral));
            lLoc.setY(location.getY() + height);
            player.getWorld().playEffect(lLoc, effect, 0);
        }
    }
}
