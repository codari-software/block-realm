package com.blockrealm.lobby.listeners;

import org.bukkit.Material;
import org.bukkit.entity.Firework;
import org.bukkit.entity.Player;
import org.bukkit.entity.Snowball;
import org.bukkit.entity.TNTPrimed;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.util.Vector;
import org.bukkit.FireworkEffect;
import org.bukkit.Location;
import org.bukkit.inventory.meta.FireworkMeta;

import com.blockrealm.lobby.LobbyPlugin;

public class GadgetListener implements Listener {

    private final LobbyPlugin plugin;

    private static class TrampolineBlock {
        final long startTime;
        final Material originalType;
        final byte originalData;

        TrampolineBlock(long startTime, Material originalType, byte originalData) {
            this.startTime = startTime;
            this.originalType = originalType;
            this.originalData = originalData;
        }
    }

    private final java.util.Map<Location, TrampolineBlock> activeTrampolineBlocks = new java.util.HashMap<>();
    private final java.util.Map<java.util.UUID, java.util.Map<String, Long>> cooldowns = new java.util.HashMap<>();

    

    public GadgetListener(LobbyPlugin plugin) {
        this.plugin = plugin;
        
        plugin.getServer().getScheduler().runTaskTimer(plugin, this::cleanupTrampolines, 20L, 20L);
    }

    private void cleanupTrampolines() {
        long now = System.currentTimeMillis();

        
        java.util.Iterator<java.util.Map.Entry<Location, TrampolineBlock>> it = activeTrampolineBlocks.entrySet()
                .iterator();
        while (it.hasNext()) {
            java.util.Map.Entry<Location, TrampolineBlock> entry = it.next();
            if (now - entry.getValue().startTime > 10000) { 
                
                org.bukkit.block.Block block = entry.getKey().getBlock();
                block.setType(entry.getValue().originalType);
                block.setData(entry.getValue().originalData);
                it.remove();
            }
        }
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        
        cooldowns.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onArmorStandManipulate(org.bukkit.event.player.PlayerArmorStandManipulateEvent event) {
        if (event.getRightClicked().hasMetadata("gadget_stand")) {
            event.setCancelled(true);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        Action action = event.getAction();

        if (item == null || item.getType() == Material.AIR)
            return;

        
        if (player.getInventory().getHeldItemSlot() != 6) {
            return;
        }

        String gadgetId = getGadgetId(item, player);

        
        if (item.getType() != Material.FISHING_ROD) {
            if (cooldowns.containsKey(player.getUniqueId())
                    && cooldowns.get(player.getUniqueId()).containsKey(gadgetId)) {
                long remaining = cooldowns.get(player.getUniqueId()).get(gadgetId) - System.currentTimeMillis();
                if (remaining > 0) {
                    event.setCancelled(true);
                    
                    long seconds = (remaining / 1000) + 1;
                    String msg = plugin.getLanguageManager().getMsg(player, "msg.gadget.cooldown").replace("%time%",
                            String.valueOf(seconds));
                    player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', msg));
                    return;
                }
            }

            
            cooldowns.computeIfAbsent(player.getUniqueId(), k -> new java.util.HashMap<>()).put(gadgetId,
                    System.currentTimeMillis() + 60000);
        }

        if (action == Action.RIGHT_CLICK_BLOCK || action == Action.RIGHT_CLICK_AIR) {
            Material type = item.getType();

            if (action == Action.RIGHT_CLICK_BLOCK && type == Material.WOOL && item.getDurability() == 0) {
                event.setCancelled(true);

                
                Location center = event.getClickedBlock().getLocation(); 

                
                

                
                for (int x = -1; x <= 1; x++) {
                    for (int z = -1; z <= 1; z++) {
                        Location woolLoc = center.clone().add(x, 0, z);
                        saveAndSet(woolLoc, Material.WOOL, (byte) 5);
                    }
                }

                
                for (int x = -2; x <= 2; x++) {
                    for (int z = -2; z <= 2; z++) {
                        if (Math.abs(x) <= 1 && Math.abs(z) <= 1)
                            continue;

                        Location stairLoc = center.clone().add(x, 0, z);

                        byte data = 0;
                        if (z == -2)
                            data = 2; 
                        else if (z == 2)
                            data = 3; 
                        else if (x == -2)
                            data = 0; 
                        else if (x == 2)
                            data = 1; 

                        saveAndSet(stairLoc, Material.WOOD_STAIRS, data);
                    }
                }
                player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&',
                        plugin.getLanguageManager().getMsg(player, "msg.gadget.trampoline.created")));

                
            } else if (type == Material.LEATHER_CHESTPLATE) { 
                event.setCancelled(true);
                handleDiscoStand(player);
            } else if (type == Material.IRON_SWORD) { 
                event.setCancelled(true);
                handleFencingStand(player);
            } else if (type == Material.RED_ROSE) { 
                event.setCancelled(true);
                handleFlowerPatch(player, event.getClickedBlock());
            } else if (type == Material.WOOD_STAIRS) { 
                event.setCancelled(true);
                handleMiniParkour(player, event.getClickedBlock());
            } else if (type == Material.CLAY_BALL) { 
                event.setCancelled(true);
                handleThreePlayerBall(player);
            } else if (type == Material.REDSTONE_BLOCK) { 
                event.setCancelled(true);
                handleMiniRocket(player);
            } else if (type == Material.FIREBALL) { 
                event.setCancelled(true);
                handleMeteorShower(player);
            } else if (type == Material.HOPPER) { 
                event.setCancelled(true);
                handleBlockTornado(player);
            } else if (type == Material.SKULL_ITEM) { 
                event.setCancelled(true);
                
                String cloneName = org.bukkit.ChatColor.stripColor(org.bukkit.ChatColor.translateAlternateColorCodes(
                        '&',
                        plugin.getLanguageManager().getMsg(player, "item.cosmetics.gadgets.illusoryclone.name")));
                String itemName = org.bukkit.ChatColor.stripColor(item.getItemMeta().getDisplayName());

                if (itemName.equals(cloneName)) {
                    handleIllusoryClone(player);
                } else {
                    handleFloatingCompanion(player);
                }
            } else if (type == Material.NETHER_STAR) { 
            } else if (type == Material.GOLD_HELMET) { 
                event.setCancelled(true);
                handleFloatingCrown(player);
            } else if (type == Material.ROTTEN_FLESH) { 
                event.setCancelled(true);
                handleGraveyardRising(player);
            } else if (type == Material.SNOW_BALL) {
                event.setCancelled(true);
                player.launchProjectile(Snowball.class);
                
            } else if (type == Material.FIREWORK) {
                event.setCancelled(true);
                spawnRandomFirework(player.getLocation());
            } else if (type == Material.SLIME_BALL) { 
                event.setCancelled(true);
                
                Vector dir = player.getLocation().getDirection();
                TNTPrimed tnt = player.getWorld().spawn(player.getLocation().add(0, 1, 0), TNTPrimed.class);
                tnt.setVelocity(dir.multiply(1.0));
                tnt.setFuseTicks(40);
            } else if (type == Material.INK_SACK) { 
                
                event.setCancelled(true);
                org.bukkit.entity.Item dropped = player.getWorld().dropItem(player.getEyeLocation(),
                        new ItemStack(Material.INK_SACK, 1, (short) 3)); 
                dropped.setVelocity(player.getLocation().getDirection().multiply(1.2));
                dropped.setPickupDelay(Integer.MAX_VALUE);

                
                org.bukkit.Bukkit.getScheduler().runTaskLater(plugin, dropped::remove, 60L);
            }
            
        }
    }

