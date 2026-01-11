package com.blockrealm.lobby.managers;

import com.blockrealm.lobby.LobbyPlugin;
import org.bukkit.Location;
import org.bukkit.entity.*;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PetManager {

    private final LobbyPlugin plugin;
    private final Map<UUID, Entity> activePets = new HashMap<>();
    private final Map<UUID, java.util.List<ComplexPetPart>> complexPets = new HashMap<>();

    private static class ComplexPetPart {
        Entity entity;
        org.bukkit.util.Vector offset;

        public ComplexPetPart(Entity entity, org.bukkit.util.Vector offset) {
            this.entity = entity;
            this.offset = offset;
        }
    }

    public PetManager(LobbyPlugin plugin) {
        this.plugin = plugin;
        startTask();
    }

    public void removePet(Player player) {
        if (player != null) {
            removePet(player.getUniqueId());
        }
    }

    public void removePet(UUID uuid) {
        if (activePets.containsKey(uuid)) {
            Entity pet = activePets.remove(uuid);
            if (pet != null && pet.isValid()) {
                pet.getWorld().playEffect(pet.getLocation(), org.bukkit.Effect.SMOKE, 4);
                pet.remove();
            }
        }
        if (complexPets.containsKey(uuid)) {
            java.util.List<ComplexPetPart> parts = complexPets.remove(uuid);
            for (ComplexPetPart part : parts) {
                if (part.entity != null)
                    part.entity.remove();
            }
        }
    }

    public void spawnPet(Player player, String petId) {
        spawnPet(player, petId, player.getName() + "'s Pet");
    }

    public void spawnPet(Player player, String petId, String customName) {
        removePet(player);

        Entity pet;

        if (petId.equals("pets.giraffe")) {
            spawnGiraffe(player, customName);
            return;
        }

        if (petId.equals("pets.crocodile")) {
            spawnCrocodile(player, customName);
            return;
        }

        if (petId.equals("pets.bee")) {
            spawnBee(player, customName);
            return;
        }

        if (petId.equals("pets.penguin")) {
            spawnPenguin(player, customName);
            return;
        }

        if (petId.equals("pets.bb8")) {
            spawnBB8(player, customName);
            return;
        }

        if (petId.equals("pets.mario")) {
            spawnMario(player, customName);
            return;
        }

        if (petId.equals("pets.camel")) {
            spawnCamel(player, customName);
            return;
        }

        if (petId.equals("pets.owl")) {
            spawnOwl(player, customName);
            return;
        }

        if (petId.equals("pets.cobra"))

        {
            spawnCobra(player, customName);
            return;
        }

        if (petId.equals("pets.steve")) {
            spawnSteve(player, customName);
            return;
        }

        
        EntityType type = getEntityType(petId);
        if (type == null) {
            
            if (petId.contains("wither"))
                type = EntityType.WITHER;
            else if (petId.contains("enderman"))
                type = EntityType.ENDERMAN;
            else if (petId.contains("zombie"))
                type = EntityType.ZOMBIE;
            else if (petId.contains("skeleton"))
                type = EntityType.SKELETON;
            else if (petId.contains("creeper"))
                type = EntityType.CREEPER;
            else if (petId.contains("spider"))
                type = EntityType.SPIDER;
            else if (petId.contains("cavespider"))
                type = EntityType.CAVE_SPIDER;
            else if (petId.contains("slime"))
                type = EntityType.SLIME;
            else if (petId.contains("magmacube"))
                type = EntityType.MAGMA_CUBE;
            else if (petId.contains("witch"))
                type = EntityType.WITCH;
            else if (petId.contains("silverfish"))
                type = EntityType.SILVERFISH;
            else if (petId.contains("endermite"))
                type = EntityType.ENDERMITE;
            else if (petId.contains("blaze"))
                type = EntityType.BLAZE;
            else if (petId.contains("pigzombie"))
                type = EntityType.PIG_ZOMBIE;
            else if (petId.contains("squid"))
                type = EntityType.SQUID;
            else if (petId.contains("guardian"))
                type = EntityType.GUARDIAN;
            else if (petId.contains("ghast"))
                type = EntityType.GHAST;
            else {
                player.sendMessage(org.bukkit.ChatColor.RED + "Error: Unknown pet type for ID " + petId);
                return;
            }
        }

        Location spawnLoc = player.getLocation();
        pet = spawnLoc.getWorld().spawnEntity(spawnLoc, type);

        if (pet == null) {
            player.sendMessage(org.bukkit.ChatColor.RED + "Error: Failed to spawn entity.");
            return;
        }

        
        if (pet instanceof Ageable) {
            ((Ageable) pet).setBaby();
            ((Ageable) pet).setAgeLock(true);
        } else if (pet instanceof Zombie) {
            ((Zombie) pet).setBaby(true);
        }

        
        if (pet instanceof Rabbit) {
            ((Rabbit) pet).setBaby();
            ((Rabbit) pet).setAgeLock(true);
        } else if (pet instanceof Bat) {
            ((Bat) pet).setAwake(true);
        } else if (pet instanceof Slime) {
            ((Slime) pet).setSize(1);
        } else if (pet instanceof MagmaCube) {
            ((MagmaCube) pet).setSize(1);
        }

        
        if (pet instanceof Tameable) {
            ((Tameable) pet).setTamed(true);
            ((Tameable) pet).setOwner(player);
        }

        
        if (pet instanceof Wolf) {
            ((Wolf) pet).setCollarColor(org.bukkit.DyeColor.RED);
        } else if (pet instanceof Ocelot) {
            ((Ocelot) pet).setCatType(Ocelot.Type.RED_CAT);
        }

        
        if (pet instanceof Skeleton || pet instanceof Zombie) {
            org.bukkit.inventory.EntityEquipment equip = ((LivingEntity) pet).getEquipment();
            
            equip.setHelmet(new org.bukkit.inventory.ItemStack(org.bukkit.Material.STONE_BUTTON));
        }

        
        if (pet instanceof LivingEntity) {
            ((LivingEntity) pet).setRemoveWhenFarAway(false);
            ((LivingEntity) pet).setCanPickupItems(false);
        }

        pet.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        pet.setCustomNameVisible(true);
        pet.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), pet);
        player.playSound(player.getLocation(), org.bukkit.Sound.CAT_MEOW, 1f, 1f); 
    }

    

    private EntityType getEntityType(String petId) {
        if (petId.contains("pigzombie"))
            return EntityType.PIG_ZOMBIE; 
        if (petId.contains("pig"))
            return EntityType.PIG;
        if (petId.contains("mooshroom"))
            return EntityType.MUSHROOM_COW; 
        if (petId.contains("cow"))
            return EntityType.COW;
        if (petId.contains("sheep"))
            return EntityType.SHEEP;
        if (petId.contains("chicken"))
            return EntityType.CHICKEN;
        if (petId.contains("wolf"))
            return EntityType.WOLF;
        if (petId.contains("ocelot"))
            return EntityType.OCELOT;
        if (petId.contains("villager"))
            return EntityType.VILLAGER;

        
        if (petId.contains("rabbit"))
            return EntityType.RABBIT;
        if (petId.contains("bat"))
            return EntityType.BAT;
        if (petId.contains("slime"))
            return EntityType.SLIME;
        if (petId.contains("magmacube"))
            return EntityType.MAGMA_CUBE;
        if (petId.contains("snowgolem"))
            return EntityType.SNOWMAN;
        if (petId.contains("silverfish"))
            return EntityType.SILVERFISH;
        if (petId.contains("endermite"))
            return EntityType.ENDERMITE;
        if (petId.contains("irongolem"))
            return EntityType.IRON_GOLEM;
        if (petId.contains("horse"))
            return EntityType.HORSE;

        if (petId.contains("cavespider"))
            return EntityType.CAVE_SPIDER;
        if (petId.contains("spider"))
            return EntityType.SPIDER;
        if (petId.contains("witch"))
            return EntityType.WITCH;
        if (petId.contains("creeper"))
            return EntityType.CREEPER;
        if (petId.contains("blaze"))
            return EntityType.BLAZE;

        
        if (petId.contains("skeleton"))
            return EntityType.SKELETON;
        if (petId.contains("zombie"))
            return EntityType.ZOMBIE;
        if (petId.contains("enderman"))
            return EntityType.ENDERMAN;
        if (petId.contains("squid"))
            return EntityType.SQUID;
        if (petId.contains("guardian"))
            return EntityType.GUARDIAN;
        if (petId.contains("ghast"))
            return EntityType.GHAST;
        if (petId.contains("wither"))
            return EntityType.WITHER;

        return null; 
    }

    private void startTask() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (UUID uuid : new java.util.HashSet<>(activePets.keySet())) {
                    Player player = plugin.getServer().getPlayer(uuid);
                    Entity pet = activePets.get(uuid);

                    if (player == null || !player.isOnline()) {
                        removePet(uuid);
                        continue;
                    }

                    if (pet == null || !pet.isValid()) {
                        activePets.remove(uuid);
                        continue;
                    }

                    
                    Location target = player.getLocation();
                    Location current = pet.getLocation();
                    double distanceSquared = current.distanceSquared(target);

                    org.bukkit.util.Vector velocity = new org.bukkit.util.Vector(0, 0, 0);

                    if (current.getWorld() != target.getWorld() || distanceSquared > 225) { 
                        pet.teleport(target);
                    } else if (distanceSquared > 9) { 
                        
                        org.bukkit.util.Vector direction = target.toVector().subtract(current.toVector()).normalize();
                        velocity = direction.multiply(0.35);

                        if (current.getBlock().getRelative(org.bukkit.block.BlockFace.UP)
                                .getType() != org.bukkit.Material.AIR && pet.isOnGround()) {
                            velocity.setY(0.5);
                        } else {
                            if (pet instanceof Bat || pet instanceof Blaze) {
                                
                            }
                            velocity.setY(pet.getVelocity().getY());
                        }

                        pet.setVelocity(velocity);

                        
                        if (pet instanceof Creature) {
                            ((Creature) pet).setTarget(player);
                        } else if (pet instanceof ArmorStand) {
                            Location loc = pet.getLocation();
                            loc.setDirection(direction);
                            pet.teleport(loc);
                            pet.setVelocity(velocity);
                        }
                    } else {
                        
                        if (pet instanceof Creature) {
                            ((Creature) pet).setTarget(null);
                        }
                        if (!(pet instanceof Bat) && !(pet instanceof Blaze))
                            pet.setVelocity(new org.bukkit.util.Vector(0, pet.getVelocity().getY(), 0));
                    }

                    
                    if (complexPets.containsKey(uuid)) {
                        updateComplexPet(uuid, pet);
                    }

                    
                    if (pet instanceof Ageable) {
                        ((Ageable) pet).setAge(-1000);
                    }
                }
            }
        }.runTaskTimer(plugin, 2L, 2L); 
    }

    private void spawnGiraffe(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODdmYzBlZjljZDExMWFmYWU1NmI4OTkyNWIwODk4MmEwYWJjMDA5ODk3OTQzNWQ4Y2FjNTY5NDBlYmY3MWRjMyJ9fX0=";
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjQ0YzhiN2UzNTUzZTczYzJhNzNjYTk0NmVlZWQxNzQ2M2IxZTdjYWIwY2Y1NjI5NTFiNzhjZDlkNGNkZDUifX19";

        String legTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTY5ZDIwYTQ1ZWNiYWQ0NDQ5NDljYTZlZTcwZjVmY2YyMTdkNTlhZWNjNzUwNDNkZDZkY2IxMmJhNjkxNGJkYiJ9fX0=";

        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);
        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack legItem = createCustomSkull(legTexture);
        org.bukkit.inventory.ItemStack hoof = new org.bukkit.inventory.ItemStack(org.bukkit.Material.COAL_BLOCK);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.25, 0, 0.25), legItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.25, 0, 0.25), legItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.25, 0, -0.25), legItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.25, 0, -0.25), legItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.5, 0), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.5, 0.2), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.9, 0.2), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.3, 0.3), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.7, 0.4), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 2.1, 0.5), headItem));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.HORSE_IDLE, 1f, 1f);
        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.HORSE_IDLE, 1f, 1f);
    }

    private void spawnCrocodile(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String scaleTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjYzNWFjZDI3ZTI0N2QzMjk3YzVmYjA4MTcyM2U4MjdhN2JjNDM3ODNmOWM3MjI1OWVlZDI5OTczODI1OGM2YiJ9fX0=";
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGI2NTExOWMwN2E3NjU2NDYzN2JjMDI3MGU1YTJmZWJkOTI3OTIzYWFiNjA4MWE1YzhhNDgyOWRmMmZiMDI1OSJ9fX0=";
        String snoutTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWNhODQ3ZjBjYjBhYzk5ZjhiNjg4NzA3MzRjN2FlMTIxZjg3OWE3YmE4ZGQ5N2VhMDEyMmQzYTdhNjVmMzhiIn19fQ==";

        org.bukkit.inventory.ItemStack scales = createCustomSkull(scaleTexture);
        org.bukkit.inventory.ItemStack head = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack snout = createCustomSkull(snoutTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.3, -0.2, 0.4), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.3, -0.2, 0.4), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.3, -0.2, -0.4), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.3, -0.2, -0.4), scales));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.1, 0), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.1, 0.5), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.1, -0.5), scales));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.0, -0.9), scales));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.1, -1.3), scales));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.4, 0.9), head));
        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.4, 1.35), snout));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.LAVA_POP, 1f, 0.5f);
    }

    private void spawnOwl(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGEzMjE2ZGE1NGU3MzY4ZmI0MGI3MjEyMzlhZDk1ZTA3ZWY0Zjk3ZDkzZjFjNDJmZjMxOWJhYjlhNTM4ODJhZiJ9fX0=";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDllZWQyMGJiODNjZTEyNWRkOGIyZGI3YWE2ZDE1NGUyNzIwZjhlYjM3NmFhNjQ4MTY2ZTZmNTUwZTMyYTM2YSJ9fX0=";

        org.bukkit.inventory.ItemStack head = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack body = createCustomSkull(bodyTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.4, 0), body));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.85, 0), head));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.BAT_TAKEOFF, 1f, 1f); 
    }

    private void spawnCobra(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTFiNGIyMDE4OWQ5MDJiYzZjM2ZhYmUyM2Q5ZjU3ODY5N2Y1NDRjZjQxNTMxNzc4NzM3NDExODM5M2RhNCJ9fX0=";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTRkMDBiNDdmMmE5OWMzZmE5Y2JhNWQ5YWI4ZDNiMTljNWUwMmYyMTNhZDgyMTdmN2Q0OWJhYzJiNGQ0ZmUifX19";
        String tailTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2VkOTY2OTBlNDI0MjQ5YmE2YWFkNWI5NmFhZmUwMzk2YjU0OTBhNjY1MTE4ZGQzNDk1NmQ3OWM3Y2Q5ZjUyOSJ9fX0=";

        org.bukkit.inventory.ItemStack head = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack body = createCustomSkull(bodyTexture);
        org.bukkit.inventory.ItemStack tail = createCustomSkull(tailTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.6, 0.4), head));

        
        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.2, 0.2), body));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.8, -0.1), body));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.4, -0.4), body));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.1, -0.8), body));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.1, -1.2), body));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.0, -1.6), tail));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.SILVERFISH_HIT, 1f, 0.5f);
    }

    private void spawnBee(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWIyMmIyNjliYmI2YWRlMDk5NTQ1YTJlZGNhNmFiMGQxNzNiZTY5ZGNhZDEzMTViZThhN2VmNzY0MmUwZjI3MiJ9fX0==";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvY2I3NDViNDNkNmYwMGVlOTM2M2Y0NWMwMTliODI5NDc3ZjYxMzRhYzg1NWM0NzNlN2UyNzVhYTE3NjNhOWU4NSJ9fX0==";

        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.2, 0.6), headItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.2, 0.1), bodyItem));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.BAT_TAKEOFF, 1f, 1f);
    }

    private void spawnPenguin(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTdkODRmN2E3YjJiY2JlNmJkZDIyOTAxNWRiODAwNDM5ZWQyMzUzNmI1NDVkNWUxYjlmNzAwNmY0NzI4MjVhNiJ9fX0=";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTY4NTM3MWQ4ZDg2MTRkODIwMWY5NThiYmIyNDNjZTkwZTY5OThjYjBiMzI4MDNlODFiNzczZGE0YjdlNDRjNSJ9fX0=";

        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.6, 0), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.05, 0), headItem));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.CHICKEN_IDLE, 1f, 1f);
    }

    private void spawnBB8(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzZjNjhlODJhZDMyMmU1OWZhNDUwN2M0YTM4MWIxNmEwMzRmMDI2ZmRkNmQ3OTNiYTZkMGFkNDFlNjUwZGYyMCJ9fX0=";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjc4N2RjNDQxNzJkNjg4NzQ3NmFhMTk3ZTBmZDM1ZDY3ZGMzN2MzNzlmYmQyMmU2NDZmMWFmMTczYWQwNmE2NCJ9fX0=";

        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.6, 0), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.2, 0), headItem));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.IRONGOLEM_WALK, 1f, 2f);
    }

    private void spawnMario(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWY1MGZjNDBjYmZmZWFhYThkY2MxMjc0YzE4NjcxYjU1MmU3MzY0OGY2YjIzMzZlMTMwNTc2MDYxNDFkNDdmIn19fQ==";
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTFlNDhmMWY3Yjk1YWNhYWIyYjUwNjQ3YjI0OTVjODQxODk3N2FmNTY0MGJhMTU0OGU2Zjc1ZjJkMWRjYjg0NSJ9fX0==";

        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.6, 0), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0, 0), headItem));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.NOTE_PLING, 1f, 2f);
    }

    private void spawnCamel(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String bodyTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYWM1NTYxODRmZTc3MWZlZTIxZDVjYzkzNDJiNThmMjA2OTJhMWNiYWVkNWUwMjg5ODNhOTU2NDQ2Yjg4Y2FlOCJ9fX0=";
        String headTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYTEwOTFjZTZlNTU5YzI2YmU3N2VlNjA0NTZiNjIxMjI5OTBmOTUxOWY1MTRiMTFkZjM1NjQxNDljMjcyOWQwNSJ9fX0=";
        String snoutTexture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjc2Y2Y4MGFhMGFhNjhhYzI5Y2YwYTI3YThhY2NkZWQ4OGJjOWQ1MDIzNjYxZDA2OTkzMmI1ZmYyMWEyNzk2MyJ9fX0=";

        org.bukkit.inventory.ItemStack bodyItem = createCustomSkull(bodyTexture);
        org.bukkit.inventory.ItemStack headItem = createCustomSkull(headTexture);
        org.bukkit.inventory.ItemStack snoutItem = createCustomSkull(snoutTexture);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.4, 0, 0.4), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.4, 0, 0.4), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.4, 0, -0.4), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.4, 0, -0.4), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.6, 0), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.9, -0.2), bodyItem)); 

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.0, 0.6), bodyItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.4, 0.7), bodyItem));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.9, 0.8), headItem));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 1.9, 1.25), snoutItem)); 

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.HORSE_BREATHE, 1f, 0.5f);
    }

    private void spawnSteve(Player player, String customName) {
        Location loc = player.getLocation();
        
        ArmorStand base = (ArmorStand) loc.getWorld().spawnEntity(loc, EntityType.ARMOR_STAND);
        base.setVisible(false);
        base.setSmall(true);
        base.setGravity(true);
        base.setBasePlate(false);
        base.setCustomName(org.bukkit.ChatColor.translateAlternateColorCodes('&', customName));
        base.setCustomNameVisible(true);
        base.setMetadata("lobby_pet", new FixedMetadataValue(plugin, player.getUniqueId().toString()));

        activePets.put(player.getUniqueId(), base);

        java.util.List<ComplexPetPart> parts = new java.util.ArrayList<>();

        
        String rLegTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzNlMDQ4NzY2YzRiOGY5NTIyYjIyYWFmOGEyMmMyYmNkMmU3ZmZhYTA3NmM5NDM2OTM2NTM0MWFhOTQ0NTc3MiJ9fX0=";
        String lLegTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOWE3NGFkYmVmNzRhYWRkZmU2ZTY2ZmU4MDExYjE0OGY2MjM4M2MzM2FhODQ0ODY3NDUyOGJmNGViZjA5N2RlNSJ9fX0=";
        String bodyTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvN2U5ZmE4NjdlNDkxZTQwMzQyNzYzNTBiOWVmZGU0NmU1MWYyNzU0Zjg0ZTdiNzkyNDg3OGNkZTQwZjI5NDEyMSJ9fX0=";
        String lArmTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzBhYjU4MGMwODQ2YTc2ODliZTBiYjEwOTkwNTA3NTIwYTRiMDgxYTVmNjg5MGY2N2Y5ZjVhMjk4ZmRkMmViZCJ9fX0=";
        String rArmTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjY4NmEzNjI3YWUzZjZjODkyYTlmNjAxYmY4NmMxY2YyZjZiZDFhMjE0ZjE1NGFkMmY4MmE0OGVlYWUwNGY1NSJ9fX0=";
        String headTex = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTlmODViZjMxNGI5Y2Q1MjE4NDU1NWNmNGRkZDcxYzk3NTUyYWQyMzdhNjc0NjA5NmIzMzQ1NWMyMjE3NDEifX19";

        org.bukkit.inventory.ItemStack rLeg = createCustomSkull(rLegTex);
        org.bukkit.inventory.ItemStack lLeg = createCustomSkull(lLegTex);
        org.bukkit.inventory.ItemStack body = createCustomSkull(bodyTex);
        org.bukkit.inventory.ItemStack lArm = createCustomSkull(lArmTex);
        org.bukkit.inventory.ItemStack rArm = createCustomSkull(rArmTex);
        org.bukkit.inventory.ItemStack head = createCustomSkull(headTex);

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.15, -0.6, 0), rLeg));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.15, -0.6, 0), lLeg));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, -0.2, 0), body));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0.35, -0.2, 0), rArm));
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(-0.35, -0.2, 0), lArm));

        
        parts.add(createPart(loc, base, new org.bukkit.util.Vector(0, 0.25, 0), head));

        complexPets.put(player.getUniqueId(), parts);
        player.playSound(player.getLocation(), org.bukkit.Sound.VILLAGER_IDLE, 1f, 1f);
    }

    private ComplexPetPart createPart(Location center, Entity base, org.bukkit.util.Vector offset,
            org.bukkit.inventory.ItemStack item) {
        Location spawnLoc = center.clone().add(offset);
        ArmorStand as = (ArmorStand) spawnLoc.getWorld().spawnEntity(spawnLoc, EntityType.ARMOR_STAND);
        as.setVisible(false);
        as.setSmall(true);
        as.setGravity(false); 
        as.setBasePlate(false);
        as.setHelmet(item);
        as.setMetadata("lobby_pet_part", new FixedMetadataValue(plugin, "part"));
        return new ComplexPetPart(as, offset);
    }

    private void updateComplexPet(UUID uuid, Entity base) {
        java.util.List<ComplexPetPart> parts = complexPets.get(uuid);
        if (parts == null)
            return;

        float yaw = base.getLocation().getYaw();
        double rads = Math.toRadians(-yaw); 
        
        
        

        for (ComplexPetPart part : parts) {
            org.bukkit.util.Vector rotated = rotateVector(part.offset.clone(), yaw);
            Location newLoc = base.getLocation().clone().add(rotated);

            
            

            part.entity.teleport(newLoc);

            
            Location partLoc = part.entity.getLocation();
            partLoc.setYaw(yaw);
            part.entity.teleport(partLoc);
        }
    }

    private org.bukkit.util.Vector rotateVector(org.bukkit.util.Vector v, float yawDegrees) {
        double rad = Math.toRadians(yawDegrees);
        double cos = Math.cos(rad);
        double sin = Math.sin(rad);

        
        
        
        
        

        
        
        rad = Math.toRadians(-yawDegrees - 180); 
        
        rad = Math.toRadians(-yawDegrees);

        double x = v.getX() * cos - v.getZ() * sin;
        double z = v.getX() * sin + v.getZ() * cos;

        return new org.bukkit.util.Vector(x, v.getY(), z);
    }

    public void removeAll() {
        for (Entity e : activePets.values()) {
            if (e != null)
                e.remove();
        }
        activePets.clear();
        for (java.util.List<ComplexPetPart> parts : complexPets.values()) {
            for (ComplexPetPart part : parts) {
                if (part.entity != null)
                    part.entity.remove();
            }
        }
        complexPets.clear();
    }

    private org.bukkit.inventory.ItemStack createCustomSkull(String texture) {
        org.bukkit.inventory.ItemStack skull = new org.bukkit.inventory.ItemStack(org.bukkit.Material.SKULL_ITEM, 1,
                (short) 3);
        if (texture == null || texture.isEmpty())
            return skull;

        org.bukkit.inventory.meta.SkullMeta skullMeta = (org.bukkit.inventory.meta.SkullMeta) skull.getItemMeta();
        com.mojang.authlib.GameProfile profile = new com.mojang.authlib.GameProfile(UUID.randomUUID(), null);
        profile.getProperties().put("textures", new com.mojang.authlib.properties.Property("textures", texture));

        try {
            java.lang.reflect.Field profileField = skullMeta.getClass().getDeclaredField("profile");
            profileField.setAccessible(true);
            profileField.set(skullMeta, profile);
        } catch (NoSuchFieldException | IllegalArgumentException | IllegalAccessException e) {
            e.printStackTrace();
        }

        skull.setItemMeta(skullMeta);
        return skull;
    }
}