    private void saveAndSet(Location loc, Material type, byte data) {
        if (!activeTrampolineBlocks.containsKey(loc)) { 
            activeTrampolineBlocks.put(loc, new TrampolineBlock(System.currentTimeMillis(), loc.getBlock().getType(),
                    loc.getBlock().getData()));
        }
        loc.getBlock().setType(type);
        loc.getBlock().setData(data);
    }

    @EventHandler
    public void onMove(org.bukkit.event.player.PlayerMoveEvent event) {
        
        
        Location below = event.getTo().getBlock().getRelative(org.bukkit.block.BlockFace.DOWN).getLocation();
        if (activeTrampolineBlocks.containsKey(below) && below.getBlock().getType() == Material.WOOL) {
            
            Vector vel = event.getPlayer().getVelocity();
            vel.setY(1.5); 
            event.getPlayer().setVelocity(vel);
            
            event.getPlayer().playSound(event.getPlayer().getLocation(), org.bukkit.Sound.MAGMACUBE_JUMP, 1f, 1f);
        }
    }

    @EventHandler
    public void onFish(PlayerFishEvent event) {
        Player player = event.getPlayer();
        if (player.getInventory().getHeldItemSlot() != 6)
            return;

        if (event.getState() == PlayerFishEvent.State.FAILED_ATTEMPT ||
                event.getState() == PlayerFishEvent.State.IN_GROUND ||
                event.getState() == PlayerFishEvent.State.CAUGHT_ENTITY) {

            Location hookLoc = event.getHook().getLocation();
            Location playerLoc = player.getLocation();

            
            if (playerLoc.distance(hookLoc) > 1.0) {
                Vector diff = hookLoc.toVector().subtract(playerLoc.toVector());
                Vector vel = diff.normalize().multiply(1.5).setY(0.8); 
                player.setVelocity(vel);
                player.playSound(playerLoc, org.bukkit.Sound.BAT_TAKEOFF, 1.0f, 1.0f);
            }
        }
    }

    private void spawnRandomFirework(Location loc) {
        Firework fw = (Firework) loc.getWorld().spawn(loc, Firework.class);
        FireworkMeta fm = fw.getFireworkMeta();

        java.util.Random r = new java.util.Random();
        FireworkEffect.Type type = FireworkEffect.Type.values()[r.nextInt(FireworkEffect.Type.values().length)];
        org.bukkit.Color c1 = getFireworkColor(r.nextInt(17));
        org.bukkit.Color c2 = getFireworkColor(r.nextInt(17));

        FireworkEffect effect = FireworkEffect.builder()
                .flicker(r.nextBoolean())
                .withColor(c1)
                .withFade(c2)
                .with(type)
                .trail(r.nextBoolean())
                .build();

        fm.addEffect(effect);
        fm.setPower(1);
        fw.setFireworkMeta(fm);
    }

    private org.bukkit.Color getFireworkColor(int i) {
        switch (i) {
            case 1:
                return org.bukkit.Color.AQUA;
            case 2:
                return org.bukkit.Color.BLACK;
            case 3:
                return org.bukkit.Color.BLUE;
            case 4:
                return org.bukkit.Color.FUCHSIA;
            case 5:
                return org.bukkit.Color.GRAY;
            case 6:
                return org.bukkit.Color.GREEN;
            case 7:
                return org.bukkit.Color.LIME;
            case 8:
                return org.bukkit.Color.MAROON;
            case 9:
                return org.bukkit.Color.NAVY;
            case 10:
                return org.bukkit.Color.OLIVE;
            case 11:
                return org.bukkit.Color.ORANGE;
            case 12:
                return org.bukkit.Color.PURPLE;
            case 13:
                return org.bukkit.Color.RED;
            case 14:
                return org.bukkit.Color.SILVER;
            case 15:
                return org.bukkit.Color.TEAL;
            case 16:
                return org.bukkit.Color.WHITE;
            case 17:
                return org.bukkit.Color.YELLOW;
            default:
                return org.bukkit.Color.RED;
        }
    }

    

    private void handleDiscoStand(Player player) {
        Location loc = player.getLocation().add(player.getLocation().getDirection().multiply(2));
        loc.setY(player.getLocation().getY());
        loc.setYaw(player.getLocation().getYaw() + 180);

        org.bukkit.entity.ArmorStand stand = player.getWorld().spawn(loc, org.bukkit.entity.ArmorStand.class);
        stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        stand.setBasePlate(false);
        stand.setArms(true);
        stand.setChestplate(new ItemStack(Material.LEATHER_CHESTPLATE));
        stand.setLeggings(new ItemStack(Material.LEATHER_LEGGINGS));
        stand.setBoots(new ItemStack(Material.LEATHER_BOOTS));

        
        
        

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (!stand.isValid() || ticks > 100) { 
                    stand.remove();
                    this.cancel();
                    return;
                }

                org.bukkit.inventory.meta.LeatherArmorMeta meta = (org.bukkit.inventory.meta.LeatherArmorMeta) stand
                        .getChestplate().getItemMeta();
                org.bukkit.Color randomColor = getFireworkColor(new java.util.Random().nextInt(17) + 1);
                meta.setColor(randomColor);

                ItemStack chest = stand.getChestplate();
                chest.setItemMeta(meta);
                stand.setChestplate(chest);

                ItemStack legs = stand.getLeggings();
                org.bukkit.inventory.meta.LeatherArmorMeta legMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) legs
                        .getItemMeta();
                legMeta.setColor(randomColor);
                legs.setItemMeta(legMeta);
                stand.setLeggings(legs);

                ItemStack boots = stand.getBoots();
                org.bukkit.inventory.meta.LeatherArmorMeta bootMeta = (org.bukkit.inventory.meta.LeatherArmorMeta) boots
                        .getItemMeta();
                bootMeta.setColor(randomColor);
                boots.setItemMeta(bootMeta);
                stand.setBoots(boots);

                
                stand.setHeadPose(stand.getHeadPose().add(0, 0.1, 0));
                stand.setLeftArmPose(stand.getLeftArmPose().add(0.1, 0, 0));
                stand.setRightArmPose(stand.getRightArmPose().add(-0.1, 0, 0));

                ticks += 2;
            }
        }.runTaskTimer(plugin, 0L, 2L);
    }

    private void handleFencingStand(Player player) {
        Location loc = player.getLocation().add(player.getLocation().getDirection().multiply(2));
        loc.setY(player.getLocation().getY());
        loc.setYaw(player.getLocation().getYaw() + 180);

        org.bukkit.entity.ArmorStand stand = player.getWorld().spawn(loc, org.bukkit.entity.ArmorStand.class);
        stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        stand.setBasePlate(false);
        stand.setGravity(false);
        stand.setArms(true);
        stand.setItemInHand(new ItemStack(Material.IRON_SWORD));

        
        
        

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (!stand.isValid() || ticks > 60) { 
                    stand.remove();
                    this.cancel();
                    return;
                }

                
                double angle = Math.sin(ticks * 0.5);
                stand.setRightArmPose(new org.bukkit.util.EulerAngle(-1.5 + (angle * 0.5), 0, 0));

                
                Vector dir = stand.getLocation().getDirection().setY(0).normalize().multiply(0.05);
                stand.teleport(stand.getLocation().add(dir));

                ticks += 2;
            }
        }.runTaskTimer(plugin, 0L, 2L);
    }

    private void handleFlowerPatch(Player player, org.bukkit.block.Block clicked) {
        if (clicked == null)
            return;
        Location center = clicked.getLocation().add(0, 1, 0);

        
        
        

        java.util.List<Location> flowers = new java.util.ArrayList<>();
        java.util.Random r = new java.util.Random();

        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Location loc = center.clone().add(x, 0, z);
                if (loc.getBlock().getType() == Material.AIR) {
                    loc.getBlock().setType(Material.RED_ROSE);
                    loc.getBlock().setData((byte) r.nextInt(9)); 
                    flowers.add(loc);
                }
            }
        }

        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            for (Location loc : flowers) {
                loc.getBlock().setType(Material.AIR);
                
                loc.getWorld().getNearbyEntities(loc, 1, 1, 1).stream()
                        .filter(e -> e instanceof org.bukkit.entity.Item)
                        .forEach(org.bukkit.entity.Entity::remove);
            }
        }, 200L); 
    }

    private void handleMiniParkour(Player player, org.bukkit.block.Block clicked) {
        if (clicked == null)
            return;
        Location start = clicked.getLocation().add(0, 1, 0);

        
        
        

        java.util.List<Location> blocks = new java.util.ArrayList<>();

        
        Location p1 = start.clone().add(2, 0, 0);
        Location p2 = start.clone().add(2, 1, 2);
        Location p3 = start.clone().add(0, 2, 2);
        Location p4 = start.clone().add(-1, 3, 1); 

        Location[] locs = { p1, p2, p3, p4 };
        Material[] mats = { Material.WOOD, Material.WOOD, Material.WOOD, Material.GOLD_BLOCK };

        for (int i = 0; i < locs.length; i++) {
            if (locs[i].getBlock().getType() == Material.AIR) {
                locs[i].getBlock().setType(mats[i]);
                blocks.add(locs[i]);
            }
        }

        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            for (Location loc : blocks) {
                loc.getBlock().setType(Material.AIR);
            }
        }, 200L); 
    }

    private void handleThreePlayerBall(Player player) {
        Location center = player.getLocation().add(player.getLocation().getDirection().multiply(3));
        center.setY(player.getLocation().getY());

        
        java.util.List<org.bukkit.entity.ArmorStand> stands = new java.util.ArrayList<>();
        double radius = 2.5;
        double[] angles = { 0, 120, 240 };

        for (double angle : angles) {
            double rad = Math.toRadians(angle);
            double x = center.getX() + radius * Math.cos(rad);
            double z = center.getZ() + radius * Math.sin(rad);
            Location loc = new Location(center.getWorld(), x, center.getY(), z);

            
            loc.setDirection(center.clone().subtract(loc).toVector());

            org.bukkit.entity.ArmorStand s = center.getWorld().spawn(loc, org.bukkit.entity.ArmorStand.class);
            s.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            s.setBasePlate(false);
            s.setArms(true);

            
            ItemStack head = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
            s.setHelmet(head);

            ItemStack chest = new ItemStack(Material.LEATHER_CHESTPLATE);
            org.bukkit.inventory.meta.LeatherArmorMeta meta = (org.bukkit.inventory.meta.LeatherArmorMeta) chest
                    .getItemMeta();
            meta.setColor(org.bukkit.Color.BLUE);
            chest.setItemMeta(meta);
            s.setChestplate(chest);

            s.setLeggings(new ItemStack(Material.IRON_LEGGINGS));
            s.setBoots(new ItemStack(Material.IRON_BOOTS));

            stands.add(s);
        }

        
        Location ballLoc = stands.get(0).getLocation().add(0, 1, 0); 
        org.bukkit.entity.ArmorStand ball = center.getWorld().spawn(ballLoc, org.bukkit.entity.ArmorStand.class);
        ball.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        ball.setSmall(true);
        ball.setVisible(false);
        ball.setGravity(false);
        
        ItemStack ballHead = com.blockrealm.lobby.managers.HotbarManager.createSkull(
                "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGI3NDc5ZjRkMjE4YmIzMjU2ZTI2Y2Q0ZGZhMDhjY2E1MGFmNTc4MmNjMmJiYmRmMDY3YzIxN2Q4MzQyZDNkNyJ9fX0=",
                "Ball");
        ball.setHelmet(ballHead);

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            
            int fromIndex = 0;
            int toIndex = 1;
            double progress = 0;

            @Override
            public void run() {
                if (!ball.isValid() || ticks > 300) { 
                    ball.remove();
                    standCleanup();
                    this.cancel();
                    return;
                }

                if (stands.size() < 3 || !stands.get(0).isValid()) {
                    ball.remove();
                    standCleanup();
                    this.cancel();
                    return;
                }

                org.bukkit.entity.ArmorStand fromObj = stands.get(fromIndex);
                org.bukkit.entity.ArmorStand toObj = stands.get(toIndex);

                
                if (progress == 0) {
                    fromObj.setRightLegPose(new org.bukkit.util.EulerAngle(-1.5, 0, 0)); 
                } else if (progress > 0.2) {
                    fromObj.setRightLegPose(new org.bukkit.util.EulerAngle(0, 0, 0)); 
                }

                
                Location start = fromObj.getLocation().add(0, 0.2, 0); 
                Location end = toObj.getLocation().add(0, 0.2, 0);

                
                double dx = end.getX() - start.getX();
                double dz = end.getZ() - start.getZ();

                double currentX = start.getX() + (dx * progress);
                double currentZ = start.getZ() + (dz * progress);

                
                double height = 1.5; 
                double currentY = start.getY() + (4 * height * progress * (1 - progress));

                Location nextLoc = new Location(center.getWorld(), currentX, currentY, currentZ);
                ball.teleport(nextLoc);

                progress += 0.05; 

                if (progress >= 1.0) {
                    
                    progress = 0;
                    fromIndex = (fromIndex + 1) % 3;
                    toIndex = (toIndex + 1) % 3;

                    
                    center.getWorld().playSound(nextLoc, org.bukkit.Sound.CHICKEN_EGG_POP, 1f, 1f);
                }

                ticks++;
            }

            private void standCleanup() {
                for (org.bukkit.entity.ArmorStand s : stands) {
                    if (s.isValid())
                        s.remove();
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleMiniRocket(Player player) {
        Location loc = player.getLocation().add(0, 0.5, 0);
        org.bukkit.entity.ArmorStand stand = player.getWorld().spawn(loc, org.bukkit.entity.ArmorStand.class);
        stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        stand.setBasePlate(false);
        stand.setArms(false);
        stand.setVisible(false);
        stand.setGravity(false);
        stand.setSmall(true);
        stand.setHelmet(new ItemStack(Material.REDSTONE_BLOCK));

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (!stand.isValid() || ticks > 60) { 
                    if (stand.isValid()) {
                        spawnRandomFirework(stand.getLocation().add(0, 1, 0));
                        stand.remove();
                    }
                    this.cancel();
                    return;
                }

                
                stand.teleport(stand.getLocation().add(0, 0.5, 0));

                
                stand.getWorld().playEffect(stand.getLocation(), org.bukkit.Effect.SMOKE, 4);
                stand.getWorld().playEffect(stand.getLocation(), org.bukkit.Effect.MOBSPAWNER_FLAMES, 0);

                ticks++;
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleMeteorShower(Player player) {
        Location center = player.getLocation();
        java.util.Random r = new java.util.Random();

        
        int count = 5 + r.nextInt(3);

        for (int i = 0; i < count; i++) {
            
            double x = (r.nextDouble() * 10) - 5;
            double z = (r.nextDouble() * 10) - 5;
            Location start = center.clone().add(x, 15 + r.nextInt(5), z);

            org.bukkit.entity.ArmorStand stand = center.getWorld().spawn(start, org.bukkit.entity.ArmorStand.class);
            stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            stand.setBasePlate(false);
            stand.setArms(false);
            stand.setVisible(false);
            stand.setGravity(false);
            stand.setSmall(true);
            stand.setHelmet(new ItemStack(Material.NETHERRACK));

            
            Vector vel = new Vector((r.nextDouble() - 0.5) * 0.5, -0.8 - (r.nextDouble() * 0.4),
                    (r.nextDouble() - 0.5) * 0.5);

            new org.bukkit.scheduler.BukkitRunnable() {
                int ticks = 0;

                @Override
                public void run() {
                    if (!stand.isValid() || ticks > 60) {
                        stand.remove();
                        this.cancel();
                        return;
                    }

                    Location current = stand.getLocation();
                    
                    stand.teleport(current.add(vel));

                    
                    current.getWorld().playEffect(current, org.bukkit.Effect.MOBSPAWNER_FLAMES, 0);
                    if (ticks % 2 == 0) {
                        current.getWorld().playEffect(current, org.bukkit.Effect.SMOKE, 4);
                    }

                    
                    if (current.getBlock().getType() != Material.AIR) {
                        
                        current.getWorld().createExplosion(current.getX(), current.getY(), current.getZ(), 0F, false); 
                                                                                                                       
                                                                                                                       
                        current.getWorld().playEffect(current, org.bukkit.Effect.EXPLOSION_LARGE, 0);
                        stand.remove();
                        this.cancel();
                    }

                    ticks++;
                }
            }.runTaskTimer(plugin, i * 5L, 1L); 
        }
    }

    private void handleBlockTornado(Player player) {
        Location center = player.getLocation();
        java.util.List<org.bukkit.entity.ArmorStand> stands = new java.util.ArrayList<>();
        java.util.Random r = new java.util.Random();

        
        Material[] mats = { Material.DIRT, Material.GRASS, Material.STONE, Material.COBBLESTONE, Material.WOOD,
                Material.LOG, Material.BRICK, Material.BOOKSHELF, Material.TNT, Material.MELON_BLOCK };

        
        for (int i = 0; i < 10; i++) {
            org.bukkit.entity.ArmorStand stand = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
            stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            stand.setBasePlate(false);
            stand.setArms(false);
            stand.setVisible(false);
            stand.setGravity(false);
            stand.setSmall(true);
            stand.setHelmet(new ItemStack(mats[r.nextInt(mats.length)]));
            stands.add(stand);
        }

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            double angle = 0;
            double radius = 1.5;

            @Override
            public void run() {
                if (ticks > 100) { 
                    standCleanup();
                    this.cancel();
                    return;
                }

                
                double currentAngle = angle;
                for (int i = 0; i < stands.size(); i++) {
                    org.bukkit.entity.ArmorStand s = stands.get(i);
                    if (!s.isValid())
                        continue;

                    
                    double offset = (i * (Math.PI * 2) / stands.size());
                    double a = currentAngle + offset;

                    
                    double yOffset = (ticks * 0.05) + (i * 0.2);
                    
                    if (yOffset > 4 && ticks < 80)
                        yOffset = 4 + Math.sin(ticks * 0.1);

                    double x = center.getX() + radius * Math.cos(a);
                    double z = center.getZ() + radius * Math.sin(a);
                    double y = center.getY() + yOffset;

                    Location loc = new Location(center.getWorld(), x, y, z);

                    
                    loc.setYaw((float) Math.toDegrees(a));

                    s.teleport(loc);

                    
                    if (ticks % 3 == 0) {
                        s.getWorld().playEffect(loc, org.bukkit.Effect.CLOUD, 0);
                    }
                }

                angle += 0.2; 
                radius = 1.5 + Math.sin(ticks * 0.05); 
                ticks++;
            }

            private void standCleanup() {
                for (org.bukkit.entity.ArmorStand s : stands) {
                    if (s.isValid())
                        s.remove();
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleIllusoryClone(Player player) {
        Location loc = player.getLocation();
        loc.setYaw(player.getLocation().getYaw() + 180); 

        org.bukkit.entity.ArmorStand stand = player.getWorld().spawn(loc, org.bukkit.entity.ArmorStand.class);
        stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        stand.setBasePlate(false);
        stand.setArms(true);
        stand.setGravity(false);

        
        ItemStack head = new ItemStack(Material.SKULL_ITEM, 1, (short) 3);
        org.bukkit.inventory.meta.SkullMeta skullMeta = (org.bukkit.inventory.meta.SkullMeta) head.getItemMeta();
        skullMeta.setOwner(player.getName());
        head.setItemMeta(skullMeta);

        stand.setHelmet(head);

        
        org.bukkit.Color color = org.bukkit.Color.PURPLE;
        ItemStack chest = new ItemStack(Material.LEATHER_CHESTPLATE);
        org.bukkit.inventory.meta.LeatherArmorMeta cm = (org.bukkit.inventory.meta.LeatherArmorMeta) chest
                .getItemMeta();
        cm.setColor(color);
        chest.setItemMeta(cm);
        stand.setChestplate(chest);

        ItemStack legs = new ItemStack(Material.LEATHER_LEGGINGS);
        org.bukkit.inventory.meta.LeatherArmorMeta lm = (org.bukkit.inventory.meta.LeatherArmorMeta) legs.getItemMeta();
        lm.setColor(color);
        legs.setItemMeta(lm);
        stand.setLeggings(legs);

        ItemStack boots = new ItemStack(Material.LEATHER_BOOTS);
        org.bukkit.inventory.meta.LeatherArmorMeta bm = (org.bukkit.inventory.meta.LeatherArmorMeta) boots
                .getItemMeta();
        bm.setColor(color);
        boots.setItemMeta(bm);
        stand.setBoots(boots);

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (!stand.isValid() || ticks > 60) { 
                    if (stand.isValid()) {
                        
                        stand.getWorld().playEffect(stand.getLocation().add(0, 1, 0), org.bukkit.Effect.ENDER_SIGNAL,
                                0);
                        
                        stand.getWorld().playEffect(stand.getLocation(), org.bukkit.Effect.WITCH_MAGIC, 0);
                        stand.getWorld().playSound(stand.getLocation(), org.bukkit.Sound.ENDERMAN_TELEPORT, 1f, 1f);
                        stand.remove();
                    }
                    this.cancel();
                    return;
                }

                
                Location l = stand.getLocation();
                l.setYaw(l.getYaw() + 15);
                stand.teleport(l);

                
                double wave = Math.sin(ticks * 0.5);
                
                stand.setRightArmPose(new org.bukkit.util.EulerAngle(-3.0, 0, wave * 0.3));
                
                
                
                stand.setRightArmPose(new org.bukkit.util.EulerAngle(-2.5 + (wave * 0.5), 0, -0.5 + (wave * 0.2)));

                ticks++;
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleLivingConstellation(Player player) {
        Location center = player.getLocation().add(0, 3, 0); 
        java.util.List<org.bukkit.entity.ArmorStand> stars = new java.util.ArrayList<>();

        

        for (int i = 0; i < 5; i++) {
            Location spawnLoc = center.clone().add((Math.random() - 0.5) * 4, (Math.random() - 0.5) * 2,
                    (Math.random() - 0.5) * 4);
            org.bukkit.entity.ArmorStand stand = center.getWorld().spawn(spawnLoc, org.bukkit.entity.ArmorStand.class);
            stand.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            stand.setBasePlate(false);
            stand.setArms(false);
            stand.setVisible(false);
            stand.setGravity(false);
            stand.setSmall(true);
            stand.setHelmet(new ItemStack(Material.SEA_LANTERN));
            stars.add(stand);
        }

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            double rot = 0;

            @Override
            public void run() {
                if (ticks > 120) { 
                    starCleanup();
                    this.cancel();
                    return;
                }

                double r = 2.0;

                for (int i = 0; i < stars.size(); i++) {
                    org.bukkit.entity.ArmorStand s = stars.get(i);
                    if (!s.isValid())
                        continue;

                    
                    double angle = Math.toRadians(90 + (i * 72)); 
                    double targetX = r * Math.cos(angle + rot);
                    double targetZ = r * Math.sin(angle + rot);

                    Location target = center.clone().add(targetX, 0, targetZ);

                    
                    Location current = s.getLocation();
                    Vector dir = target.toVector().subtract(current.toVector());

                    if (ticks < 20) {
                        
                        s.teleport(current.add(dir.multiply(0.2)));
                    } else {
                        
                        s.teleport(target);

                        
                        if (ticks % 2 == 0) {
                            int nextIdx = (i + 2) % 5;
                            org.bukkit.entity.ArmorStand next = stars.get(nextIdx);
                            if (next.isValid()) {
                                Location p1 = s.getLocation().add(0, 0.5, 0); 
                                Location p2 = next.getLocation().add(0, 0.5, 0);
                                Vector v = p2.clone().subtract(p1).toVector().multiply(0.1);
                                for (int j = 0; j < 10; j++) {
                                    p1.getWorld().playEffect(p1.add(v), org.bukkit.Effect.FIREWORKS_SPARK, 0);
                                }
                            }
                        }
                    }
                }

                if (ticks >= 20) {
                    rot += 0.05; 
                }

                ticks++;
            }

            private void starCleanup() {
                for (org.bukkit.entity.ArmorStand s : stars) {
                    if (s.isValid()) {
                        s.getWorld().playEffect(s.getLocation(), org.bukkit.Effect.EXPLOSION_LARGE, 0);
                        s.remove();
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleFloatingThrone(Player player) {
        Location center = player.getLocation();
        java.util.List<org.bukkit.entity.ArmorStand> parts = new java.util.ArrayList<>();

        
        
        org.bukkit.entity.ArmorStand seat = center.getWorld().spawn(center.clone().add(0, -0.2, 0),
                org.bukkit.entity.ArmorStand.class);
        seat.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        seat.setBasePlate(false);
        seat.setArms(false);
        seat.setVisible(false);
        seat.setGravity(false);
        seat.setSmall(true); 
        parts.add(seat);

        
        
        org.bukkit.entity.ArmorStand base = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
        base.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        base.setBasePlate(false);
        base.setArms(false);
        base.setVisible(false);
        base.setGravity(false);
        base.setHelmet(new ItemStack(Material.QUARTZ_STAIRS)); 
        parts.add(base);

        
        org.bukkit.entity.ArmorStand back = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
        back.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        back.setBasePlate(false);
        back.setArms(false);
        back.setVisible(false);
        back.setGravity(false);
        back.setHelmet(new ItemStack(Material.GOLD_BLOCK));
        parts.add(back);

        
        org.bukkit.entity.ArmorStand left = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
        left.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        left.setBasePlate(false);
        left.setArms(false); 
        left.setVisible(false);
        left.setGravity(false);
        left.setHelmet(new ItemStack(Material.QUARTZ_STAIRS));
        parts.add(left);

        
        org.bukkit.entity.ArmorStand right = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
        right.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        right.setBasePlate(false);
        right.setArms(false);
        right.setVisible(false);
        right.setGravity(false);
        right.setHelmet(new ItemStack(Material.QUARTZ_STAIRS));
        parts.add(right);

        
        seat.setPassenger(player);

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            double rot = center.getYaw(); 

            @Override
            public void run() {
                if (!seat.isValid() || player.getVehicle() != seat || ticks > 200) { 
                    cleanup();
                    this.cancel();
                    return;
                }

                
                rot += 1.5;
                if (rot > 360)
                    rot -= 360;

                
                double yOffset = Math.sin(ticks * 0.05) * 0.5 + 1.5; 

                Location currentCenter = center.clone();
                currentCenter.setY(center.getY() + yOffset);
                currentCenter.setYaw((float) rot);

                
                seat.teleport(currentCenter);

                
                
                double rad = Math.toRadians(rot);
                double cos = Math.cos(rad);
                double sin = Math.sin(rad);

                
                base.teleport(currentCenter.clone().add(0, -0.6, 0)); 
                base.getLocation().setYaw((float) rot); 
                
                

                
                
                double bx = 0 * cos - (-0.6) * sin; 
                double bz = 0 * sin + (-0.6) * cos; 
                Location backLoc = currentCenter.clone().add(bx, 0.2, bz);
                backLoc.setYaw((float) rot);
                back.teleport(backLoc);

                
                
                double lx = 0.6 * cos - 0 * sin;
                double lz = 0.6 * sin + 0 * cos;
                Location leftLoc = currentCenter.clone().add(lx, -0.3, lz);
                leftLoc.setYaw((float) rot); 
                left.teleport(leftLoc);

                
                
                double rx = -0.6 * cos - 0 * sin;
                double rz = -0.6 * sin + 0 * cos;
                Location rightLoc = currentCenter.clone().add(rx, -0.3, rz);
                rightLoc.setYaw((float) rot);
                right.teleport(rightLoc);

                
                if (ticks % 5 == 0) {
                    seat.getWorld().playEffect(seat.getLocation().add(0, 0.5, 0), org.bukkit.Effect.MOBSPAWNER_FLAMES,
                            0);
                }

                ticks++;
            }

            private void cleanup() {
                seat.eject();
                for (org.bukkit.entity.ArmorStand p : parts) {
                    if (p.isValid())
                        p.remove();
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleCosmicPortal(Player player) {
        Location center = player.getLocation();
        java.util.List<org.bukkit.entity.ArmorStand> stands = new java.util.ArrayList<>();

        
        for (int i = 0; i < 8; i++) {
            org.bukkit.entity.ArmorStand s = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
            s.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            s.setBasePlate(false);
            s.setArms(false);
            s.setVisible(false);
            s.setGravity(false);
            s.setSmall(true);
            s.setHelmet(new ItemStack(Material.STAINED_GLASS, 1, (short) 11)); 
            stands.add(s);
        }

        
        for (int i = 0; i < 8; i++) {
            org.bukkit.entity.ArmorStand s = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
            s.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            s.setBasePlate(false);
            s.setArms(false);
            s.setVisible(false);
            s.setGravity(false);
            s.setSmall(true);
            s.setHelmet(new ItemStack(Material.STAINED_GLASS, 1, (short) 10)); 
            stands.add(s);
        }

        player.getWorld().playSound(center, org.bukkit.Sound.PORTAL_TRAVEL, 0.5f, 1f);

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            double rot1 = 0;
            double rot2 = 0;

            @Override
            public void run() {
                if (ticks > 100) { 
                    cleanup();
                    this.cancel();
                    return;
                }

                
                rot1 += 0.2;
                double r1 = 1.5;
                for (int i = 0; i < 8; i++) {
                    double angle = (i * (Math.PI * 2) / 8) + rot1;
                    double x = r1 * Math.cos(angle);
                    double z = r1 * Math.sin(angle);
                    Location loc = center.clone().add(x, 0.5 + (Math.sin(ticks * 0.1 + i) * 0.2), z); 

                    
                    org.bukkit.entity.ArmorStand s = stands.get(i);
                    if (s.isValid()) {
                        s.teleport(loc);
                        s.getWorld().playEffect(loc, org.bukkit.Effect.COLOURED_DUST, 0); 
                                                                                          
                                                                                          
                        
                        
                        
                        if (ticks % 3 == 0)
                            s.getWorld().playEffect(loc, org.bukkit.Effect.WITCH_MAGIC, 0);
                    }
                }

                
                rot2 -= 0.15;
                double r2 = 2.5;
                for (int i = 0; i < 8; i++) {
                    double angle = (i * (Math.PI * 2) / 8) + rot2;
                    double x = r2 * Math.cos(angle);
                    double z = r2 * Math.sin(angle);
                    Location loc = center.clone().add(x, 1.0 + (Math.cos(ticks * 0.1 + i) * 0.2), z);

                    
                    org.bukkit.entity.ArmorStand s = stands.get(8 + i);
                    if (s.isValid()) {
                        s.teleport(loc);
                        if (ticks % 3 == 0)
                            s.getWorld().playEffect(loc, org.bukkit.Effect.PORTAL, 0);
                    }
                }

                ticks++;
            }

            private void cleanup() {
                for (org.bukkit.entity.ArmorStand s : stands) {
                    if (s.isValid()) {
                        s.getWorld().playEffect(s.getLocation(), org.bukkit.Effect.EXPLOSION_LARGE, 0);
                        s.remove();
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleFloatingCompanion(Player player) {
        Location start = player.getLocation().add(0, 1.5, 0);
        org.bukkit.entity.ArmorStand companion = player.getWorld().spawn(start, org.bukkit.entity.ArmorStand.class);
        companion.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
        companion.setBasePlate(false);
        companion.setArms(true); 
        companion.setVisible(false);
        companion.setGravity(false);
        companion.setSmall(true);
        
        companion.setHelmet(com.blockrealm.lobby.managers.HotbarManager.createSkull(
                "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjA5MDc5ODUxNmJhMGNkODc0ZDgwZDczZjJiY2Y5MmQ3MmIwZjMxMTJmZjk1NzY5MzdlODZmMzgyNzk5NWNhNSJ9fX0=",
                "Companion"));

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            Location lastPlayerLoc = player.getLocation();
            double yOffset = 0;

            @Override
            public void run() {
                if (!companion.isValid() || ticks > 600) { 
                    if (companion.isValid()) {
                        companion.getWorld().playEffect(companion.getLocation(), org.bukkit.Effect.SMOKE, 4);
                        companion.remove();
                    }
                    this.cancel();
                    return;
                }

                Location playerLoc = player.getLocation();
                boolean isMoving = playerLoc.distanceSquared(lastPlayerLoc) > 0.01;
                boolean isJumping = playerLoc.getY() > lastPlayerLoc.getY() + 0.1;

                
                Vector dir = playerLoc.getDirection().setY(0).normalize();
                Vector right = dir.clone().crossProduct(new Vector(0, 1, 0)).normalize();
                Location target = playerLoc.clone().add(right.multiply(0.8)).add(0, 1.8 + yOffset, 0);
                

                
                if (isJumping) {
                    yOffset = 0.5;
                    companion.getWorld().playEffect(companion.getLocation(), org.bukkit.Effect.CLOUD, 0);
                } else {
                    yOffset *= 0.9; 
                }

                
                if (!isMoving) {
                    target.add(0, Math.sin(ticks * 0.1) * 0.1, 0);
                    
                    Location look = companion.getLocation();
                    look.setYaw(look.getYaw() + 2f);
                    companion.teleport(look);
                } else {
                    
                    Location look = companion.getLocation();
                    look.setYaw(playerLoc.getYaw());
                }

                
                Location current = companion.getLocation();
                if (!isMoving) {
                    
                    
                    
                    Vector move = target.toVector().subtract(current.toVector()).multiply(0.1);
                    if (move.length() > 2)
                        companion.teleport(target); 
                    else
                        companion.teleport(current.add(move));
                } else {
                    
                    target.subtract(dir.multiply(0.5)); 
                    Vector move = target.toVector().subtract(current.toVector()).multiply(0.15); 
                    Location newLoc = current.add(move);
                    newLoc.setYaw(playerLoc.getYaw());
                    companion.teleport(newLoc);

                    
                    if (ticks % 3 == 0) {
                        
                        
                        
                        companion.getWorld().playEffect(companion.getLocation(), org.bukkit.Effect.NOTE, 0);
                    }
                }

                lastPlayerLoc = playerLoc;
                ticks++;
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleFloatingCrown(Player player) {
        Location center = player.getLocation();
        java.util.List<org.bukkit.entity.ArmorStand> parts = new java.util.ArrayList<>();

        
        for (int i = 0; i < 8; i++) {
            org.bukkit.entity.ArmorStand s = center.getWorld().spawn(center, org.bukkit.entity.ArmorStand.class);
            s.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            s.setBasePlate(false);
            s.setArms(false);
            s.setVisible(false);
            s.setGravity(false);
            s.setSmall(true);
            s.setHelmet(new ItemStack(Material.GOLD_BLOCK));
            parts.add(s);
        }

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;
            double rot = 0;

            @Override
            public void run() {
                if (ticks > 200) { 
                    cleanup();
                    this.cancel();
                    return;
                }

                Location playerLoc = player.getLocation();
                rot += 0.1; 

                double r = 0.5; 

                for (int i = 0; i < 8; i++) {
                    double angle = (i * (Math.PI * 2) / 8) + rot;
                    double x = r * Math.cos(angle);
                    double z = r * Math.sin(angle);

                    Location loc = playerLoc.clone().add(x, 2.1, z); 

                    org.bukkit.entity.ArmorStand s = parts.get(i);
                    if (s.isValid()) {
                        s.teleport(loc);
                        if (ticks % 10 == 0)
                            s.getWorld().playEffect(loc, org.bukkit.Effect.INSTANT_SPELL, 0);
                    }
                }

                ticks++;
            }

            private void cleanup() {
                for (org.bukkit.entity.ArmorStand s : parts) {
                    if (s.isValid()) {
                        
                        s.getWorld().playEffect(s.getLocation(), org.bukkit.Effect.NOTE, 0);
                        s.remove();
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private void handleGraveyardRising(Player player) {
        Location center = player.getLocation();
        java.util.List<org.bukkit.entity.ArmorStand> undead = new java.util.ArrayList<>();
        java.util.Random rand = new java.util.Random();

        
        for (int i = 0; i < 4; i++) {
            
            double x = (rand.nextDouble() * 4) - 2;
            double z = (rand.nextDouble() * 4) - 2;
            Location spawnLoc = center.clone().add(x, -2.0, z); 

            org.bukkit.entity.ArmorStand s = center.getWorld().spawn(spawnLoc, org.bukkit.entity.ArmorStand.class);
            s.setMetadata("gadget_stand", new FixedMetadataValue(plugin, true));
            s.setBasePlate(false);
            s.setArms(true);
            s.setVisible(false);
            s.setGravity(false);
            s.setSmall(false);

            if (rand.nextBoolean()) {
                s.setHelmet(new ItemStack(Material.SKULL_ITEM, 1, (short) 0)); 
                s.setChestplate(new ItemStack(Material.LEATHER_CHESTPLATE)); 
            } else {
                s.setHelmet(new ItemStack(Material.SKULL_ITEM, 1, (short) 2)); 
                s.setChestplate(new ItemStack(Material.LEATHER_CHESTPLATE));
            }

            
            s.setRightArmPose(new org.bukkit.util.EulerAngle(-1.5, 0, 0));
            s.setLeftArmPose(new org.bukkit.util.EulerAngle(-1.5, 0, 0));

            undead.add(s);
        }

        new org.bukkit.scheduler.BukkitRunnable() {
            int ticks = 0;

            @Override
            public void run() {
                if (ticks > 160) { 
                    cleanup();
                    this.cancel();
                    return;
                }

                
                if (ticks < 60) {
                    for (org.bukkit.entity.ArmorStand s : undead) {
                        if (s.isValid()) {
                            s.teleport(s.getLocation().add(0, 0.03, 0)); 
                            if (ticks % 5 == 0) {
                                
                                
                                
                                
                                s.getWorld().playEffect(s.getLocation(), org.bukkit.Effect.SMOKE, 4);
                            }
                        }
                    }
                    if (ticks % 20 == 0) {
                        center.getWorld().playSound(center, org.bukkit.Sound.DIG_GRAVEL, 1f, 0.5f);
                    }
                }
                
                else if (ticks > 120) {
                    for (org.bukkit.entity.ArmorStand s : undead) {
                        if (s.isValid()) {
                            s.teleport(s.getLocation().add(0, -0.05, 0)); 
                        }
                    }
                }

                ticks++;
            }

            private void cleanup() {
                for (org.bukkit.entity.ArmorStand s : undead) {
                    if (s.isValid()) {
                        s.getWorld().playEffect(s.getLocation(), org.bukkit.Effect.SMOKE, 0);
                        s.remove();
                    }
                }
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

    private String getGadgetId(ItemStack item, Player player) {
        if (item.getType() == Material.SKULL_ITEM) {
            if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
                String cloneName = org.bukkit.ChatColor.stripColor(org.bukkit.ChatColor.translateAlternateColorCodes(
                        '&',
                        plugin.getLanguageManager().getMsg(player, "item.cosmetics.gadgets.illusoryclone.name")));
                String itemName = org.bukkit.ChatColor.stripColor(item.getItemMeta().getDisplayName());

                if (itemName.equals(cloneName)) {
                    return "ILLUSORY_CLONE";
                }
            }
        }
        return item.getType().name();
    }
}
